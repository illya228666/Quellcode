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
 * Die Klasse SystemBorder repräsentiert eine Systemgrenze im Anwendungs-
 * fall-Diagramm ( -> Rechteck )
 */

public class SystemBorder extends Shape
{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;


  public SystemBorder()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(200, 350);
    this.textbounds = null;
    this.primary = false;
    logger.log(Level.INFO, "Create new SystemBorder");
  }

  public void paint(Graphics g)
  {
    //Vector titlelist = prepareTitle(g);
    //checkSize();
    //this.bounds.setSize(size.x, size.y);
    g.setColor(Color.black);
    g.drawRect(location.x, location.y, size.x, size.y);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;
    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    if(!title.equals(""))
      g.drawString(title, center_x - fm.stringWidth(title)/2, location.y + 15);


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

      this.setTextBounds(new Rectangle(maxwidth, font.getSize()*vec.size()));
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
    Rectangle rec = new Rectangle(bounds.x+15, bounds.y +15,
                                  bounds.width-30, bounds.height-30);
    this.bounds.setBounds(this.bounds.x - 4,
                          this.bounds.y -4,
                          this.bounds.width + 8,
                          this.bounds.height + 8);
    boolean temp = bounds.contains(x, y);
    this.bounds.setBounds(this.bounds.x + 4,
                          this.bounds.y +4,
                          this.bounds.width - 8,
                          this.bounds.height - 8);
    if(temp && !rec.contains(x, y))
    {
      return true;
    }
    return false;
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
      repaint(this.bounds);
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
      if(textbounds.getWidth() >= size.x+4)
      {
        size.x = (int)textbounds.getWidth()+4;
      }
      if(textbounds.getHeight() >= size.y)
      {
        size.y = (int)textbounds.getHeight();
      }
      if(textbounds.getWidth() < size.x/2)
      {
        size.x = (int)textbounds.getWidth()+4;
        if(size.x < 200) size.x = 200;
      }
      if(textbounds.getHeight() < size.y/2)
      {
        size.y = (int)textbounds.getHeight();
        if(size.y < 350) size.y = 350;
      }
    }
    else
    {
      size.x = 200;
      size.y = 350;
    }
  }
}
