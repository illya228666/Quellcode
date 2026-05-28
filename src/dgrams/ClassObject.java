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
 * Die Klasse ClassObject repräsentiert eine Klasse des Klassen-Diagramms
 * ( -> Rechteck )
 */

public class ClassObject extends Shape

{
  String title;
  Point size;
  int center_x, center_y;
  Rectangle2D textbounds;
  boolean primary, object, multi;
  String quali;
  Vector methods, attributes;
  int maxwidth;
  int lines;
  String stereotype, feature;
  int width = -1;


  public ClassObject()
  {
    this.title = "";
    this.bounds = new Rectangle();
    this.size = new Point(60, 30);
    this.textbounds = null;
    this.primary = false;
    this.object = false;
    this.multi = false;
    this.quali = "";
    this.methods = new Vector();
    this.attributes = new Vector();
    this.maxwidth = -1;
    this.stereotype = "";
    this.feature = "";
    logger.log(Level.INFO, "Create new ClassObject");
  }

  public void paint(Graphics g)
  {
    this.width = g.getFontMetrics().stringWidth(quali);
    this.lines = 0;
    this.maxwidth = -1;
    prepareProperties(g);
    Vector titlelist = prepareTitle(g);
    Vector a = prepareAttributes(attributes, g);
    Vector m = prepareMethods(methods, g);
    checkSize();
    g.setColor(Color.black);
    this.bounds.setBounds(location.x, location.y, getSize().x, getSize().y);
    g.drawRect(location.x, location.y, this.bounds.getSize().width, this.bounds.getSize().height);
    if(multi)
    {
      int [] xline = new int[5];
      xline[0] = location.x + 5;
      xline[1] = location.x + 5;
      xline[2] = location.x + size.x + 5;
      xline[3] = location.x + size.x +5;
      xline[4] = location.x + size.x;
      int [] yline = new int[5];
      yline[0] = location.y;
      yline[1] = location.y - 5;
      yline[2] = location.y - 5;
      yline[3] = location.y + size.y - 5;
      yline[4] = location.y + size.y - 5;
      g.drawPolyline(xline, yline, 5);
    }
    center_x = location.x + getSize().x/2;
    center_y = location.y + getSize().y/2;

    int height = 0;
    if(textbounds != null)
    {
      FontMetrics fm = g.getFontMetrics(g.getFont());
      if(!stereotype.equals(""))
      {
        height += g.getFont().getSize();
        g.drawString("<<"+stereotype+">>",
                     (int)(center_x - fm.stringWidth(new String("<<"+stereotype+">>"))/2)+2,
                     location.y + height);
      }
      if(titlelist != null)
      {
        // Zentrierung der Beschriftung
        height += g.getFont().getSize();
        Font f = new Font(g.getFont().getName(), Font.BOLD, g.getFont().getSize());
        g.setFont(f);
        fm =  g.getFontMetrics(f);
        if(stereotype.equals("") && feature.equals("") && m.size() == 0
           && a.size() == 0)
        {
          height = size.y/2 + 4;
        }
        g.drawString((String)titlelist.firstElement(),
                     (int)(center_x - fm.stringWidth((String)titlelist.firstElement())/2)+2,
                     location.y + height);
        if(object || multi)
        {
          g.drawLine((int)(center_x - fm.stringWidth((String)titlelist.firstElement())/2)+2,
                     location.y + height +2,
                     (int)(center_x + fm.stringWidth((String)titlelist.firstElement())/2),
                     location.y + height +2);

        }
        f = new Font(g.getFont().getName(), Font.PLAIN, g.getFont().getSize());
        g.setFont(f);
        fm =  g.getFontMetrics(f);
      }
      if(!feature.equals(""))
      {
        height = height + g.getFont().getSize();
        g.drawString("{"+feature+"}", location.x + size.x - fm.stringWidth(feature)-8,
                     location.y +height);
      }
      if(a.size() > 0)
      {
        height = height + g.getFont().getSize()/3;
        g.drawLine(location.x, location.y+height,
                   location.x + this.bounds.width, location.y+height);
        for(int i=0; i < a.size(); i++)
        {
          String next = (String)a.elementAt(i);
          String end = next.substring(next.length()-4);
          next = next.substring(0, next.length()-4);
          height = height + g.getFont().getSize();
          g.drawString(next ,
                       location.x + 2,
                       location.y+height);
          if(end.equals("true"))
          {
            height += 2;
            g.drawLine(location.x +2, location.y + height,
                       location.x + g.getFontMetrics().stringWidth(next), location.y + height);
          }

        }
      }
      if(m.size() > 0)
      {
        height = height + g.getFont().getSize()/3;
        g.drawLine(location.x, location.y+height,
                   location.x + bounds.width, location.y+height);
        for(int i=0; i < m.size(); i++)
        {
          String next = ((String)m.elementAt(i)).trim();
          String end = next.substring(next.length()-4);
          next = next.substring(0, next.length()-4);
          height = height + g.getFont().getSize();
          g.drawString(next,
                       location.x + 2,
                       location.y+height);
          if(end.equals("true"))
          {
            height += 2;
            g.drawLine(location.x +2, location.y + height,
                       location.x + g.getFontMetrics().stringWidth(next), location.y + height);
            //height += 2;
          }
        }
      }
    }

    if(!quali.equals(""))
    {
      g.drawRect(location.x + size.x, location.y + size.y/2 - 6,
                 g.getFontMetrics().stringWidth(quali)+4, 12);
      g.drawString(quali, location.x + size.x + 2,
                   location.y + size.y/2 + g.getFont().getSize()/2);
      setSize(size.x + g.getFontMetrics().stringWidth(quali)+4,
              size.y);
    }

    // Markierung ausgeben (in hellgrau)
    if(getSelected())
    {
      g.setColor(Color.gray);

      g.fillRect(location.x-4, location.y-4, 4, 4);
      g.fillRect(location.x-4, location.y-4 + size.y+4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4, 4, 4);
      g.fillRect(location.x-4+size.x+4, location.y-4+size.y+4, 4, 4);
      g.setColor(Color.black);
    }
  }

  /**
   * wenn Eigenschaften vorhanden, dann Anpassung der textbounds zum
   * Zeichnendes Rechtecks in angemessener Größe
   * @param g
   */

  public void prepareProperties(Graphics g)
  {
    if(!stereotype.equals(""))
    {
      this.lines++;
      if((g.getFontMetrics().stringWidth("<<"+stereotype+">>")) > maxwidth)
      {
        maxwidth = g.getFontMetrics().stringWidth("<<"+stereotype+">>");
      }
    }
    if(!feature.equals(""))
    {
      this.lines++;
      if((g.getFontMetrics().stringWidth("{"+feature+"}")) > maxwidth)
      {
        maxwidth = g.getFontMetrics().stringWidth("{"+feature+"}");
      }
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


  /**
   * Die Methoden-Angaben aus der Tabelle im Eingabefenster werden
   * zu einem String zusammengefaßt
   * Überprüfung der Anzahl der Methoden sowie die maximale Textbreite,
   * um den Rahmen für das umgebende Rechteck festzulegen -> textbounds
   */
   public Vector prepareMethods(Vector vec, Graphics g)
  {
    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    Vector result = new Vector();
    Vector temp;
    boolean bool = false;
    StringBuffer sb;
    for(int i = 0; i < vec.size(); i++)
    {
      sb = new StringBuffer();
      temp = (Vector)vec.elementAt(i);
      if(temp.size() > 0)
      {
        sb.append(((String)temp.elementAt(0)).trim());
        sb.append(" ");
        sb.append(((String)temp.elementAt(1)).trim());
        if(!sb.toString().trim().equals(""))
          sb.append("(");
        if(!((String)temp.elementAt(2)).trim().equals(""))
        {
          sb.append(((String)temp.elementAt(2)).trim());
        }
        if(!sb.toString().trim().equals(""))
          sb.append(")");
        if(!((String)temp.elementAt(3)).trim().equals(""))
        {
          sb.append(":");
          sb.append(((String)temp.elementAt(3)).trim());
        }
        bool = ((Boolean)temp.elementAt(4)).booleanValue();
        if(bool)
        {
          sb.append("true");
        }
        else
        {
          sb.append("fals");
        }
      }
      else{
        sb.append("");
        sb.append("fals");
      }
      String neu = sb.toString();
      if(fm.stringWidth(neu) > maxwidth)
      {
        maxwidth = fm.stringWidth(neu);
      }
      result.add(neu);
      sb = null;
    }

    this.lines += vec.size();
    this.setTextBounds(new Rectangle(maxwidth,  font.getSize()*this.lines+12));
    if(bool)
      this.setTextBounds(new Rectangle(maxwidth,  font.getSize()*this.lines+14));
    return result;
  }

  /**
   * Überprüfung der Anzahl der Attribute sowie die maximale Textbreite,
   * um den Rahmen für das umgebende Rechteck festzulegen -> textbounds
   * @param vec Vektor mit Attributen in Vektor-Format
   * @param g
   * @return Vektor mit Attributen in String-Format
   */
  public Vector prepareAttributes(Vector vec, Graphics g)
  {
    Font font = g.getFont();
    FontMetrics fm = g.getFontMetrics(font);
    Vector result = new Vector();
    Vector temp;
    boolean bool = false;
    StringBuffer sb;
    for(int i = 0; i < vec.size(); i++)
    {
      sb = new StringBuffer();
      temp = (Vector)vec.elementAt(i);
      sb.append(((String)temp.elementAt(0)).trim());
      sb.append(" ");
      sb.append(((String)temp.elementAt(1)).trim());
      if(!((String)temp.elementAt(2)).trim().equals(""))
      {
        sb.append(":");
        sb.append(((String) temp.elementAt(2)).trim());
      }
      if(!((String)temp.elementAt(3)).trim().equals(""))
      {
        sb.append("=");
        sb.append(((String)temp.elementAt(3)).trim());
      }
      bool = ((Boolean)temp.elementAt(4)).booleanValue();
      if(bool)
      {
        sb.append("true");
      }
      else
      {
        sb.append("fals");
      }

      String neu = sb.toString();
      if(fm.stringWidth(neu) > maxwidth)
      {
        maxwidth = fm.stringWidth(neu);
      }
      result.add(neu);

      sb = null;
    }
    this.lines += vec.size();
    this.setTextBounds(new Rectangle(maxwidth, font.getSize()*this.lines+10));
    if(bool)
      this.setTextBounds(new Rectangle(maxwidth,  font.getSize()*this.lines+14));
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

   public boolean getObject()
    {
      return object;
    }

    public void setObject(boolean b)
    {
      if(b != this.object)
      {
        this.object = b;
      }
    }

    public boolean getMulti()
    {
      return multi;
    }

    public void setMulti(boolean b)
    {
      if(b != this.multi)
      {
        this.multi = b;
      }
    }


    public String getQuali()
    {
      return quali;
    }

    public void setQuali(String s)
    {
      if(!s.equals(this.quali))
      {
        this.quali = s;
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
      if(textbounds.getWidth()+8 >= this.getSize().x)
      {
        this.setSize((int)textbounds.getWidth()+9, this.getSize().y);
      }
      if(textbounds.getHeight()+8 >= this.getSize().y)
      {
        this.setSize(this.getSize().x, (int)textbounds.getHeight()+4);
      }
      else if(textbounds.getHeight() < this.getSize().y)
      {
        this.size.y = (int)textbounds.getHeight();
        if(this.getSize().y < 30) this.size.y = 30;
      }

      if(textbounds.getWidth() < this.getSize().x)
      {
        this.size.x = (int)textbounds.getWidth()+4;
        if(this.getSize().x < 60) this.size.x = 60;
      }
      if(textbounds.getHeight() < this.getSize().y)
      {
        this.size.y = (int)textbounds.getHeight();
        if(this.getSize().y < 30) this.size.y = 30;
      }
    }
    else
    {
     this.setSize(60, 30);
    }
  }
}
