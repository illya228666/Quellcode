package dgrams;



import java.awt.*;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.geom.Rectangle2D;
import java.util.logging.*;

/**
 * Anzeige eines grauen Rahmens während des Skalier-Vorgangs.
 * Der Rahmen simuliert die neue Größe des Shape-Objektes.
 */
public class ScaleSimulation extends Shape
{
  String title;
  Image dragImage;
  Point size;
  Rectangle2D textbounds;
  boolean primary;
  Shape shape;

  public ScaleSimulation(Shape s)
  {
    this.shape = s;
    this.bounds = new Rectangle();
    this.setSize(s.getSize().x, s.getSize().y);
    this.setLocation(new Point(s.getLocation().x, s.getLocation().y));
    logger.log(Level.INFO, "Create new ScaleSimulation");
  }

  boolean contains(int x, int y)
  {
    return bounds.contains(x, y);
  }

  void paint(Graphics g)
  {
    g.setColor(Color.lightGray);
    g.drawRect(this.location.x, this.location.y, this.size.x, this.size.y);
    g.setColor(Color.black);
  }


  public void setTitle(String s)
  {
    this.title = s;
  }

  public String getTitle()
  {
    return this.title;
  }

  public void setSize(int x, int y)
  {
    if(shape.getClass().getName().equals("dgrams.Transition"))
    {
      y = 5;
    }
    if(shape.getClass().getName().equals("dgrams.ControlFocus"))
    {
      if(((ControlFocus)shape).getVertical())
        x = 15;
      else
        y = 15;
    }
    this.size = new Point(x, y);
    this.bounds.setSize(x, y);
    repaint(this.bounds);
  }

  public Point getSize()
 {
   return this.size;
  }


  public void setTextBounds(Rectangle2D rec)
   {
     if(this.textbounds != rec)
     {
       this.textbounds = rec;
     }
   }

   public boolean getPrimary()
    {
      return primary;
    }

    public void setPrimary(boolean b)
    {
      if(b != this.primary)
      {
        this.primary = b;
      }
   }

   public Rectangle2D getTextBounds()
   {
     return this.textbounds;
  }
}