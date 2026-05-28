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
  * OCL-Kommentar
  */
public class OCLComment extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;


  public OCLComment()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(50, 30);
    this.textbounds = null;
    this.primary = false;
    logger.log(Level.INFO, "Create new OCLComment");
  }

  public void paint(Graphics g)
  {
    Vector titlelist = prepareTitle(g);
    checkSize();
    this.bounds.setSize(size.x, size.y);
    g.setColor(Color.black);
    int [] x = new int[8];
    int [] y = new int[8];
    x[0] = location.x + size.x-6;
    x[1] = location.x + size.x-6;
    x[2] = location.x + size.x;
    x[3] = location.x + size.x;
    x[4] = location.x;
    x[5] = location.x;
    x[6] = location.x + size.x-6;
    x[7] = location.x + size.x;
    y[0] = location.y;
    y[1] = location.y+6;
    y[2] = location.y+6;
    y[3] = location.y + size.y;
    y[4] = location.y + size.y;
    y[5] = location.y;
    y[6] = location.y;
    y[7] = location.y+6;
    g.drawPolyline(x, y, 8);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;
    Font old = g.getFont();
    if(titlelist != null)
    {
      // Zentrierung der Beschriftung
      g.setFont(new Font("Courier", Font.TRUETYPE_FONT, 12));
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
        for(int i=0; i<titlelist.size(); i++)
        {
          String s = (String)titlelist.elementAt(i);
          g.drawString(s,
                       (int)(center_x - (g.getFontMetrics().stringWidth(s)/2))+2,
                       location.y + height+2);
          height += g.getFont().getSize();
        }
      }
    }
    g.setFont(old);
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
    Font old = g.getFont();
    g.setFont(new Font("Courier", Font.TRUETYPE_FONT, 12));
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
      g.setFont(old);
      this.setTextBounds(new Rectangle(maxwidth+4, font.getSize()*vec.size()+4));
      return vec;
    }
    else
    {
      this.setTextBounds(null);
      g.setFont(old);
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
      if(textbounds.getWidth() >= size.x+4)
      {
        size.x = (int)textbounds.getWidth()+4;
      }
      if(textbounds.getHeight() >= size.y)
      {
        size.y = (int)textbounds.getHeight();
      }
      if(textbounds.getWidth() < size.x)
      {
        size.x = (int)textbounds.getWidth()+4;
        if(size.x < 50) size.x = 50;
      }
      if(textbounds.getHeight() < size.y)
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
