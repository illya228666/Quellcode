package dgrams;

import javax.swing.JPanel;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.*;
import java.awt.Point;
import java.awt.*;
import java.awt.image.*;
import java.util.*;
import java.util.logging.*;

/**
 * Zeichenfläche des Editors, zum Zeichnen der Diagramme
 */

public class DiagramViewer extends JPanel

{
  public Diagram diagram;
  public DragSimulation ds;
  public ScaleSimulation ss;
  public Link link;
  public PolyLink polylink;
  public View view;
  public boolean scale = false;
  public boolean line = false;
  public boolean polyline = false;
  public boolean selected = false;
  Vector coords = new Vector();
  public int x, y;
  public int old_x, old_y;
  public AddConnection ac;
  public String img;
  public Dimension origin_size;
  Point beg, en;
  Vector points;


  public DiagramViewer(View v)
  {
    super();
    view = v;

    diagram = new Diagram(this);
    view.logger.log(Level.INFO, "Create new DiagramViewer");
    init();
    try
    {
      jbInit();
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
  }

  public void init()
  {
  }

  public void paint(Graphics g)
  {
    super.paint(g);

    if(diagram != null)
    {
      diagram.paint(g);
    }
  }

  private void jbInit() throws Exception
  {
    this.setBackground(Color.white);
    this.setEnabled(true);
    this.origin_size = this.getSize();
    this.addMouseMotionListener(new java.awt.event.MouseMotionAdapter()
    {
      public void mouseDragged(MouseEvent e)
      {
        this_mouseDragged(e);
      }
    });
    this.addMouseListener(new java.awt.event.MouseAdapter()
    {
      public void mousePressed(MouseEvent e)
      {
        this_mousePressed(e);
      }
      public void mouseReleased(MouseEvent e)
      {
        this_mouseReleased(e);
      }
    });
    setVisible(true);
    this.addKeyListener(new java.awt.event.KeyAdapter() {
      public void keyPressed(KeyEvent e) {
        this_keyPressed(e);
      }
    });

  }

  /**
   * bei Rechtsklick -> Soll ein Popup-Menü geöffnet werden?
   * bei normalem Mausklick -> Wurde ein Objekt oder eine Linie selektiert?
   * @param e
   */
  void this_mousePressed(MouseEvent e)
  {
    diagram.deselectAll();
    checkPopupMenu(e);
    old_x = e.getX();
    old_y = e.getY();
    diagram.select(diagram.shapeAt(old_x, old_y));
    diagram.select(diagram.linkAt(old_x, old_y));
    try{
      if (diagram.selection != null) {
        if (!diagram.selection.getClass().equals(Class.forName(
            "dgrams.SystemBorder"))
            &&
            !diagram.selection.getClass().equals(Class.forName("dgrams.Package"))
            &&
            !diagram.selection.getClass().equals(Class.forName("dgrams.ControlFocus"))
            &&
            !diagram.selection.getClass().equals(Class.forName("dgrams.Transition"))
            &&
            !diagram.selection.getClass().equals(Class.forName("dgrams.SubCondition"))) {
          // das ausgewählte Objekt kann nicht skaliert werden
          view.jToggleButtonScale.setEnabled(false);
        }
        else {
          // das ausgewählte Objekt kann skaliert werden
          view.jToggleButtonScale.setEnabled(true);
        }
        if (!diagram.selection.getClass().equals(Class.forName(
            "dgrams.Partition"))
            &&
            !diagram.selection.getClass().equals(Class.forName("dgrams.Generalization"))) {
          // das ausgewählte Objekt kann nicht gespiegelt werden
          view.jButtonMirror.setEnabled(false);
        }
        else {
          // das ausgewählte Objekt kann gespiegelt werden
          view.jButtonMirror.setEnabled(true);
        }
      }
      if (diagram.selectedLink != null)
      // das ausgewählte Objekt ist eine Linie
      {
        beg = diagram.selectedLink.getBegin();
        en = diagram.selectedLink.getEnd();
        if(diagram.selectedLink.getClass().equals(Class.forName("dgrams.PolyLink")))
           points = (Vector)((PolyLink)diagram.selectedLink).getPoints().clone();
        view.jToggleButtonScale.setEnabled(false);
        view.jButtonMirror.setEnabled(false);
      }
    }catch(ClassNotFoundException cnfe)
    {
      cnfe.printStackTrace();
    }
  }

  void this_mouseDragged(MouseEvent e)
  {
    if(scale)
      // Skalier-Modus ein
    {
      polyline = false;
      if(diagram.selection != null)
     {
       if (ss == null)
       {
         ss = new ScaleSimulation(diagram.selection);
         diagram.addShape(ss);
       }
       else
       {
         ss.setSize(e.getX()-ss.location.x,
                    e.getY()-ss.location.y);
       }
     }
      repaint();
    }
    else if(polyline)
      // Polyline zeichnen
    {
      x = e.getX();
      y = e.getY();

      if(polylink == null)
      {
        coords.add(new Point(x, y));
        polylink = new PolyLink(diagram, coords);
        diagram.addLink(polylink);
      }
      if(link == null)
      {
        link = new Link(diagram, new Point(old_x, old_y), new Point(x, y));
        link.setStartShape(null);
        link.setEndShape(null);
        diagram.addLink(link);
      }
      else
      {
        link.setStartShape(null);
        link.setEndShape(null);
        link.setEnd(new Point(x, y));
      }

      repaint();
    }
    else if(line)
      // Linie zeichnen
    {
      polyline = false;
      x = e.getX();
      y = e.getY();
      if(link == null)
      {
        link = new Link(diagram, new Point(old_x, old_y), new Point(x, y));
        link.setStartShape(null);
        link.setEndShape(null);
        diagram.addLink(link);
      }
      else
      {
        link.setStartShape(null);
        link.setEndShape(null);
        link.setEnd(new Point(x, y));
      }
      repaint();
    }
    else
      // normales "Dragging"
    {
      polyline = false;
      if(diagram.selection != null)
        // Shape-Objekt verschieben
      {
        int dx = old_x - diagram.selection.getLocation().x;
        int dy = old_y - diagram.selection.getLocation().y;
        if (ds == null)
        {
          ds = new DragSimulation(diagram.selection);
          diagram.addShape(ds);
        }
        else
        {
          ds.setLocation(new Point(e.getX()-dx, e.getY()-dy));
        }
      }
      else if(diagram.selectedLink != null)
        // Link-Objekt verschieben
      {
        try {
          if (diagram.selectedLink.getClass().equals(Class.forName(
                "dgrams.Link"))) {
            if (link == null) {
              link = new Link(diagram, (Point)diagram.selectedLink.getBegin().clone(),
                              (Point)diagram.selectedLink.getEnd().clone());
              if(!diagram.selectedLink.getAnchorBegin())
              {
                link.setAnchorBegin(false);
              }
              if(!diagram.selectedLink.getAnchorEnd())
              {
                link.setAnchorEnd(false);
              }
              link.setTitle(diagram.selectedLink.getTitle());
              diagram.addLink(link);
            }
            else {
              int dx = old_x - e.getX();
              int dy = old_y - e.getY();
              link.setBegin(new Point(beg.x - dx, beg.y - dy));
              link.setEnd(new Point(en.x - dx, en.y - dy));
            }
          }
          else {
            // zu verschiebende Linie ist eine PolyLinie
            if (diagram.selectedLink.getClass().equals(Class.forName(
                  "dgrams.PolyLink")))
            {
              if (polylink == null) {
                polylink = new PolyLink(diagram, points);
                if(!diagram.selectedLink.getAnchorBegin())
                {
                  polylink.setAnchorBegin(false);
                }
                if(!diagram.selectedLink.getAnchorEnd())
                {
                  polylink.setAnchorEnd(false);
                }
                polylink.setTitle(diagram.selectedLink.getTitle());
                diagram.addLink(polylink);
              }
              else {
                int dx = old_x - e.getX();
                int dy = old_y - e.getY();
                Vector v = new Vector();
                for (int i = 0; i < points.size(); i++)
                {
                  Point temp = (Point)((Point)points.elementAt(i)).clone();
                  temp.x -= dx;
                  temp.y -= dy;
                  v.add(temp);
                }
                polylink.setPoints(v);
              }
            }
          }
        }
        catch (ClassNotFoundException cnfe) {
          cnfe.printStackTrace();
        }
      }
      repaint();
    }
  }

  void this_mouseReleased(MouseEvent e)
  {
    checkPopupMenu(e);
    Command com = null;
    if(scale && diagram.selection != null)
      // Skalier-Modus ein
    {
      diagram.removeShape(ss);
      com = new Scaling(diagram.selection, ss.bounds.width , ss.bounds.height);
      ss = null;
    }
    else if(polyline)
    {
      // Polylinie zeichnen
      if(polylink != null)
      {
        if(e.getClickCount() > 1)
        {
          diagram.removeLink(link);
          diagram.removeLink(polylink);
          polylink.getPoints().removeElementAt(polylink.getPoints().size()-1);
          polylink.setStartShape(null);
          polylink.setEndShape(null);
          com = new AddPolyLink(diagram, polylink.getPoints(), false, 0);
          polyline = false;
          coords = new Vector();
          polylink = null;
          link = null;
        }
        else
        {
          diagram.removeLink(link);
          coords.add(new Point(e.getX(), e.getY()));
          polylink.setStartShape(null);
          polylink.setEndShape(null);
          polylink.points = (Vector)coords.clone();
          link = null;
        }
      }
    }
    else if(line)
      // Linie zeichnen
    {
      if(link != null)
      {
        diagram.removeLink(link);
        com = new AddConnection(diagram, new Point(old_x, old_y), new Point(x, y), false, 0);
        link = null;
      }
    }
    else
    {
      if(ds != null && diagram.selection != null)
        // Objekt verschieben
      {
        diagram.removeShape(ds);
        com = new Movement(diagram.selection, ds.getLocation());
        ds = null;
      }
      if(diagram.selectedLink != null)
      {
        try {
          if (link != null &&
              diagram.selectedLink.getClass().equals(Class.
              forName("dgrams.Link")))
          // Linie verschieben
          {
            diagram.removeLink(link);
            com = new LinkMovement(diagram.selectedLink, (Point)link.getBegin().clone(),
                                   (Point)link.getEnd().clone());
            link = null;
          }
          else if(polylink != null && diagram.selectedLink.getClass().equals(
                Class.forName("dgrams.PolyLink")))
             // Polylinie verschieben
          {
            diagram.removeLink(polylink);
            com = new PolyLinkMovement((PolyLink)diagram.selectedLink, polylink.getPoints());
            polylink = null;
          }
        }
        catch (ClassNotFoundException cfne)
        {
          view.logger.log(Level.SEVERE, "Error after Movement of Line!", cfne);
        }
      }
    }
    if(com != null)
      // Ausführung des entsprechenden Kommandos
    {
      view.cp.execute(com);
    }
    scale = false;
    view.jToggleButtonScale.setSelected(false);
    line = false;
    resize();
    this.getParent().repaint();
    this.requestFocus();
  }

  void this_mouseClicked(MouseEvent e)
  {
    checkPopupMenu(e);
  }


  /**
   * Öffnen eines Kontextmenüs durch drücken der rechten Maustaste
   * @param e
   */
  public void checkPopupMenu(MouseEvent e)
  {
    if(e.isPopupTrigger())
    {
     if(diagram.linkAt(e.getX(), e.getY()) != null)
        // Kontextmenü für eine Linie öffnen, wenn Linie markiert
      {
        LinkPopupMenu lpm = new LinkPopupMenu(this.view);
        lpm.show(e.getComponent(), e.getX(), e.getY());
      }
      Shape temp;
      if((temp = diagram.shapeAt(e.getX(), e.getY())) != null)
        // Kontextmenü für ein Objekt öffnen, wenn ein Objekt markiert
      {
        try{
          if(temp.getClass().equals(Class.forName("dgrams.Attribute")))
          {
            ShapePopupMenu spm = new ShapePopupMenu(this.view);
            spm.show(e.getComponent(), e.getX(), e.getY());
          }
          else if(temp.getClass().equals(Class.forName("dgrams.ClassObject")))
          {
            ClassPopupMenu cpm = new ClassPopupMenu(this.view);
            cpm.show(e.getComponent(), e.getX(), e.getY());
          }
          else if(temp.getClass().equals(Class.forName("dgrams.Condition")))
          {
            ConditionPopupMenu conpm = new ConditionPopupMenu(this.view);
            conpm.show(e.getComponent(), e.getX(), e.getY());
          }
          else if(temp.getClass().equals(Class.forName("dgrams.ControlFocus")))
          {
            SequencePopupMenu seqpm = new SequencePopupMenu(this.view);
            seqpm.show(e.getComponent(), e.getX(), e.getY());
          }
          else if(temp.getClass().equals(Class.forName("dgrams.SeqObject")))
          {
            SeqObjectPopupMenu seq = new SeqObjectPopupMenu(this.view);
            seq.show(e.getComponent(), e.getX(), e.getY());
          }
          else if(temp.getClass().equals(Class.forName("dgrams.Package")))
          {
            PackagePopupMenu ppm = new PackagePopupMenu(this.view);
            ppm.show(e.getComponent(), e.getX(), e.getY());
          }
        }catch(ClassNotFoundException cnfe)
        {
          cnfe.printStackTrace();
        }
      }
    }
  }

  /**
   * Anpassen der Zeichenfläche, wenn die Zeichnung über den rechten oder
   * unteren Rand hinausgeht -> Einblenden von Scrollbars
   */
  public void resize()
  {
    Point old = new Point(-1, -1);
    if(diagram.getImage() != null && !diagram.getImage().equals(""))
    {
      Image image = Toolkit.getDefaultToolkit().getImage(diagram.getImage());
      int w = image.getWidth(null);
      int h = image.getHeight(null);
      old.x = w;
      old.y = h;
    }

    for(int i = 0; i < diagram.getShapes().size(); i++)
    {
      Shape s = (Shape)diagram.getShapes().elementAt(i);
      Point temp = new Point(s.location.x + s.getSize().x,
                             s.location.y + s.getSize().y);
      if(temp.x > origin_size.width && temp.x > old.x)
        old.x = temp.x;
      if(temp.y > origin_size.height && temp.y > old.y)
        old.y = temp.y;
    }
    for(int i = 0; i < diagram.getLinks().size(); i++)
    {
      Link l = (Link)diagram.getLinks().elementAt(i);
      if(l.begin.x > origin_size.width && l.begin.x > old.x)
        old.x = l.begin.x;
      if(l.end.x > origin_size.width && l.end.x > old.x)
        old.x = l.end.x;
      if(l.begin.y > origin_size.height && l.begin.y > old.y)
        old.y = l.begin.y;
      if(l.end.y > origin_size.height && l.end.y > old.y)
        old.y = l.end.y;
      try{
        if(l.getClass().equals(Class.forName("dgrams.PolyLink")))
        {
          for(int j=0; j<((PolyLink)l).points.size(); j++)
          {
            Vector temp = ((PolyLink)l).points;
            Point actual = (Point)temp.elementAt(j);
            if(actual.x > origin_size.width && actual.x > old.x)
              old.x = actual.x;
            if(actual.y > origin_size.height && actual.y > old.y)
              old.y = actual.y;
          }
        }
      }catch(Exception e)
      {
        e.printStackTrace();
      }
    }
    if(old.x <= origin_size.width)
      old.x = origin_size.width;
    if(old.y <= origin_size.height)
      old.y = origin_size.height;
    this.setPreferredSize(new Dimension(old.x+5, old.y+5));
    this.setMinimumSize(new Dimension(old.x+5, old.y+5));
    this.setMaximumSize(new Dimension(old.x+5, old.y+5));
    this.getParent().doLayout();
    this.getParent().validate();
  }

  /**
   * Bedienung des Programms über Tastatur:
   * Objekte verschieben mittels Cursor-Tasten
   * Objekte löschen mittels "Entf"
   */
  void this_keyPressed(KeyEvent e) {
    Command cm = null;
    Shape s = diagram.selection;
    Link l = diagram.selectedLink;
    Vector shapes = new Vector();
    Vector links = new Vector();
    boolean all = diagram.selectedAll;
    String type = null;
    if(l != null)
      type = l.getClass().getName();
    if(e.getKeyCode() == e.VK_DELETE)
    // Löschen mit "Entf"
    {
      if(all)
      {
        cm = new RemoveAll(diagram.getShapes(), diagram.getLinks(), diagram);
      }
      else if(s != null)
      {
        cm = new Removement(s, diagram);
      }
      else if(l != null)
      {
        cm = new Removement(l, diagram);
      }

    }
    else if(e.getKeyCode() == e.VK_DOWN)
    // nach unten bewegen
    {
      if(all)
      {
        cm = new MoveAll(diagram.shapes, diagram.links, diagram, 0, 1);
      }
      else if(s != null)
      {
        shapes.add(s);
        cm = new MoveAll(shapes, links, diagram, 0, 1);
      }
      else if(l != null)
      {
        links.add(l);
        cm = new MoveAll(shapes, links, diagram, 0, 1);

      }
    }
    else if(e.getKeyCode() == e.VK_UP)
    // nach unten bewegen
    {
      if(all)
        cm = new MoveAll(diagram.shapes, diagram.links, diagram, 0, -1);
      else if(s != null)
      {
        shapes.add(s);
        cm = new MoveAll(shapes, links, diagram, 0, -1);
      }
      else if(l != null)
      {
        links.add(l);
        cm = new MoveAll(shapes, links, diagram, 0, -1);
      }
    }
    else if(e.getKeyCode() == e.VK_RIGHT)
    // nach rechts bewegen
    {
      if(all)
        cm = new MoveAll(diagram.shapes, diagram.links, diagram, 1, 0);
      else if(s != null)
      {
        shapes.add(s);
        cm = new MoveAll(shapes, links, diagram, 1, 0);
      }
      else if(l != null)
      {
        links.add(l);
        cm = new MoveAll(shapes, links, diagram, 1, 0);
      }
    }
    else if(e.getKeyCode() == e.VK_LEFT)
    // nach links bewegen
    {
      if(all)
        cm = new MoveAll(diagram.shapes, diagram.links, diagram, -1, 0);
      else if(s != null)
      {
        shapes.add(s);
        cm = new MoveAll(shapes, links, diagram, -1, 0);
      }
      else if(l != null)
      {
        links.add(l);
        cm = new MoveAll(shapes, links, diagram, -1, 0);
      }
    }
    if(cm != null)
    // Kommando ausführen
    {
      view.cp.execute(cm);
      diagram.repaint();
      this.resize();
    }
  }
}