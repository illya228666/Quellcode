package dgrams;


import java.awt.*;
import java.util.*;
import java.awt.geom.Rectangle2D;
import java.util.logging.*;

/**
 * Die Klasse End repräsentiert einen Endzustand in einem Aktivitäts-
 * Diagramm ( -> ausgefüllter Kreis mit umschließenden Ring )
 */

public class End extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;

  public End()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(23, 23);
    this.primary = false;
    logger.log(Level.INFO, "Create new End");
  }

  public void paint(Graphics g)
  {
    int [] x = new int[4];
    int [] y = new int[4];
    this.bounds.setSize(size.x, size.y);
    g.setColor(Color.black);
    Graphics2D g2d = (Graphics2D)g;
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_ON);
    g.fillOval(location.x+5, location.y+5, size.x-9, size.y-9);
    g.drawOval(location.x, location.y, size.x, size.y);
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                         RenderingHints.VALUE_ANTIALIAS_OFF);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;


    // Markierung ausgeben (in Hellgrau)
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
    this.bounds.width += 5;
    this.bounds.height += 5;
    boolean test = this.bounds.contains(x, y);
    this.bounds.width -= 5;
    this.bounds.height -= 5;
    return test;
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
      size.y = y;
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