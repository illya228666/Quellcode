package dgrams;

/**
 * <p>Überschrift: Dgrams - Editor zur eER-/UML-Modellierung</p>
 * <p>Beschreibung: Modellierungswerkzeuge für eER- und UML-Diagramme</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Organisation: </p>
 * @author Anika Otten
 * @version 1.0
 */

import java.awt.Graphics;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.geom.Rectangle2D;
import java.util.logging.*;


/**
 * Die Klasse Partition repräsentiert eine Partitionierung in einem Entity-
 * Relationship-Modells ( -> Raute )
 */

public class Partition extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;
  Polygon p;


  public Partition()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(30, 40);
    this.primary = false;
    this.mirror = false;
    logger.log(Level.INFO, "Create new Partition");
  }

  public void paint(Graphics g)
  {
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;
    int [] x = new int[3];
    int [] y = new int[3];

    // Koordinaten für Polygon
    if(this.mirror == false)
    {
      x[0] = location.x;
      x[1] = location.x + size.x;
      x[2] = location.x;
      y[0] = location.y;
      y[1] = location.y + size.y/2;
      y[2] = location.y + size.y;
      p = new Polygon(x, y, 3);
      g.setColor(Color.black);
      g.drawLine(location.x+7, center_y-2, center_x, center_y-2);
      g.drawLine(location.x+7, center_y+2, center_x, center_y+2);
    }
    else
    {
      x[0] = location.x + size.x;
      x[1] = location.x;
      x[2] = location.x + size.x;
      y[0] = location.y;
      y[1] = location.y + size.y/2;
      y[2] = location.y + size.y;
      g.setColor(Color.black);
      g.drawLine(location.x+15, center_y-2, center_x+7, center_y-2);
      g.drawLine(location.x+15, center_y+2, center_x+7, center_y+2);
    }
    g.drawPolygon(x, y, 3);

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