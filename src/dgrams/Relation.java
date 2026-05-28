package dgrams;


import java.awt.*;
import java.util.*;
import java.awt.geom.Rectangle2D;
import java.util.logging.*;

/**
 * Die Klasse Relation repräsentiert eine Beziehung in einem Entity-
 * Relationship-Modells ( -> Raute )
 */

public class Relation extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;
  Polygon p;

  public Relation()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(30, 30);
    this.primary = false;
    logger.log(Level.INFO, "Create new Relation");
  }

  public void paint(Graphics g)
  {
    g.setColor(Color.black);
    int [] x = new int[4];
    int [] y = new int[4];
    Vector titlelist = prepareTitle(g);
    checkSize();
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

    if(titlelist != null)
    {
      // Zentrierung der Beschriftung
      int height = 4;
      if(titlelist.size() == 1)
      {
        height = 4;
        g.drawString((String)titlelist.firstElement(),
                     (int)(center_x - (textbounds.getWidth()/2))+4,
                     (center_y)+height);
      }
      else
      {
        for(int i=0; i<titlelist.size(); i++)
        {
          String s = (String)titlelist.elementAt(i);
          g.drawString(s,
                       (int)(center_x - (g.getFontMetrics().stringWidth(s)/2))+4,
                       center_y - (int)(textbounds.getHeight()/4) + height);
          height += g.getFont().getSize();
        }
      }
    }

    // Markierung ausgeben (in Hellgrau)
    if(getSelected())
    {
      g.setColor(Color.gray);

      g.fillRect(location.x-4, location.y-4, 4, 4);
      g.fillRect(location.x-4, location.y-4 + size.y+4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4+size.y+4, 4, 4);
      g.setColor(Color.black);
    }
  }


  public Vector prepareTitle(Graphics g)
  {
   Font font = g.getFont();
   FontMetrics fm = g.getFontMetrics(font);
   Vector vec = new Vector();
   int maxwidth = -1;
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
     this.setTextBounds(new Rectangle(maxwidth+4, font.getSize()*vec.size()));
     return vec;
   }
   else
   {
     this.setTextBounds(null);
     return null;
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


  public void checkSize()
  {
    if(this.textbounds != null)
    {
      if(textbounds.getWidth() >= (size.x/4)+4)
      {
        size.x = (int)textbounds.getWidth()+(size.x/2)+4;
      }
      if(textbounds.getHeight() >= size.y/4)
      {
        size.y = (int)textbounds.getHeight()+(size.y/2)+4;
      }
      if(textbounds.getWidth() < size.x)
      {
        size.x = (int)textbounds.getWidth()+(size.x/4);
        if(size.x < 30) size.x = 30;
      }
      if(textbounds.getHeight() < size.y/2)
      {
        size.y = (int)textbounds.getHeight();
        if(size.y < 30) size.y = 30;
      }
    }
    else
    {
      size.x = 30;
      size.y = 30;
    }
  }
}