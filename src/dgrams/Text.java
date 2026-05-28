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
 * Die Klasse Text repräsentiert ein Textfeld ohne Rahmen ( -> Rechteck )
 * Solange kein Text eingetragen ist, wird ein Rahmen angezeigt.
 */

public class Text extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;


  public Text()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(50, 30);
    this.textbounds = null;
    this.primary = false;
    logger.log(Level.INFO, "Create new Text");
  }

  public void paint(Graphics g)
  {
    Vector titlelist = prepareTitle(g);
    checkSize();
    this.bounds.setSize(size.x, size.y);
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
        height += 2;
        for(int i=0; i<titlelist.size(); i++)
        {
          String s = (String)titlelist.elementAt(i);
          g.drawString(s,
                       (int)(center_x - (g.getFontMetrics().stringWidth(s)/2))+2,
                       location.y + height);
          height += g.getFont().getSize();
        }
      }
    }
    else
    {
      g.setColor(Color.gray);
      g.drawRect(location.x, location.y, size.x, size.y);
      g.setColor(Color.black);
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

      this.setTextBounds(new Rectangle(maxwidth+4, font.getSize()*vec.size()+2));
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
      if(textbounds.getWidth()+4 >= size.x)
      {
        size.x = (int)textbounds.getWidth()+6;
      }
      if(textbounds.getHeight() >= size.y)
      {
        size.y = (int)textbounds.getHeight()+2;
      }
      if(textbounds.getWidth() < size.x/2)
      {
        size.x = (int)textbounds.getWidth()+4;
        if(size.x < 50) size.x = 50;
      }
      if(textbounds.getHeight() < size.y/2)
      {
        size.y = (int)textbounds.getHeight();
        if(size.y < 30) size.y = 30;
      }
    }
    else
    {
      size.x = 50;
      size.y = 30;
    }
  }
}
