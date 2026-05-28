package dgrams;


import java.awt.*;
import java.awt.geom.*;
import java.awt.image.*;
import java.util.*;
import java.util.logging.*;

 /**
  * verzweigte Verbindungslinie zwischen zwei Diagrammelementen
  */

public class PolyLink extends Link
{
  Vector points = new Vector();

  public PolyLink(Diagram diagram, Vector points)
  {
    this.points = points;
    this.begin = (Point)points.firstElement();
    this.end = (Point)points.lastElement();
    this.diagram = diagram;
    this.line = new Line2D.Double();
    this.title = "";
    this.dashed = false;
    this.left = false;
    this.right = false;
    this.arrow = 0;
    boolean selected = false;
    this.textbounds = null;
    this.startShape = null;
    this.endShape = null;
    this.begin_orientation = -1;
    this.end_orientation = -1;
    this.anchor_begin = true;
    this.anchor_end = true;
    logger.log(Level.INFO, "Create new PolyLink");
  }

  public PolyLink()
  {
    this.line = new Line2D.Double();
    this.dashed = false;
    this.arrow = 0;
    this.title = "";
    boolean selected = false;
    this.textbounds = null;
    this.startShape = null;
    this.endShape = null;
    this.begin_orientation = -1;
    this.end_orientation = -1;
    this.begin = new Point();
    this.end = new Point();
    this.anchor_begin = true;
    this.anchor_end = true;
    logger.log(Level.INFO, "Create new PolyLink");
  }

  public void paint (Graphics g)
  {
    maxwidth = -1;
    lines = 0;
    this.begin = (Point)((Point)points.firstElement()).clone();
    this.end = (Point)((Point)points.lastElement()).clone();
    checkShapes();
    if(this.anchor_begin)
    {
      if(startShape != null)
      {
        this.begin = this.updatePoint(this.begin, startShape,
                                      begin_orientation, dist_begin);
      }
    }
    else
    {
      this.setStartShape(null);
    }
    if(this.anchor_end)
    {
      if(endShape != null)
      {
        this.end = this.updatePoint(this.end, endShape,
                                    end_orientation, dist_end);
      }
    }
    else
    {
      this.setEndShape(null);
    }
    line.setLine(this.begin, this.end);
    points.setElementAt(begin, 0);
    points.setElementAt(end, points.size()-1);
    Graphics2D g2D = (Graphics2D)g;
    g.setColor(Color.black);
    int [] x = new int[points.size()];
    int [] y = new int[points.size()];
    for(int i = 0; i < points.size(); i++)
    {
      x[i] = ((Point)points.elementAt(i)).x;
      y[i] = ((Point)points.elementAt(i)).y;
    }

    if(dashed)
      // gestrichelte Linie zeichnen
    {
      g2D.setStroke( new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                                     1, new float[] {6.0f, 3.0f, 6.0f, 3.0f}, 0));
      g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g2D.drawPolyline(x, y, x.length);
      g2D.setStroke(new BasicStroke(1));
      g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
    }
    else
      // normale durchgezogene Linie zeichnen
    {
      g2D.drawPolyline(x, y, x.length);
    }


    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    Vector titlelist = prepareTitle(g);
    if(titlelist != null && titlelist.size() > 0)
    {
      this.drawTitle(g, titlelist);
    }
    if(points.size() > 1)
    {
      this.drawMultiplicity(g);
      Vector begin_list = new Vector();
      Vector end_list = new Vector();
      if(this.role_begin != null && !this.role_begin.equals(""))
        begin_list = this.prepareRole(g, this.role_begin);
      if(this.role_end != null && !this.role_end.equals(""))
        end_list = this.prepareRole(g, this.role_end);
      this.drawRoles(g, begin_list, end_list);
      //drawRoles(g);
    }
    if(selected)
    {
      g.setColor(Color.gray);
      g.drawRect(this.begin.x-4, this.begin.y-4, 4, 4);
      g.drawRect(this.end.x, this.end.y, 4, 4);
    }
    if(points.size() > 1)
    {
      g.setColor(Color.black);
      checkArrow(g);
      checkOptionality(g);
    }
    if(life)
    {
      g2D.setStroke(new BasicStroke(3));
      g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                           RenderingHints.VALUE_ANTIALIAS_ON);
      g2D.drawLine(end.x-5, end.y-5, end.x+5, end.y+5);
      g2D.drawLine(end.x-5, end.y+5, end.x+5, end.y-5);
      g2D.setStroke(new BasicStroke());
      g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                              RenderingHints.VALUE_ANTIALIAS_OFF);

    }

  }

  /**
   * Ausrichten und Zeichnen der Rollennamen entsprechend der Linienwinkel
   * vom ersten und letzten Liniensegment
   * @param g
   * @param beginlist zeilenweise gespeicherter Rollenname für den Linienanfang
   * @param endlist zeilenweise gespeicherter Rollenname für das Linienende
   */
  public void drawRoles(Graphics g, Vector beginlist, Vector endlist)
     // Rollennamen zeichnen
  {
    FontMetrics fm = g.getFontMetrics();
    int textsize = g.getFont().getSize();
    int beginwidth = -1;
    int endwidth = -1;
    if(beginlist.size() > 0)
      beginwidth = ((Integer)beginlist.lastElement()).intValue();
    if(endlist.size() > 0)
      endwidth = ((Integer)endlist.lastElement()).intValue();
    Point forend = ((Point)points.elementAt(points.size()-2));
    // Winkel des letzten Liniensegmentes
    double alengthX = end.x - forend.x;
    double alengthY = end.y - forend.y;
    double alpha = Math.atan(alengthY/alengthX);

    Point afterbegin = ((Point)points.elementAt(1));
    // Winkel des ersten Liniensegmentes
    double blengthX = afterbegin.x - begin.x;
    double blengthY = afterbegin.y - begin.y;
    double beta = Math.atan(blengthY/blengthX);

    Graphics2D g2d = (Graphics2D)g;
    AffineTransform af = g2d.getTransform();
    g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                         RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_ON);

    Point acoord = new Point(),
    bcoord = new Point();

    double begindistance = begin.distance(afterbegin);
    int dist = (int)(begindistance - 10);
    int hg = 5+g.getFont().getSize();
    acoord.x = (int) (afterbegin.x - (dist * Math.cos(beta) + hg * Math.sin(beta)));
    acoord.y = (int) (afterbegin.y - (dist * Math.sin(beta) - hg * Math.cos(beta)));
    if(blengthX < 0)
    {
      dist = (int)(begindistance-beginwidth-10);
      acoord.x = (int) (afterbegin.x + (dist * Math.cos(beta) - hg * Math.sin(beta)));
      acoord.y = (int) (afterbegin.y + (dist * Math.sin(beta) + hg * Math.cos(beta)));
    }
    double enddistance = forend.distance(end);
    dist = (int)(endwidth + 10);
    hg = 5+g.getFont().getSize();
    bcoord.x = (int) (end.x - (dist * Math.cos(alpha) + hg * Math.sin(alpha)));
    bcoord.y = (int) (end.y - (dist * Math.sin(alpha) - hg * Math.cos(alpha)));
    if(alengthX < 0)
    {
      dist = (int)(10);
      bcoord.x = (int) (end.x + (dist * Math.cos(alpha) - hg * Math.sin(alpha)));
      bcoord.y = (int) (end.y + (dist * Math.sin(alpha) + hg * Math.cos(alpha)));
    }

    g2d.rotate(beta,
               acoord.x,
               acoord.y);
    int height = 0;
    if(beginlist.size() == 1)
    {
      g2d.drawString((String)beginlist.firstElement(),
                     acoord.x,
                     acoord.y);
    }
    else
    {
      for(int i=0; i < beginlist.size()-1; i++)
      {
        g2d.drawString((String)beginlist.elementAt(i),
                     acoord.x,
                     acoord.y+height);
        height += g.getFont().getSize();
      }
    }
    g2d.setTransform(af);
    g2d.rotate(alpha,
               bcoord.x,
               bcoord.y);
    height = 0;
    if(endlist.size() == 1)
    {
      g2d.drawString((String)endlist.firstElement(),
                     bcoord.x,
                     bcoord.y);
    }
    else
    {
      for(int i=0; i < endlist.size()-1; i++)
      {
        g2d.drawString((String)endlist.elementAt(i),
                       bcoord.x,
                       bcoord.y+height);
        height += g.getFont().getSize();
      }
    }
    g2d.setTransform(af);
    g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                         RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_OFF);

  }

  /**
   * Ausrichten und Zeichnen der Kardinalitäten entsprechend
   * dem Linienwinkel
   * @param g
   */
  public void drawMultiplicity(Graphics g)
    // Kardinalitäten zeichnen
    {
      g.setColor(Color.black);
      FontMetrics fm = g.getFontMetrics();
      int textsize = g.getFont().getSize();
      int beginwidth = fm.stringWidth(this.multiplicity_begin);
      int endwidth = fm.stringWidth(this.multiplicity_end);

      Point forend = ((Point)points.elementAt(points.size()-2));
      // Winkel des letzten Liniensegmentes
      double alengthX = end.x - forend.x;
      double alengthY = end.y - forend.y;
      double alpha = Math.atan(alengthY/alengthX);

      Point afterbegin = ((Point)points.elementAt(1));
      // Winkel des ersten Liniensegmentes
      double blengthX = afterbegin.x - begin.x;
      double blengthY = afterbegin.y - begin.y;
      double beta = Math.atan(blengthY/blengthX);

      Graphics2D g2d = (Graphics2D)g;
      AffineTransform af = g2d.getTransform();
      g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                           RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                           RenderingHints.VALUE_ANTIALIAS_ON);

      Point acoord = new Point(),
      bcoord = new Point();

      double begindistance = begin.distance(afterbegin);
      int dist = (int)(begindistance - 10);
          //((int)distance/2) + ((int)textbounds.getWidth()/2);
      int hg = 5;
      acoord.x = (int) (afterbegin.x - (dist * Math.cos(beta) - hg * Math.sin(beta)));
      acoord.y = (int) (afterbegin.y - (dist * Math.sin(beta) + hg * Math.cos(beta)));
      if(blengthX < 0)
      {
        dist = (int)(begindistance-beginwidth-10);
        acoord.x = (int) (afterbegin.x + (dist * Math.cos(beta) + hg * Math.sin(beta)));
        acoord.y = (int) (afterbegin.y + (dist * Math.sin(beta) - hg * Math.cos(beta)));
      }
      double enddistance = forend.distance(end);
      dist = (int)(endwidth + 10);
      bcoord.x = (int) (end.x - (dist * Math.cos(alpha) - hg * Math.sin(alpha)));
      bcoord.y = (int) (end.y - (dist * Math.sin(alpha) + hg * Math.cos(alpha)));
      if(alengthX < 0)
      {
        dist = (int)(10);
        bcoord.x = (int) (end.x + (dist * Math.cos(alpha) + hg * Math.sin(alpha)));
        bcoord.y = (int) (end.y + (dist * Math.sin(alpha) - hg * Math.cos(alpha)));
      }

      g2d.rotate(beta,
                 acoord.x,
                 acoord.y);
      int height = 0;
      g2d.drawString(this.multiplicity_begin,
                     acoord.x,
                     acoord.y);
      g2d.setTransform(af);
      g2d.rotate(alpha,
                 bcoord.x,
                 bcoord.y);
      g2d.drawString(this.multiplicity_end,
                     bcoord.x,
                     bcoord.y);
      g2d.setTransform(af);
      g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                           RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
      g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                           RenderingHints.VALUE_ANTIALIAS_OFF);
  }

  /**
   * Zeichnen des Titels entlang des mittleren Liniensegments,
   * am Winkel des Segments ausgerichtet
   * @param g
   * @param titlelist preparierter Titel, zeilenweise abgespeichert
   */
  public void drawTitle(Graphics g, Vector titlelist)
  {
    line.setLine((Point2D)points.elementAt(points.size()/2-1),
                 (Point2D)points.elementAt(points.size()/2));
    double lengthX = line.getP2().getX() - line.getP1().getX();
    double lengthY = line.getP2().getY() - line.getP1().getY();
    double alpha = Math.atan(lengthY/lengthX);

    Graphics2D g2d = (Graphics2D)g;
    AffineTransform af = g2d.getTransform();

    Point acoord = new Point();
    double distance = line.getP1().distance(line.getP2());
    int dist = ((int)distance/2) + ((int)textbounds.getWidth()/2);
    if(textbounds.getWidth() > distance)
    {
      if(line.getP1().getX() > line.getP2().getX())
      {
        dist = (int)(distance + textbounds.getWidth());
      }
      else if (line.getP1().getX() <= line.getP2().getX())
      {
        dist = (int)distance - 2;
      }
    }
    int hg = 5;
    if(titlelist.size() > 1)
      hg = titlelist.size()*g.getFont().getSize()-5;
    acoord.x = (int) (line.getP2().getX() - (dist * Math.cos(alpha) - hg * Math.sin(alpha)));
    acoord.y = (int) (line.getP2().getY() - (dist * Math.sin(alpha) + hg * Math.cos(alpha)));
    if(lengthX < 0)
    {
      dist -= ((int)textbounds.getWidth());
      if(textbounds.getWidth() > distance)
      {
        if(line.getP1().getX() > line.getP2().getX())
        {
          dist = (int)(distance - textbounds.getWidth());
        }
        else if (line.getP1().getX() <= line.getP2().getX())
        {
          dist = (int)(distance  + (textbounds.getWidth()-distance));
        }
      }
      acoord.x = (int) (line.getP2().getX() + (dist * Math.cos(alpha) + hg * Math.sin(alpha)));
      acoord.y = (int) (line.getP2().getY() + (dist * Math.sin(alpha) - hg * Math.cos(alpha)));
    }
    g2d.rotate(alpha,
               acoord.x,
               acoord.y);
    int height = 0;
    if(left)
     {
       int []x = new int[3];
       x[0] = (int)(acoord.x - 8);
       x[1] = (int)(acoord.x - 4);
       x[2] = (int)(acoord.x - 4);
       int[]y = new int[3];
       y[0] = acoord.y-4;
       y[1] = acoord.y-8;
       y[2] = acoord.y;
       g.fillPolygon(x, y, 3);
     }
     if(right)
     {
       int []x = new int[3];
       x[0] = (int)(acoord.x + (textbounds.getWidth()) + 2);
       x[1] = (int)(acoord.x + (textbounds.getWidth()) + 6);
       x[2] = (int)(acoord.x + (textbounds.getWidth()) + 2);
       int[]y = new int[3];
       y[0] = acoord.y-8;
       y[1] = acoord.y-4;
       y[2] = acoord.y;
       g.fillPolygon(x, y, 3);
     }
     g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                          RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

     if(titlelist.size() == 1)
     {
       g2d.drawString((String)titlelist.firstElement(),
                      acoord.x,
                      acoord.y);
       g2d.setTransform(af);
     }
     else
     {
       for(int i=0; i <titlelist.size(); i++)
       {
         g.drawString((String)titlelist.elementAt(i),
         acoord.x,
         acoord.y+height);
         height += g.getFont().getSize();
       }
       g2d.setTransform(af);
     }
     g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                          RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
  }



  public void setEnd(Point end)
  {

    if(this.end != end && points.size() > 1)
    {
      this.end = end;
      this.points.setElementAt(end, points.size()-1);
      repaint();
    }
  }


  public void setBegin(Point begin)
   {
     if(this.begin != begin && points.size() > 0)
     {
       this.begin = begin;
       this.points.setElementAt(begin, 0);
       repaint();
     }
   }



  public boolean contains(int x, int y)
  {
    for(int i=0; i < points.size()-1; i++)
    {
      line.setLine((Point2D)points.elementAt(i), (Point2D)points.elementAt(i+1));
      if(line.ptSegDist(x, y) < 5 && line.ptSegDist(x, y) >= 0)
      {
        return true;
      }
    }
    return false;
  }



  public void setPoints(Vector v)
  {
    if(!this.points.equals((Vector)v))
    {
      this.points = v;
    }
  }

  public Vector getPoints()
  {
    return this.points;
  }


  /**
   * Zeichnen eines optionalen Attributs/Primäschlüssels
   * auf der Linie in Form eines leeren/ausgefüllten Kreises
   * @param g
   */
  public void checkOptionality(Graphics g)
  {
    end = (Point)points.lastElement();
    begin = (Point)points.elementAt(points.size()-2);
    double lengthX = end.x - begin.x;
    double lengthY = end.y - begin.y;
    double alpha = Math.atan(lengthY/lengthX);
    Point acoord = new Point();
    double distance = ((Point2D)begin).distance(end);
    int dist = (int)distance/2;
    acoord.x = (int) (end.x - (dist * Math.cos(alpha)));
    acoord.y = (int) (end.y - (dist * Math.sin(alpha)));
    if(lengthX < 0)
    {
      acoord.x = (int) (end.x + (dist * Math.cos(alpha)));
      acoord.y = (int) (end.y + (dist * Math.sin(alpha)));
    }
    Graphics2D g2d = (Graphics2D)g;
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_ON);
    if(this.optional)
      g.drawOval(acoord.x-5, acoord.y-5, 11, 11);
    else if(this.primary)
      g.fillOval(acoord.x-5, acoord.y-5, 11, 11);
    else{}
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_OFF);
  }


  /**
   * prüft, welcher Pfeil gezeichnet werden soll:
   * Aggregation, Komposition, Vererbung, normaler Pfeil oder gar kein Pfeil
   * @param g
   */
  public void checkArrow(Graphics g)
  {
    end = (Point)points.lastElement();
    begin = (Point)points.elementAt(points.size()-2);
    double lengthX = end.x - begin.x;
    double lengthY = end.y - begin.y;
    double alpha = Math.atan(lengthY/lengthX);
    Point acoord = new Point();
    Point bcoord = new Point();
    Point ccoord = new Point();
    if(arrow == 1)
      // leeres Dreieck für Vererbung
    {
      acoord.x = (int) (end.x - (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
      acoord.y = (int) (end.y - (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
      bcoord.x = (int) (end.x - (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
      bcoord.y = (int) (end.y - (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
      if(lengthX < 0)
      {
        acoord.x = (int) (end.x + (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
        acoord.y = (int) (end.y + (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
        bcoord.x = (int) (end.x + (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
        bcoord.y = (int) (end.y + (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
      }
      int x[] = {end.x, acoord.x, bcoord.x};
      int y[] = {end.y, acoord.y, bcoord.y};
      g.setColor(Color.white);
      g.fillPolygon(x, y, 3);
      g.setColor(Color.black);
      g.drawPolygon(x, y, 3);
    }

    else if(arrow == 2)
      // ausgefüllte Raute für Komposition
    {

      acoord.x = (int) (end.x - (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
      acoord.y = (int) (end.y - (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
      bcoord.x = (int) (end.x - (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
      bcoord.y = (int) (end.y - (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
      ccoord.x = (int) (end.x - (20 * Math.cos(alpha)));
      ccoord.y = (int) (end.y - (20 * Math.sin(alpha)));
      if(lengthX < 0)
      {
        acoord.x = (int) (end.x + (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
        acoord.y = (int) (end.y + (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
        bcoord.x = (int) (end.x + (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
        bcoord.y = (int) (end.y + (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
        ccoord.x = (int) (end.x + (20 * Math.cos(alpha)));
        ccoord.y = (int) (end.y + (20 * Math.sin(alpha)));
      }
      int px[] = {end.x, acoord.x, ccoord.x, bcoord.x};
      int py[] = {end.y, acoord.y, ccoord.y, bcoord.y};
      g.setColor(Color.black);
      g.fillPolygon(px, py, 4);
      g.setColor(Color.black);
      g.drawPolygon(px, py, 4);

    }
    else if(arrow == 3)
      // leere Raute für Aggregation
    {
      acoord.x = (int) (end.x - (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
      acoord.y = (int) (end.y - (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
      bcoord.x = (int) (end.x - (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
      bcoord.y = (int) (end.y - (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
      ccoord.x = (int) (end.x - (20 * Math.cos(alpha)));
      ccoord.y = (int) (end.y - (20 * Math.sin(alpha)));
      if(lengthX < 0)
      {
        acoord.x = (int) (end.x + (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
        acoord.y = (int) (end.y + (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
        bcoord.x = (int) (end.x + (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
        bcoord.y = (int) (end.y + (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
        ccoord.x = (int) (end.x + (20 * Math.cos(alpha)));
        ccoord.y = (int) (end.y + (20 * Math.sin(alpha)));
      }
      int px[] = {end.x, acoord.x, ccoord.x, bcoord.x};
      int py[] = {end.y, acoord.y, ccoord.y, bcoord.y};
      g.setColor(Color.white);
      g.fillPolygon(px, py, 4);
      g.setColor(Color.black);
      g.drawPolygon(px, py, 4);
    }
    else if(arrow == 4)
      // zwei Linien für normalen Pfeil
    {
      acoord.x = (int) (end.x - (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
       acoord.y = (int) (end.y - (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
       bcoord.x = (int) (end.x - (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
       bcoord.y = (int) (end.y - (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
       if(lengthX < 0)
       {
         acoord.x = (int) (end.x + (10 * Math.cos(alpha) - 5 * Math.sin(alpha)));
         acoord.y = (int) (end.y + (10 * Math.sin(alpha) + 5 * Math.cos(alpha)));
         bcoord.x = (int) (end.x + (10 * Math.cos(alpha) + 5 * Math.sin(alpha)));
         bcoord.y = (int) (end.y + (10 * Math.sin(alpha) - 5 * Math.cos(alpha)));
      }
      g.drawLine(end.x , end.y , acoord.x, acoord.y);
      g.drawLine(end.x, end.y, bcoord.x, bcoord.y);
    }
    else if(arrow == 5)
    {
      // Calulate the length of the line
      double lineLength = Math.sqrt (lengthX * lengthX + lengthY * lengthY);

      int startAngle = (int)Math.toDegrees(Math.asin(lengthY/lineLength));
      if (lengthX > 0)
        startAngle = (180 - startAngle - 30);
      else
        startAngle = (startAngle - 30);

      // Draw the arrow head
      g.fillArc (end.x - (20/2), end.y - (20/2)+1,
                 20, 20, startAngle, 60);
    }
    else if(arrow == 6)
        {
          acoord.x = (int) (end.x - (6 * Math.cos(alpha) - 6 * Math.sin(alpha)));
          acoord.y = (int) (end.y - (6 * Math.sin(alpha) + 6 * Math.cos(alpha)));
          bcoord.x = (int) (end.x - (6 * Math.cos(alpha) + 6 * Math.sin(alpha)));
          bcoord.y = (int) (end.y - (6 * Math.sin(alpha) - 6 * Math.cos(alpha)));
          ccoord.x = (int) (end.x - (12 * Math.cos(alpha)));
          ccoord.y = (int) (end.y - (12 * Math.sin(alpha)));
          if(lengthX < 0)
          {
            acoord.x = (int) (end.x + (6 * Math.cos(alpha) - 6 * Math.sin(alpha)));
            acoord.y = (int) (end.y + (6 * Math.sin(alpha) + 6 * Math.cos(alpha)));
            bcoord.x = (int) (end.x + (6 * Math.cos(alpha) + 6 * Math.sin(alpha)));
            bcoord.y = (int) (end.y + (6 * Math.sin(alpha) - 6 * Math.cos(alpha)));
            ccoord.x = (int) (end.x + (12 * Math.cos(alpha)));
            ccoord.y = (int) (end.y + (12 * Math.sin(alpha)));
          }
          g.drawLine(acoord.x, acoord.y, bcoord.x, bcoord.y);
          g.drawLine(end.x, end.y, acoord.x, acoord.y);
          g.drawLine(end.x, end.y, bcoord.x, bcoord.y);
          g.drawLine(acoord.x, acoord.y, ccoord.x, ccoord.y);
          g.drawLine(bcoord.x, bcoord.y, ccoord.x, ccoord.y);
    }
    else
    {
    }
  }
}