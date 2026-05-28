package dgrams;

import java.awt.Graphics;
import java.awt.*;
import java.util.Vector;
import java.awt.Rectangle;
import java.util.logging.*;
import java.awt.geom.*;

/**
 * Sammlung aller gezeichneten Elemente eines Diagramms in einem Objekt
 */

public class Diagram

{
  public Vector shapes;
  public Vector links;
  public Shape selection;
  public Link selectedLink;
  public DiagramViewer dv;
  Logger logger = Logger.getLogger("dgrams");
  boolean selectedAll;
  String img;
  MediaTracker mt;
  Image image;

  public Diagram(DiagramViewer d)
  {
    shapes = new Vector();
    img = null;
    links = new Vector();
    selectedAll = false;
    this.dv = d;
    logger.log(Level.INFO, "Create new Diagram");
  }


  public void paint(Graphics g)
  {

    if(img != null && !img.equals(""))
    {
      image = Toolkit.getDefaultToolkit().getImage(img);
      mt = new MediaTracker(this.dv);
      mt.addImage(image, 0);
      try {
        mt.waitForAll();
      }
      catch (InterruptedException ex) {
        ex.printStackTrace();
      }
      g.drawImage(image, 0, 0, this.dv);
    }
    image = null;
    mt = null;

    for (int i = 0; i < shapes.size(); i++)
    {
      ((Shape)shapes.elementAt(i)).paint(g);
    }
    for (int i = 0; i < links.size(); i++)
   {
     ((Link)links.elementAt(i)).paint(g);
   }

  }

  public Shape shapeAt(int x, int y)
  {
    for(int i = shapes.size()-1; i >= 0; i--)
    {
      Shape s = (Shape)shapes.elementAt(i);
      if(s.contains(x, y))
      {
        return s;
      }
    }
    return null;
  }


  public Link linkAt(int x, int y)
   {
     for(int i = links.size()-1; i >= 0; i--)
     {
       Link l = (Link)links.elementAt(i);
       l.line = new Line2D.Double(l.getBegin(), l.getEnd());
       if(l.contains(x, y))
       {
         return l;
       }
       l = null;
     }
     return null;
  }





  /**
   * Auswahl setzten für Shape-Objekte
   * @param s Shape-Objekt
   */
  public void select(Shape s)
  {
    if (selection != null)
    {
      selection.setSelected(false);
      if(selectedLink != null)
      {
        selectedLink.setSelected(false);
      }
      selection = s;
    }
    if (selection != null)
    {
      selection.setSelected(true);
    }
    if(selection == null && s != null)
    {
      selection = s;
      s.setSelected(true);
      if(selectedLink != null)
      {
        selectedLink.setSelected(false);
      }
    }

  }

  /**
   * Auswahl setzen für Link-Objekte
   * @param l Link-Objekt
   */

  public void select(Link l)
 {
   if (selectedLink != null)
   {
     selectedLink.setSelected(false);
     if(selection != null)
     {
       selection.setSelected(false);
     }
     selectedLink = l;
   }
   if (selectedLink != null)
   {
     selectedLink.setSelected(true);
   }
   if(selectedLink == null && l != null)
   {
     selectedLink = l;
     l.setSelected(true);
     if(selection != null)
     {
       selection.setSelected(false);
     }
   }

  }


  public void repaint(Rectangle rec)
  {
    dv.repaint(rec);
  }

  public void repaint()
  {
    dv.repaint();
  }

  public void addShape(Shape s)
  {
    shapes.add(s);
  }

  public void removeShape(Shape s)
  {
    shapes.remove(s);
  }

  public void addLink(Link l)
  {
    links.add(l);
  }

  public void removeLink(Link l)
  {
    links.remove(l);
  }

  public Vector getShapes()
  {
    return shapes;
  }

  public Vector getLinks()
  {
    return links;
  }

  public void selectAll()
  {
    for(int i= 0; i< shapes.size(); i++)
    {
      ((Shape)shapes.elementAt(i)).setSelected(true);
    }
    for(int i= 0; i< links.size(); i++)
    {
      ((Link)links.elementAt(i)).setSelected(true);
    }
    selectedAll = true;
  }

  public void deselectAll()
  {
    for(int i= 0; i< shapes.size(); i++)
    {
      ((Shape)shapes.elementAt(i)).setSelected(false);
    }
    for(int i= 0; i< links.size(); i++)
    {
      ((Link)links.elementAt(i)).setSelected(false);
    }
    selectedAll = false;
 }

 public void setImage(String img)
 {
   this.img = img;
   repaint();
 }

 public String getImage()
 {
   return this.img;
 }


}