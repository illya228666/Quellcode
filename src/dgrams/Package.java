package dgrams;


import java.awt.*;
import java.awt.geom.*;
import java.util.*;
import java.util.logging.*;

/**
 * Die Klasse Package repräsentiert ein Objekt eines Pakete-Diagramms.
 */

public class Package extends Shape

{
  String title;
  Point size;
  Rectangle2D textbounds;
  boolean primary;
  Vector attributes;
  int maxwidth;
  int lines;

  public Package()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(50, 30);
    this.primary = false;
    this.textbounds = null;
    attributes = new Vector();
    logger.log(Level.INFO, "Create new Package");
  }

  public void paint(Graphics g)
  {
    this.lines = 0;
    this.maxwidth = -1;
    Vector titlelist = prepareTitle(g);
    Vector a = prepareAttributes(this.attributes, g);
    if(this.textbounds != null)
      checkSize();
    this.bounds.setSize(size.x, size.y);

    g.setColor(Color.black);
    g.drawRect(location.x, location.y+12, size.x, size.y-12);
    g.drawRect(location.x, location.y, size.x/2, 12);

    int center_x = (location.x + size.x/2);
    int center_y = (location.y + 2*(size.y/3));

    int height = 0;
    if(textbounds != null)
    {
      if(titlelist != null)
      {
        // Zentrierung der Beschriftung
        height = g.getFont().getSize();
        if(size.y <= 30 && a.size() <= 0)
        {
          height = 4;
          g.drawString((String)titlelist.firstElement(),
                       center_x - (g.getFontMetrics().stringWidth(
                       (String)titlelist.firstElement())/2)+2,
                       (center_y) + height);
        }
        else
        {
          g.drawString((String)titlelist.firstElement(),
                       location.x+((size.x/2)/2)-
                       (g.getFontMetrics().stringWidth(
                       (String)titlelist.firstElement())/2)+2,
                       location.y+height);
        }
        if(a.size() > 0)
        {
          height = height + g.getFont().getSize()/3;
          for(int i=0; i < a.size(); i++)
          {
            height = height + g.getFont().getSize();
            g.drawString((String)a.elementAt(i),
                         location.x + 4,
                         location.y+height);
          }
        }
      }
      else if(a.size() > 0)
      {
        height = height + g.getFont().getSize()/3;
        for(int i=0; i < a.size(); i++)
        {
          height = height + g.getFont().getSize();
          g.drawString((String)a.elementAt(i),
                       location.x + 4,
                       location.y+12+height);
        }
      }
    }
    if(getSelected())
    {
      g.setColor(Color.gray);

      g.fillRect(location.x-4, location.y-4, 4, 4);
      g.fillRect(location.x-4, location.y-4 + size.y+4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4+size.y+4, 4, 4);
    }

  }

  public boolean contains(int x, int y)
  {
    Rectangle rec = new Rectangle(bounds.x+15, bounds.y +15,
                                  bounds.width-30, bounds.height-30);
    this.bounds.setBounds(this.bounds.x-4,
                          this.bounds.y-4,
                          this.bounds.width + 8,
                          this.bounds.height + 8);
    boolean temp = bounds.contains(x, y);
    this.bounds.setBounds(this.bounds.x+4,
                      this.bounds.y+4,
                      this.bounds.width - 8,
                      this.bounds.height - 8);
    if(temp && !rec.contains(x, y))
    {
      return true;
    }
    return false;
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
      return null;
    }

  }
  /**
   * Überprüfung der Anzahl der Attribute sowie die maximale Textbreite,
   * um den Rahmen für das umgebende Rechteck festzulegen -> textbounds
   * @param vec alle Einträge für Attribute
   * @param g
   * @return Vektor mit allen Attributen in Form von String-Objekten
   */
  public Vector prepareAttributes(Vector vec, Graphics g)
  {
   Font font = g.getFont();
   FontMetrics fm = g.getFontMetrics(font);
   Vector result = new Vector();
   Vector temp;
   StringBuffer sb;
   for(int i = 0; i < vec.size(); i++)
   {
     sb = new StringBuffer();
     temp = (Vector)vec.elementAt(i);
     sb.append(((String)temp.elementAt(1)).trim());
     sb.append(" ");
     sb.append(((String)temp.elementAt(0)).trim());

     String neu = sb.toString();
     if(fm.stringWidth(neu) > maxwidth)
     {
       maxwidth = fm.stringWidth(neu);
       this.textbounds.getBounds().width = maxwidth;
     }
     result.add(neu);

     sb = null;
   }
   this.lines += vec.size();
   this.setTextBounds(new Rectangle(maxwidth, font.getSize()*this.lines+8));
   return result;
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
      this.size.x = x;
      this.size.y = y;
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
      if(textbounds.getWidth()+4 >= size.x)
      {
        size.x = (int)textbounds.getWidth()+4;
      }
      if(textbounds.getHeight() >= size.y-4)
      {
        size.y = (int)textbounds.getHeight()+8;
      }

  }
}