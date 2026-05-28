package dgrams;

import java.awt.*;
import java.awt.geom.*;
import java.awt.image.*;
import java.util.*;
import java.util.logging.*;

/**
 * Verbindungslinie zwischen zwei Diagrammelementen
 **/
public class Link implements ShapeListener

{
  Line2D line;
  /**
   * Anfangspunkt der Linie
   */
  Point begin;
  /**
   * Endpunkt der Linie
   */
  Point end;
  /**
   * aktuelles Diagramm
   */
  Diagram diagram;
  boolean selected;
  Shape startShape;
  Shape endShape;
  String title;
  Rectangle2D textbounds;
  public boolean dashed;
  /**
   * Pfeiltyp: 0=kein Pfeil, 1=Vererbung, 2=Komposition, 3=Aggregation,
   * 4=normaler Pfeil, 5=kleiner Pfeil, 6=Symbol "enthält"
   */
  int arrow;
  Point dbegin, dend;
  /**
   * Orientierung am Shape-Objekt:
   * 0=links, 1=oben, 2=rechts, 3=unten, -1=keine
   */
  int begin_orientation, end_orientation;
  /**
   * Kardinalität für Linienanfang
   */
  String multiplicity_begin;
  /**
   * Kardinalität für Linienende
   */
  String multiplicity_end;
  /**
   * Rolle für Linienanfang
   */
  String role_begin;
  /**
   * Rolle für Linienende
   */
  String role_end;
  Logger logger = Logger.getLogger("dgrams");
  /**
   * Flag für optionales Attribut(ER-Modell)
   */
  public boolean optional;
  /**
   * Flag für Primärschlüssel(ER-Modell)
   */
  public boolean  primary;
  /**
   * Flag für Ende des Lebenszyklus(Sequenzdiagramm)
   */
  public boolean life;
  /**
   * Leserichtung: nach links
   */
  boolean left;
  /**
   * Leserichtung: nach rechts
   */
  boolean right;
  /**
   * Breite der breitesten Zeile
   */
  int maxwidth;
  /**
   * Anzahl Zeilen
   */
  int lines;
  /**
   * Flag für Verankerung am Linienanfang
   */
  boolean anchor_begin;
  /**
   * Flag für Verankerung am Linienende
   */
  boolean anchor_end;
  Point dist_begin = new Point(0, 0);
  Point dist_end = new Point(0, 0);

  public Link(Diagram diagram, Point begin, Point end)
  {
    this.begin = begin;
    this.end = end;
    this.diagram = diagram;
    this.line = new Line2D.Double(begin.x, begin.y, end.x, end.y);
    this.title = "";
    this.dashed = false;
    this.primary = false;
    this.optional = false;
    this.life = false;
    this.right = false;
    this.left = false;
    this.arrow = 0;
    boolean selected = false;
    this.textbounds = null;
    this.startShape = null;
    this.endShape = null;
    this.begin_orientation = -1;
    this.end_orientation = -1;
    this.multiplicity_begin = "";
    this.multiplicity_end = "";
    this.role_begin = "";
    this.role_end = "";
    this.anchor_begin = true;
    this.anchor_end = true;
    logger.log(Level.INFO, "Create new Link");
  }

  public Link()
  {
    this.line = new Line2D.Double();
    this.dashed = false;
    this.optional = false;
    this.primary = false;
    this.right = false;
    this.left = false;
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
    this.multiplicity_begin = "";
    this.multiplicity_end = "";
    this.role_begin = "";
    this.role_end = "";
    this.anchor_begin = true;
    this.anchor_end = true;
    logger.log(Level.INFO, "Create new Link");
  }

  public void paint (Graphics g)
  {
    maxwidth = -1;
    lines = 0;
    line.setLine(begin, end);

    Graphics2D g2D = (Graphics2D)g;
    g.setColor(Color.black);
    checkShapes();
    if(this.anchor_begin)
    {
      if(startShape != null)
      {
        this.begin = this.updatePoint(begin, startShape,
                                      begin_orientation, dist_begin);
      }
      line.setLine(begin, end);
    }
    else
    {
      this.setStartShape(null);
    }
    if(this.anchor_end)
    {
      if(endShape != null)
      {
        this.end = this.updatePoint(end, endShape,
                                    end_orientation, dist_end);
      }
      line.setLine(begin, end);
    }
    else
    {
      this.setEndShape(null);
    }


    if(dashed)
      // gestrichelte Linie zeichnen
    {
      g2D.setStroke( new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                                     1, new float[] {6.0f, 3.0f, 6.0f, 3.0f}, 0));
      g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g.drawLine((int)line.getP1().getX(), (int)line.getP1().getY(),
                 (int)line.getP2().getX(), (int)line.getP2().getY());
      g2D.setStroke(new BasicStroke(1));
      g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
    }
    else
      // normale durchgezogene Linie zeichnen
    {
      g.drawLine((int)line.getP1().getX(), (int)line.getP1().getY(),
                 (int)line.getP2().getX(), (int)line.getP2().getY());
    }


    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    Vector titlelist = prepareTitle(g);
    if(titlelist != null)
    {
      this.drawTitle(g, titlelist);
    }
    g.setColor(Color.black);
    checkArrow(g);
    this.checkOptionality(g);
    this.drawMultiplicity(g, this.begin, this.end);
    Vector begin_list = new Vector();
    Vector end_list = new Vector();
    if(this.role_begin != null && !this.role_begin.equals(""))
      begin_list = this.prepareRole(g, this.role_begin);
    if(this.role_end != null && !this.role_end.equals(""))
      end_list = this.prepareRole(g, this.role_end);
    this.drawRoles(g, begin_list, end_list);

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

    if(selected)
    // Markierung der Linie zeichnen
    {
      g.setColor(Color.gray);
      g.drawRect(this.begin.x-4, this.begin.y-4, 4, 4);
      g.drawRect(this.end.x, this.end.y, 4, 4);
      g.setColor(Color.black);
    }

  }


  /**
   * Titeltext wird auf Zeilenumbrüche überprüft und in zeilenweise
   * in ein Vector-Objekt geschrieben
   * @param g
   * @return
   */
  public Vector prepareTitle(Graphics g)
    {
      Font f = new Font(g.getFont().getName(), Font.BOLD, g.getFont().getSize());
      g.setFont(f);
      FontMetrics fm =  g.getFontMetrics(f);

      Vector vec = new Vector();

      if(!this.title.equals(""))
      {
        StringTokenizer st = new StringTokenizer(this.title, "\n");
        while(st.hasMoreTokens())
        {
          String temp = st.nextToken();
          if((fm.stringWidth(temp)) > maxwidth)
          {
            maxwidth = fm.stringWidth(temp);
          }
          vec.add(temp);
        }
        this.lines += vec.size();
        this.setTextBounds(new Rectangle(maxwidth, f.getSize()*this.lines));
        f = new Font(g.getFont().getName(), Font.PLAIN, g.getFont().getSize());
        g.setFont(f);
        fm =  g.getFontMetrics(f);

        return vec;
      }
      else
      {
        f = new Font(g.getFont().getName(), Font.PLAIN, g.getFont().getSize());
        g.setFont(f);
        fm =  g.getFontMetrics(f);

        return null;
      }

    }

    /**
     * Kardinalitäten werden entsprechend dem Linienwinkel ausgerichtet
     * und eingetragen
     * @param g
     * @param begin Linienanfang
     * @param end Linienende
     */
  public void drawMultiplicity(Graphics g, Point begin, Point end)
  // Kardinalitäten zeichnen
  {
    g.setColor(Color.black);
    FontMetrics fm = g.getFontMetrics();
    int textsize = g.getFont().getSize();
    int beginwidth = fm.stringWidth(this.multiplicity_begin);
    int endwidth = fm.stringWidth(this.multiplicity_end);

    double lengthX = end.x - begin.x;
    double lengthY = end.y - begin.y;
    double alpha = Math.atan(lengthY/lengthX);

    Graphics2D g2d = (Graphics2D)g;
    AffineTransform af = g2d.getTransform();
    g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                         RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_ON);

    Point acoord = new Point(),
    bcoord = new Point();
    double distance = ((Point2D)begin).distance(end);
    int dist = (int)(distance-10);
    int hg = 5;
    acoord.x = (int) (end.x - (dist * Math.cos(alpha) -  hg * Math.sin(alpha)));
    acoord.y = (int) (end.y - (dist * Math.sin(alpha) +  hg * Math.cos(alpha)));
    dist = (int)(endwidth+10);
    //dist = 5;
    bcoord.x = (int) (end.x - (dist * Math.cos(alpha) -  hg * Math.sin(alpha)));
    bcoord.y = (int) (end.y - (dist * Math.sin(alpha) +  hg * Math.cos(alpha)));
    if(lengthX < 0)
    {
      dist = (int)(distance - beginwidth-10);
      acoord.x = (int) (end.x + (dist * Math.cos(alpha) + hg * Math.sin(alpha)));
      acoord.y = (int) (end.y + (dist * Math.sin(alpha) - hg * Math.cos(alpha)));
      dist = 10;
      bcoord.x = (int) (end.x + (dist * Math.cos(alpha) + hg * Math.sin(alpha)));
      bcoord.y = (int) (end.y + (dist * Math.sin(alpha) - hg * Math.cos(alpha)));
    }
    g2d.rotate(alpha,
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
   * Rollenname wird auf Zeilenumbrüche überprüft und
   * zeilenweise in ein Vector-Objekt geschrieben.
   * @param g
   * @param role Rollenname
   * @return
   */
  public Vector prepareRole(Graphics g, String role)
   {
     maxwidth = -1;
     FontMetrics fm =  g.getFontMetrics();

     Vector vec = new Vector();

     if(!role.equals(""))
     {
       StringTokenizer st = new StringTokenizer(role, "\n");
       while(st.hasMoreTokens())
       {
         String temp = st.nextToken();
         if((fm.stringWidth(temp)) > maxwidth)
         {
           maxwidth = fm.stringWidth(temp);
         }
         vec.add(temp);
       }
       vec.add(new Integer(maxwidth));
       return vec;
     }
     else
     {
       return new Vector();
     }

  }

  /**
   * Rollennamen werden entsprechend dem Linienwinkel ausgerichtet und
   * entlang der Linie eingetragen
   * @param g
   * @param beginlist Rolle am Linienanfang
   * @param endlist Rolle am Linienende
   */
  public void drawRoles(Graphics g, Vector beginlist, Vector endlist)
    // Rollennamen zeichnen
    {
      FontMetrics fm = g.getFontMetrics();
      int textsize = g.getFont().getSize();
      int beginwidth = -1;
      int endwidth = -1;
      if(beginlist.size() > 0)
        beginwidth = ((Integer)beginlist.lastElement()).intValue();  //fm.stringWidth(this.role_begin);
      if(endlist.size() > 0)
        endwidth = ((Integer)endlist.lastElement()).intValue();      //fm.stringWidth(this.role_end);

      double lengthX = end.x - begin.x;
      double lengthY = end.y - begin.y;
      double alpha = Math.atan(lengthY/lengthX);

      Graphics2D g2d = (Graphics2D)g;
      AffineTransform af = g2d.getTransform();
      g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                           RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                           RenderingHints.VALUE_ANTIALIAS_ON);

      Point acoord = new Point(),
      bcoord = new Point();
      double distance = ((Point2D)begin).distance(end);
      int dist = (int)(distance-10);
      int hg = 5+g.getFont().getSize();
      acoord.x = (int) (end.x - (dist * Math.cos(alpha) +  hg * Math.sin(alpha)));
      acoord.y = (int) (end.y - (dist * Math.sin(alpha) -  hg * Math.cos(alpha)));
      dist = (int)(endwidth+10);
      bcoord.x = (int) (end.x - (dist * Math.cos(alpha) +  hg * Math.sin(alpha)));
      bcoord.y = (int) (end.y - (dist * Math.sin(alpha) -  hg * Math.cos(alpha)));
      if(lengthX < 0)
      {
        dist = (int)(distance - beginwidth-10);
        acoord.x = (int) (end.x + (dist * Math.cos(alpha) - hg * Math.sin(alpha)));
        acoord.y = (int) (end.y + (dist * Math.sin(alpha) + hg * Math.cos(alpha)));
        dist = 10;
        bcoord.x = (int) (end.x + (dist * Math.cos(alpha) - hg * Math.sin(alpha)));
        bcoord.y = (int) (end.y + (dist * Math.sin(alpha) + hg * Math.cos(alpha)));
      }
      g2d.rotate(alpha,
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

  public void moved(Shape s)
  {
    repaint();
  }

  public void setEnd(Point end)
  {
    if(this.end != end)
    {
      this.end = end;
      repaint();
    }
  }

  /**
   * Befindet sich in unmittelbarer Nähe zu Start- oder Endpunkt der Linie
   * eine Shape-Objekt, so wird dieses gespeichert und die Orientierung der
   * Linie an diesem Objekt überprüft
   */
  public void checkShapes()
  {
    Shape s, t;
    // verbindet die Linie zwei Objekte ?
    if(this.anchor_begin)
    {
      if(startShape == null && (s = diagram.shapeAt(this.begin.x, this.begin.y)) != null)
      {
        dist_begin = new Point(begin.x - s.getLocation().x,
                               begin.y - s.getLocation().y);
        begin_orientation = this.checkOrientation(this.begin, s);
        this.setStartShape(s);
      }
    }
    else
    {
      begin_orientation = -1;
      this.setStartShape(null);
    }
    if(this.anchor_end)
    {
      if(endShape == null && (t = diagram.shapeAt(this.end.x, this.end.y)) != null)
      {
        dist_end = new Point(end.x - t.getLocation().x,
                               end.y - t.getLocation().y);
        end_orientation = this.checkOrientation(this.end, t);
        this.setEndShape(t);
      }
    }
    else
    {
      end_orientation = -1;
      this.setEndShape(null);
    }
  }


  /**
   * wo wurde die Linie angesetzt? links=0, rechts=2,
   * unterhalb=3 oder oberhalb=1 des Objektes...
   * kein Fall zutreffend: -1
   * @param line zu verankernde Linie
   * @param shape Shape-Objekt
   * @return
   */
  public int checkOrientation(Point line, Shape shape)
  {
    Point center = new Point(shape.getLocation().x + shape.getSize().x/2,
                             shape.getLocation().y + shape.getSize().y/2);
    String name = shape.getClass().getName();
    if(name.equals("dgrams.ClassObject") && !((ClassObject)shape).getQuali().equals(""))
    {
      center.x = shape.getLocation().x +
                  (shape.getSize().x-((ClassObject)shape).width + 4 )/2;
    }
    if(line.y <= center.y)
    {
      if(line.x < shape.getLocation().x + 5)//center.x-10)
      {
        return 0;
      }
      else if(line.x > shape.getLocation().x + shape.getSize().x-5)//center.x+10)
      {
         return 2;
      }
      return 1;
    }
    else if(line.y > center.y)
    {
      if(line.x < shape.getLocation().x + 5)//center.x-10)
      {
         return 0;
      }
      else if(line.x > shape.getLocation().x + shape.getSize().x - 5)//center.x+10)
      {
        return 2;
      }
      return 3;
    }
    return -1;
  }


   public Point updatePoint(Point p, Shape shape, int orientation, Point dist)
  {
    // wo wird die Linie angesetzt:
    // 0: links vom Objekt
    // 1: oben am Objekt
    // 2: rechts vom Objekt
    // 3: unten am Objekt
    String type = shape.getClass().getName();
    if(orientation == 0)
    {
      p = new Point(shape.getLocation().x,
                    shape.getLocation().y + dist.y);

      if(type.equals("dgrams.Relation")
         || type.equals("dgrams.Decision"))
      {
        Polygon polygon = null;
        if(type.equals("dgrams.Relation"))
          polygon = ((Relation)shape).p;
        else if(type.equals("dgrams.Decision"))
          polygon = ((Decision)shape).p;
        while(!polygon.contains(p))
        {
          p.x += 1;
        }
      }
    }
    else if(orientation == 1)
    {
      p = new Point(shape.getLocation().x + dist.x,
                    shape.getLocation().y);
      if(type.equals("dgrams.Relation")
         || type.equals("dgrams.Decision"))
      {
        Polygon polygon = null;
        if(type.equals("dgrams.Relation"))
          polygon = ((Relation)shape).p;
        else if(type.equals("dgrams.Decision"))
          polygon = ((Decision)shape).p;
        while(!polygon.contains(p))
        {
          p.y += 1;
        }
      }
      else if(type.equals("dgrams.Generalization")
              || type.equals("dgrams.Partition"))
      {
        Polygon polygon = null;
        if(type.equals("dgrams.Generalization"))
          polygon = ((Generalization)shape).p;
        else if(type.equals("dgrams.Partition"))
          polygon = ((Partition)shape).p;
        while(polygon != null && !polygon.contains(p))
        {
          p.y += 1;
        }

      }
    }
    else if(orientation == 2)
    {
      p = new Point(shape.getLocation().x + shape.getSize().x,
                    shape.getLocation().y + dist.y);
      if(type.equals("dgrams.Relation")
       || type.equals("dgrams.Decision"))
    {
      Polygon polygon = null;
      if(type.equals("dgrams.Relation"))
        polygon = ((Relation)shape).p;
      else if(type.equals("dgrams.Decision"))
        polygon = ((Decision)shape).p;
      while(!polygon.contains(p))
      {
        p.x -= 1;
      }
    }
    else if(type.equals("dgrams.Generalization")
            || type.equals("dgrams.Partition"))
    {
      Polygon polygon = null;
      if(type.equals("dgrams.Generalization"))
        polygon = ((Generalization)shape).p;
      else if(type.equals("dgrams.Partition"))
        polygon = ((Partition)shape).p;
      while(polygon != null && !polygon.contains(p))
      {
        p.x -= 1;
      }

    }

    }
    else if(orientation == 3)
    {
      p = new Point(shape.getLocation().x + dist.x,
                    shape.getLocation().y + shape.getSize().y);
      if(type.equals("dgrams.Relation")
       || type.equals("dgrams.Decision"))
    {
      Polygon polygon = null;
      if(type.equals("dgrams.Relation"))
        polygon = ((Relation)shape).p;
      else if(type.equals("dgrams.Decision"))
        polygon = ((Decision)shape).p;
      while(!polygon.contains(p))
      {
        p.y -= 1;
      }
    }
    else if(type.equals("dgrams.Generalization")
            || type.equals("dgrams.Partition"))
    {
      Polygon polygon = null;
      if(type.equals("dgrams.Generalization"))
        polygon = ((Generalization)shape).p;
      else if(type.equals("dgrams.Partition"))
        polygon = ((Partition)shape).p;
      while(polygon != null && !polygon.contains(p))
      {
        p.y -= 1;
      }

    }

    }
    else if(orientation == -1)
    {
    }
    return (Point)p.clone();

  }
  public void setBegin(Point begin)
   {
     if(this.begin != begin)
     {
       this.begin = begin;
       repaint();
     }
   }

   /**
    * Speichern des Shape-Objekts, an dem die Linie beginnt
    * @param s
    */
   public void setStartShape(Shape s)
   {
     if (startShape != null) startShape.removeListener();
     startShape = s;
     if (startShape != null) startShape.addListener(this);
   }

   /**
    * Speichern des Shape-Objekts, an dem die Linie endet
    * @param s
    */
   public void setEndShape(Shape s)
   {
     if (endShape != null) endShape.removeListener();
     endShape = s;
     if (endShape != null) endShape.addListener(this);
   }

  public Point getEnd()
  {
    return end;
  }

  public Point getBegin()
   {
     return begin;
   }

  public void repaint(Rectangle rec)
  {
    diagram.repaint(rec);
  }

  public void repaint()
  {
    if(diagram != null)
    {
      repaint(line.getBounds());
    }
  }

  /**
   * Setzen des Flags für die Anzeige des Auswahlrahmens
   * @param b
   */
  void setSelected(boolean b)
  {
    if (selected != b)
    {
      selected = b;
      repaint();
    }
  }

  public boolean getSelected()
  {
    return selected;
  }

  /**
   * Überprüfung, ob sich die Koordinaten x,y in nächster Umgebung der Linie
   * befinden
   * @param x x-Koordinate
   * @param y y-Koordinate
   * @return true wenn in der Nähe, false wenn nicht in der Nähe
   */
  public boolean contains(int x, int y)
  {
    if(line.ptSegDist(new Point(x, y)) < 5.0 && line.ptSegDist(new Point(x, y)) >= 0.0)
    {
      return true;
    }
    return false;
  }


  public String getTitle()
  {
    return title;
  }

  public int getArrow()
  {
    return arrow;
  }

  public boolean getDashed()
  {
    return dashed;
  }

  public void setDashed(boolean b)
   {

     if(this.dashed != b)
     {
       this.dashed = b;
       repaint();
     }
   }

   public void setArrow(int arrow)
   {

    if(this.arrow != arrow)
    {
      this.arrow = arrow;
      repaint();
    }
  }




  public void setTitle(String title)
  {
    if(!title.equals(this.title))
    {
      this.title = title;
      repaint();
    }
  }

  /**
   * Festlegen der Textgröße in Form eines Rechtecks
   * @param rec
   */
  public void setTextBounds(Rectangle2D rec)
  {
    if(this.textbounds != rec)
    {
      this.textbounds = rec;
    }
  }

  public Rectangle2D getTextBounds()
  {
    return this.textbounds;
  }

  /**
   * Titel für die Linie wird entsprechend dem Linienwinkel ausgerichtet
   * und entlang der Linie eingetragen
   * @param g
   * @param titlelist
   */
  public void drawTitle(Graphics g, Vector titlelist)
  {
    double lengthX = end.x - begin.x;
    double lengthY = end.y - begin.y;
    double alpha = Math.atan(lengthY/lengthX);

    Graphics2D g2d = (Graphics2D)g;
    AffineTransform af = g2d.getTransform();
    g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                         RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_ON);

    Point acoord = new Point();
    double distance = ((Point2D)begin).distance(end);
    int dist = ((int)distance/2) + ((int)textbounds.getWidth()/2);
    int hg = 5;
    if(titlelist.size() > 1)
      hg = titlelist.size()*g.getFont().getSize()-5;
    acoord.x = (int) (end.x - (dist * Math.cos(alpha) - hg * Math.sin(alpha)));
    acoord.y = (int) (end.y - (dist * Math.sin(alpha) + hg * Math.cos(alpha)));
    if(lengthX < 0)
    {
      dist -= ((int)textbounds.getWidth());
      acoord.x = (int) (end.x + (dist * Math.cos(alpha) + hg * Math.sin(alpha)));
      acoord.y = (int) (end.y + (dist * Math.sin(alpha) - hg * Math.cos(alpha)));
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
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_OFF);
  }

  /**
   * Zeichnen eines Primärschlüssels/optionalen Attributs auf
   * die Linie in Form eines ausgefüllten/leeren Kreises
   * @param g
   */
  public void checkOptionality(Graphics g)
  {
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
      g.drawOval(acoord.x-5, acoord.y-5, 10, 10);
    else if(this.primary)
      g.fillOval(acoord.x-5, acoord.y-5, 10, 10);
    else{}
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_OFF);
  }


  /**
   * prüft, welcher Pfeil gezeichnet werden soll:
   * Aggregation, Komposition, Vererbung, normaler Pfeil, kleiner Pfeil
   * oder gar kein Pfeil;
   * Pfeilspitze wird entsprechend dem Linienwinkel ausgerichtet und
   * gezeichnet
   */
  public void checkArrow(Graphics g)
  {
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
      //g.drawOval(acoord.x-5, acoord.y-5, 10, 10);

    }
    else
    {

    }
  }

  public void setMultiplicityBegin(String s)
  {
    if(!this.multiplicity_begin.equals(s))
    {
      this.multiplicity_begin = s;
    }
  }

   public void setMultiplicityEnd(String s)
   {
     if(!this.multiplicity_end.equals(s))
     {
       this.multiplicity_end = s;
     }
   }

   public String getMultiplicityBegin()
   {
     return this.multiplicity_begin;
   }

   public String getMultiplicityEnd()
   {
     return this.multiplicity_end;
   }

   public void setOptionality(boolean b)
   {
     if(this.optional != b)
     {
       this.optional = b;
     }
   }

   public boolean getOptionality()
   {
     return this.optional;
   }

   public void setPrimary(boolean b)
   {
     if(this.primary != b)
     {
       this.primary = b;
     }
   }

   public boolean getPrimary()
   {
     return this.primary;
   }

   public void setLife(boolean b)
   {
     if(this.life != b)
     {
       this.life = b;
     }
   }

   public boolean getLife()
   {
     return this.life;
   }

   public void setRight(boolean b)
   {
     if(this.right != b)
     {
       this.right = b;
     }
   }

   public boolean getRight()
   {
     return this.right;
   }

   public void setLeft(boolean b)
  {
    if(this.left != b)
    {
      this.left = b;
    }
  }

  public boolean getLeft()
  {
    return this.left;
  }

  public void setRoleBegin(String s)
  {
    if(!role_begin.equals(s))
    {
      role_begin = s;
    }
  }

  public String getRoleBegin()
  {
    return role_begin;
  }

  public void setRoleEnd(String s)
  {
    if(!role_end.equals(s))
    {
      role_end = s;
    }
  }

  public String getRoleEnd()
  {
    return role_end;
  }

  public void setAnchorBegin(boolean b)
  {
    if(this.anchor_begin != b)
    {
      this.anchor_begin = b;
    }
  }

  public boolean getAnchorBegin()
  {
    return this.anchor_begin;
  }

  public void setAnchorEnd(boolean b)
  {
    if(this.anchor_end != b)
    {
      this.anchor_end = b;
    }
  }

  public boolean getAnchorEnd()
  {
    return this.anchor_end;
  }


}

