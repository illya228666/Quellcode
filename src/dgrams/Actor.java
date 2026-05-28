package dgrams;


import java.awt.*;
import java.awt.geom.*;
import java.util.logging.*;
import java.util.*;

/**
 *  Die Klasse Actor repräsentiert einen Akteur in einem
 *  Anwendungsfall-Diagramm ( -> Strichmännchen )
 */

public class Actor extends Shape
{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary = false;
  Ellipse2D ellipse;
  int maxwidth, lines, fontsize;
  Vector titlelist = null;

  public Actor()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(30, 60);
    logger.log(Level.INFO, "Create new Actor");
  }

  public void paint(Graphics g)
  {
    maxwidth = -1;
    fontsize = g.getFont().getSize();
    lines = 0;
    titlelist = prepareTitle(g);
    ellipse = new Ellipse2D.Double(location.x+size.x/4, location.y, size.x/2, size.y/4);
    g.setColor(Color.black);
    Graphics2D gr = (Graphics2D)g;
    gr.draw(ellipse);
    g.drawLine((int)ellipse.getCenterX(),
               (int)(ellipse.getCenterY()+ellipse.getBounds().getHeight()/2),
               (int)ellipse.getCenterX(),
               (int)ellipse.getCenterY() + size.y/2);
    g.drawLine(location.x + size.x/4, location.y + size.y/3,
               location.x + 3*(size.x/4), location.y + size.y/3);
    g.drawLine((int)ellipse.getCenterX(), (int)ellipse.getCenterY() + size.y/2,
               (int)ellipse.getCenterX()- size.x/3,
               location.y + 8*(size.y/10));
    g.drawLine((int)ellipse.getCenterX(), (int)ellipse.getCenterY() + size.y/2,
               (int)ellipse.getCenterX()+size.x/3,
               location.y + 8*(size.y/10));

    center_x = location.x + size.x/2;
    center_y = location.y + size.y/2;
    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    if(titlelist != null)
    {
      if (titlelist.size() == 1)
      {
        g.drawString((String)titlelist.firstElement(),
                     center_x - fm.stringWidth((String)titlelist.firstElement()) / 2,
                     location.y + size.y);
      }
      else
      {
        int height = 0;
        for(int i=0; i < titlelist.size(); i++)
        {

          g.drawString((String)titlelist.elementAt(i),
                       center_x - fm.stringWidth((String)titlelist.elementAt(i)) / 2,
                       location.y + size.y + height);
          height += g.getFont().getSize();
        }
      }
    }

    if(getSelected())
    {
      g.setColor(Color.gray);
      int tempy = size.y;
      if(titlelist != null && titlelist.size()>1)
      {
        tempy += (titlelist.size()-1)*fontsize+2;
      }
      g.fillRect(location.x-4, location.y-4, 4, 4);
      g.fillRect(location.x-4, location.y-4 + tempy+4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4+tempy+4, 4, 4);
    }
  }

  public Vector prepareTitle(Graphics g)
  {
    Font f = new Font(g.getFont().getName(), Font.BOLD, g.getFont().getSize());
    g.setFont(f);
    FontMetrics fm =  g.getFontMetrics(f);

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
      this.setTextBounds(new Rectangle(maxwidth, f.getSize()*this.lines+4));
      f = new Font(g.getFont().getName(), Font.PLAIN, g.getFont().getSize());
      g.setFont(f);
      fm =  g.getFontMetrics(f);

      return vec;
    }
    else
    {
      f = new Font(g.getFont().getName(), Font.PLAIN, g.getFont().getSize());
      g.setFont(f);
      fm =  g.getFontMetrics(f);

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
   return new Point(30, 60);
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