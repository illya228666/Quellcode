package dgrams;

import java.awt.*;
import java.util.*;
import java.util.logging.*;
import java.awt.geom.Rectangle2D;

/**
 * Die Klasse Decision repräsentiert eine Entscheidung in einem Aktivitäts-
 * Diagramm ( -> Raute )
 */

public class Decision extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;
  Polygon p;

  public Decision()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(30, 30);
    this.primary = false;
    logger.log(Level.INFO, "Create new Decision");
  }

  public void paint(Graphics g)
  {
    g.setColor(Color.black);
    int [] x = new int[4];
    int [] y = new int[4];
    this.bounds.setSize(size.x, size.y);
    // Koordinaten für Polygon
    x[0] = location.x;
    x[1] = location.x + size.x/2;
    x[2] = location.x + size.x;
    x[3] = location.x + size.x/2;
    y[0] = location.y + size.y/2;
    y[1] = location.y;
    y[2] = location.y + size.y/2;
    y[3] = location.y + size.y;
    p = new Polygon(x, y, 4);
    g.setColor(Color.black);
    g.drawPolygon(x, y, 4);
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
    return p.contains(x, y);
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