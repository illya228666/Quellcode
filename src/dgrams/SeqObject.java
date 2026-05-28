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
 * Die Klasse SeqObject repräsentiert ein Objekt des Sequenz-Diagramms
 * ( -> Rechteck )
 */

public class SeqObject extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;
  String features;
  int maxwidth, lines;


  public SeqObject()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(50, 30);
    this.textbounds = null;
    this.primary = false;
    this.features = "";
    this.maxwidth = -1;
    logger.log(Level.INFO, "Create new SeqObject");
  }

  public void paint(Graphics g)
  {
    this.lines = 0;

    Vector titlelist = prepareTitle(g);
    prepareProperties(g);
    checkSize();
    this.bounds.setSize(size.x, size.y);
    g.setColor(Color.black);
    g.drawRect(location.x, location.y, size.x, size.y);
    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;
    int height = g.getFont().getSize();
    if(titlelist != null)
    {
      // Zentrierung der Beschriftung

      if(titlelist.size() == 1)
      {
        height = 4;
        if(!this.features.equals(""))
          height = 1;
        int width = g.getFontMetrics().stringWidth((String)titlelist.firstElement());
        g.drawString((String)titlelist.firstElement(), (int)(center_x - (width/2))+2, (center_y)+height);
        g.drawLine((int)(center_x - (width/2))+2,
                    center_y+height+2 ,
                    (int)(((center_x - (width/2))) + width+1),
                    center_y+height+2);
      }
      else
      {
        height +=1;
        for(int i=0; i<titlelist.size(); i++)
        {
          String s = (String)titlelist.elementAt(i);
          int width = g.getFontMetrics().stringWidth(s);
          g.drawString(s,
                       (int)(center_x - (width/2))+2, location.y + height);
          g.drawLine((int)(center_x - (width/2))+2,
                        location.y + height + 1,
                        (int)(((center_x - (width/2))) + width),
                        location.y + height + 1);
          height += g.getFont().getSize();
        }
      }
    }
    if(features != null && !features.equals(""))
    {
      String f= "{"+features+"}";
      g.drawString(f, location.x + size.x - g.getFontMetrics().stringWidth(f),
                   location.y + size.y-2);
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

  /**
   * wenn Eigenschaften vorhanden, dann Anpassung der textbounds zum Zeichnen
   * des Rechtecks in angemessener Größe
   * @param g
   */
  public void prepareProperties(Graphics g)
  {
     if(!features.equals(""))
     {
       this.lines++;
       if((g.getFontMetrics().stringWidth("{"+features+"}")) > maxwidth)
       {
         maxwidth = g.getFontMetrics().stringWidth("{"+features+"}");
         maxwidth += 4;
       }
       this.setTextBounds(new Rectangle(maxwidth, g.getFont().getSize()*this.lines+4));
     }
   }


  public Vector prepareTitle(Graphics g)
  {
    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    Vector vec = new Vector();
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
      this.lines += vec.size();
      this.setTextBounds(new Rectangle(maxwidth+4, font.getSize()*this.lines+4));
      return vec;
    }
    else
    {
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

  public void setFeatures(String s)
  {
    if(!this.features.equals(s))
    {
      this.features = s;
    }
  }

  public String getFeatures()
  {
    return this.features;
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
        size.x = (int)textbounds.getWidth()+4;
      }
      else if(textbounds.getWidth() < size.x)
      {
        size.x = (int)textbounds.getWidth();
        if(size.x < 50) size.x = 50;
      }

      if(textbounds.getHeight()+4 >= size.y)
      {
        size.y = (int)textbounds.getHeight()+4;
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
