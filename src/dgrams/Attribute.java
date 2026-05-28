package dgrams;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.util.*;
import java.util.logging.*;


/**
 * Die Klasse Attribute repräsentiert ein Attribut aus dem Entity-
 * Relationship-Modell ( -> abgerundetes Rechteck )
 */

public class Attribute extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;

  public Attribute()
  {
    this.title = "";
    this.bounds = new Rectangle();
    size = new Point(50, 30);
    primary = false;
    set = false;
    logger.log(Level.INFO, "Create new Attribute");
  }

  public void paint(Graphics g)
  {
    Vector titlelist = prepareTitle(g);
    checkSize();
    if(set)
    {
      this.bounds.setSize(size.x+15, size.y);
    }
    else
    {
      this.bounds.setSize(size.x, size.y);
    }
    g.setColor(Color.black);
    g.drawRoundRect(location.x, location.y, bounds.width, size.y, 20, 20);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;

    if(titlelist != null)
     {
       // Zentrierung der Beschriftung
       int height = g.getFont().getSize();
       if(titlelist.size() == 1)
       {
         height = 4;
         g.drawString((String)titlelist.firstElement(), (int)(center_x - (textbounds.getWidth()/2))+4, (center_y)+height);
         if(this.primary)
           // Hinzufügen des Primärschlüssels durch Unterstreichen des Titels
         {
           g.drawLine((int)(center_x - (textbounds.getWidth()/2))+4,
                      center_y+6 ,
                      (int)(((center_x - (textbounds.getWidth()/2))) + textbounds.getWidth()),
                      center_y+6);
         }

       }
       else
       {
         height += 2;
         for(int i=0; i<titlelist.size(); i++)
         {
           String s = (String)titlelist.elementAt(i);
           g.drawString(s, (int)(center_x - (g.getFontMetrics().stringWidth(s)/2)+2), location.y + height);
           if(this.primary)
             // Hinzufügen des Primärschlüssels durch Unterstreichen des Titels
           {
             g.drawLine((int)(center_x - (g.getFontMetrics().stringWidth(s)/2))+2,
                        location.y + height + 1,
                        (int)(((center_x - (g.getFontMetrics().stringWidth(s)/2))) +
                              g.getFontMetrics().stringWidth(s)),
                        location.y + height + 1);
           }
           height += g.getFont().getSize();
         }
       }
    }
    if(set)
    {
      g.drawRect(location.x + bounds.width - 13, center_y-5, 10, 10);
      g.drawLine(location.x + bounds.width - 3, center_y,
                 location.x + bounds.width, center_y);
    }

    // Markierung ausgeben (in hellgrau)
    if(getSelected())
    {
      g.setColor(Color.gray);

      g.fillRect(location.x-4, location.y-4, 4, 4);
      g.fillRect(location.x-4, location.y-4 + size.y+4, 4, 4);
      g.fillRect(location.x-4+bounds.width+4, location.y-4, 4, 4);
      g.fillRect(location.x-4+bounds.width+4, location.y-4+size.y+4, 4, 4);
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
     this.setTextBounds(new Rectangle(maxwidth+4, font.getSize()*vec.size()+4));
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
    if(set)
      return new Point(size.x+15, size.y);
    else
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
      if(this.textbounds.getWidth() >= this.size.x)
      {
        this.size.x = (int)this.textbounds.getWidth()+8;
      }
      if(this.textbounds.getHeight() >= this.size.y)
      {
        this.size.y = (int)this.textbounds.getHeight();
      }
      if(this.textbounds.getWidth() < this.size.x)
      {
        this.size.x = (int)this.textbounds.getWidth()+4;
        if(this.size.x < 50) this.size.x = 50;
      }
      if(this.textbounds.getHeight() < this.size.y)
      {
        this.size.y = (int)this.textbounds.getHeight();
        if(this.size.y < 30) this.size.y = 30;
      }
    }
    else
  {
    this.size.x = 50;
    this.size.y = 30;
    }
  }
}
