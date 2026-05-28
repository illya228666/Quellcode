package dgrams;


import java.awt.*;
import java.awt.geom.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.logging.*;

 /**
  * Die Klasse Shape ist die Oberklasse zu allen möglichen Objekten die im
  * Diagramm gezeichnet werden können, wie z.B. Entities, Attribute, Klassen,
  * etc. Linien (Objekte der Klasse Link) zählen jedoch nicht dazu.
  */
abstract class Shape
{
  boolean selected;
  Rectangle bounds;
  Diagram diagram;
  int center_x, center_y;
  boolean primary;
  Point location;
  ShapeListener listener;
  boolean mirror = false;
  boolean set = false;
  Logger logger = Logger.getLogger("dgrams");

  abstract void paint (Graphics g);
  abstract boolean contains (int x, int y);
  abstract void setTitle(String text);
  abstract String getTitle();
  abstract void setPrimary(boolean b);
  abstract boolean getPrimary();
  abstract void setSize(int x, int y);
  abstract Point getSize();
  abstract Rectangle2D getTextBounds();

  void repaint()
  {
    repaint(bounds);
  }

  void repaint(Rectangle rect)
  {
    if (diagram != null)
    {
      diagram.repaint(rect);
    }
  }

  // Listener ...
  public void moved() {
    if (listener != null) listener.moved(this);
  }

  public Point getLocation()
  {
    return location;
  }

  public void setLocation(Point p) {
    if(!(this.location == p))
    {
      this.location = p;
      this.setBounds(new Rectangle(this.location.x, this.location.y, getSize().x,
                                   getSize().y));
      repaint();
    }
  }

  public void setBounds(Rectangle b) {
    boolean moved = !bounds.getLocation().equals(b.getLocation());
    if(!(bounds == b))
    {
      bounds = b;
    }
    if (moved)
      moved();
    repaint();
  }

  public Rectangle getBounds()
  {
    return bounds;
  }

  public void addListener(ShapeListener l) {
    //listener = ShapeListener.add(l, listener);
    listener = l;
  }

  public void removeListener()
    // analog zu addListener
  {
    if(listener != null)
    {
      ((Link)listener).startShape = null;
      ((Link)listener).endShape = null;
      ((Link)listener).begin_orientation = -1;
      ((Link)listener).end_orientation = -1;
      listener = null;
    }
  }




  public void setSelected(boolean b)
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

}