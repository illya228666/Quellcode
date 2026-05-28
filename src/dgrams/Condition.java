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
 * Die Klasse Condition repr‰sentiert einen Zustand des Zustands-Diagramms
 * ( -> Rechteck mit abegrundeten Ecken )
 */
public class Condition extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary;
  Vector methods, attributes;
  int maxwidth;
  int lines;


  public Condition()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(50, 30);
    this.textbounds = null;
    this.primary = false;
    this.methods = new Vector();
    this.attributes = new Vector();
    this.maxwidth = -1;
    logger.log(Level.INFO, "Create new Condition");
  }

  public void paint(Graphics g)
  {
    this.lines = 0;
    this.maxwidth = -1;
    Vector titlelist = prepareTitle(g);
    Vector a = prepareAttributes(attributes, g);
    Vector m = prepareMethods(methods, g);
    checkSize();
    this.bounds.setBounds(location.x, location.y, getSize().x, getSize().y);
    this.setSize(size.x, size.y);
    g.setColor(Color.black);
    g.drawRoundRect(location.x, location.y, this.bounds.getSize().width, this.bounds.getSize().height, 10, 10);
    center_x = location.x + getSize().x/2;
    center_y = location.y + getSize().y/2;

    int height = 0;
    if(textbounds != null)
    {
      FontMetrics fm = g.getFontMetrics(g.getFont());
      if(titlelist != null)
      {
        // Zentrierung der Beschriftung
        height += g.getFont().getSize();

        if(titlelist.size() == 1)
        {
          if(m.size() == 0 && a.size() == 0)
          {
            height = size.y/2 + 4;
          }
          else
            height = 12;
          g.drawString((String)titlelist.firstElement(),
                       (int)(center_x - fm.stringWidth((String)titlelist.firstElement())/2)+2,
                       location.y + height);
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
          height -= g.getFont().getSize();
        }
      }
      if(a.size() > 0)
      {
        height = height + g.getFont().getSize()/3;
        g.drawLine(location.x, location.y+height,
                   location.x + this.bounds.width, location.y+height);
        for(int i=0; i < a.size(); i++)
        {
          height = height + g.getFont().getSize();
          g.drawString((String)a.elementAt(i),
                       location.x + 2,
                       location.y+height);
        }
      }
      if(m.size() > 0)
      {
        height = height + g.getFont().getSize()/3;
        g.drawLine(location.x, location.y+height,
                   location.x + bounds.width, location.y+height);
        for(int i=0; i < m.size(); i++)
        {
          height = height + g.getFont().getSize();
          g.drawString((String)m.elementAt(i),
                       location.x + 2,
                       location.y+height);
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



  /**
   * Die Methoden-Angaben aus der Tabelle im Eingabefenster werden zu
   * einem String zusammengefaﬂt
   * @param vec Vektor mit Methoden-Eintraegen in Vektor-Format
   * @param g
   * @return Vektor mit Methoden-Eintraegen in String-Format
   */
  public Vector prepareMethods(Vector vec, Graphics g)
  {
    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    Vector result = new Vector();
    Vector temp;
    for(int i = 0; i < vec.size(); i++)
    {
      temp = (Vector)vec.elementAt(i);
      String entry = (String)temp.firstElement();
      if(fm.stringWidth(entry) > maxwidth)
      {
        maxwidth = fm.stringWidth(entry);
      }
      result.add(entry);
    }
    this.lines += vec.size();
    this.setTextBounds(new Rectangle(maxwidth,  font.getSize()*this.lines+8));
    return result;
   }

  public Vector prepareAttributes(Vector vec, Graphics g)
  {
    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    Vector result = new Vector();
    Vector temp;
    for(int i = 0; i < vec.size(); i++)
    {
      temp = (Vector)vec.elementAt(i);
      String entry = (String)temp.firstElement();
      if(fm.stringWidth(entry) > maxwidth)
      {
        maxwidth = fm.stringWidth(entry);
      }
      result.add(entry);
    }
    this.lines += vec.size();
    this.setTextBounds(new Rectangle(maxwidth, font.getSize()*this.lines+8));
    return result;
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
      repaint();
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
    repaint();
  }

  public Rectangle2D getTextBounds()
  {
    return this.textbounds;
  }


  public void checkSize()
  {
    if(this.textbounds != null)
    {
      if(textbounds.getWidth()+4 >= this.getSize().x)
      {
        this.setSize((int)textbounds.getWidth()+6, this.getSize().y);
      }
      if(textbounds.getHeight() >= this.getSize().y)
      {
        this.setSize(this.getSize().x, (int)textbounds.getHeight());
      }
      if(textbounds.getWidth() < this.getSize().x)
      {
        this.size.x = (int)textbounds.getWidth()+4;
        if(this.getSize().x < 50) this.size.x = 50;
      }
      if(textbounds.getHeight() < this.getSize().y)
      {
        this.size.y = (int)textbounds.getHeight();
        if(this.getSize().y < 30) this.size.y = 30;
      }
    }
    else
    {
     this.setSize(50, 30);
    }
  }
}
