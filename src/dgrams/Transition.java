package dgrams;



import java.awt.Graphics;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.util.*;
import java.awt.*;
import java.util.logging.*;

/**
 * Die Klasse Transition repräsentiert ein Splitting/eine Synchronisation
 * in einem Aktivitäts-Diagramm ( -> flaches schwarzes Rechteck )
 */

public class Transition extends Shape
{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;


  public Transition()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(120, 5);
    this.textbounds = null;
    this.primary = false;
    logger.log(Level.INFO, "Create new Transition");
  }

  public void paint(Graphics g)
  {
    this.bounds.setSize(size.x, size.y);
    g.setColor(Color.black);
    g.fillRect(location.x, location.y, size.x, size.y);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;


    // Markierung ausgeben (in hellgrau)
    if(getSelected())
    {
      g.setColor(Color.gray);

      g.fillRect(location.x-4, location.y-4, 4, 4);
      g.fillRect(location.x-4, location.y-4 + size.y+4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4+size.y+4, 4, 4);
    }
  }



  public boolean contains(int x, int y)
  {
    this.bounds.setBounds(this.bounds.x - 4,
                          this.bounds.y - 4,
                          this.bounds.width + 8,
                          this.bounds.height + 8);
    boolean test = this.bounds.contains(x, y);
    this.bounds.setBounds(this.bounds.x + 4,
                          this.bounds.y + 4,
                          this.bounds.width - 8,
                          this.bounds.height - 8);
    return test;

    //return this.bounds.contains(x, y);
  }

  public String getTitle()
  {
    return title;
  }

  public void setTitle(String title)
  {
    if(!title.equals(this.title))
    {
      this.title = title;
      repaint();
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



  public void setSize(int x, int y)
  {
    if(!(size.x == x && size.y == y))
    {
      size.x = x;
      size.y = 5;
      this.bounds.setSize(x, y);
      repaint(bounds);
    }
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

  public Rectangle2D getTextBounds()
  {
    return this.textbounds;
  }


}
