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
 * Die Klasse ControlFocus repräsentiert einen Steuerungsfokus des
 * Sequenz-Diagramms ( -> schmales, langes Rechteck )
 */

public class ControlFocus extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;
  boolean end = false;
  boolean vertical;


  public ControlFocus()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(15, 80);
    this.textbounds = null;
    this.primary = false;
    this.vertical = true;
    //this.end = false;
    logger.log(Level.INFO, "Create new ControlFocus");
  }

  public void paint(Graphics g)
  {
    g.setColor(Color.white);
    g.fillRect(location.x, location.y, size.x, size.y);
    g.setColor(Color.black);
    g.drawRect(location.x, location.y, size.x, size.y);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;
    Graphics2D g2D = (Graphics2D)g;
    if(end)
    {
      Point middle = new Point(location.x + size.x/2, location.y + size.y);
      if(this.vertical)
      {
        g2D.setStroke(new BasicStroke(5));
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                             RenderingHints.VALUE_ANTIALIAS_ON);
        g2D.drawLine(location.x - 5, middle.y - 10, location.x + size.x + 5,
                     middle.y + 5);
        g2D.drawLine(location.x - 5, middle.y + 5, location.x + size.x + 5,
                     middle.y - 10);
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                             RenderingHints.VALUE_ANTIALIAS_OFF);
      }
      else
      {
        g2D.setStroke(new BasicStroke(5));
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                             RenderingHints.VALUE_ANTIALIAS_ON);
        g2D.drawLine(location.x + size.x - 10, location.y + size.y, location.x + size.x,
                     location.y);
        g2D.drawLine(location.x + size.x - 10, location.y, location.x + size.x,
                     location.y + size.y);
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                             RenderingHints.VALUE_ANTIALIAS_OFF);
      }
    }
    g2D.setStroke( new BasicStroke(1));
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

   public void setEnd(boolean end)
   {
     if(end != this.end)
     {
       this.end = end;
     }
   }


   public boolean getEnd()
   {
     return this.end;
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
    size.x = x;
    size.y = y;
    this.bounds.setSize(x, y);
    if(this.vertical == false && size.x == 15)
    {
      size.x = y;
      size.y = x;
      this.bounds.setSize(y, x);
    }
    repaint(bounds);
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


  public void setVertical(boolean b)
  {
    if(this.vertical != b)
    {
      this.vertical = b;
      setSize(size.y, size.x);
    }
  }

  public boolean getVertical()
  {
    return this.vertical;
  }

}
