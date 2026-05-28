package dgrams;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.util.*;
import java.util.logging.*;

/**
 * Die Klasse UseCase repräsentiert einen Anwendungsfall aus dem Anwen-
 * dungsfall-Diagramm ( -> Ellipse )
 */

public class UseCase extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;

  public UseCase()
  {
    this.title = "";
    this.bounds = new Rectangle();
    size = new Point(120, 50);
    primary = false;
    logger.log(Level.INFO, "Create new UseCase");
  }

  public void paint(Graphics g)
  {
    Vector titlelist = prepareTitle(g);
    checkSize();
    this.bounds.setSize(size.x, size.y);
    g.setColor(Color.black);
    g.drawOval(location.x, location.y, size.x, size.y);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;

    if(titlelist != null)
     {
       // Zentrierung der Beschriftung
       int height = g.getFont().getSize();
       if(titlelist.size() == 1)
       {
         height = 4;
         g.drawString((String)titlelist.firstElement(),
                      (int)(center_x - (textbounds.getWidth()/2))+4,
                      (center_y)+height);
       }
       else
       {
         int h = titlelist.size() * height;
         for(int i=0; i<titlelist.size(); i++)
         {
           String s = (String)titlelist.elementAt(i);
           g.drawString(s,
                        (int)(center_x - (g.getFontMetrics().stringWidth(s)/2))+4,
                        center_y-h/2 + height);
           height += g.getFont().getSize();
         }
       }
    }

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
   return null;
  }

  public boolean contains (int x, int y)
  {
    this.bounds.width += 5;
    this.bounds.height += 5;
    boolean test = this.bounds.contains(x, y);
    this.bounds.width -= 5;
    this.bounds.height -= 5;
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
    this.size.x = x;
    this.size.y = y;
    this.bounds.setSize(x, y);
    repaint();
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
      if(textbounds.getWidth() >= 3*(size.x/4))
      {
        size.x = (int)textbounds.getWidth() + size.x/2+6;
      }

      else if(textbounds.getWidth() < size.x/2)
      {
        size.x = (int)textbounds.getWidth()+4;
        if(size.x < 120) size.x = 120;
      }

      if(textbounds.getHeight() >= ((size.y/4)*3))
      {
        size.y = (int)textbounds.getHeight() + size.y/2+8;
      }

      else if(textbounds.getHeight() < size.y/2)
      {
        size.y = (int)textbounds.getHeight();
        if(size.y < 50) size.y = 50;
      }
    }
    else
    {
      size.x = 120;
      size.y = 50;
    }
  }
}
