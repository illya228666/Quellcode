package dgrams;

import java.awt.*;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.geom.Rectangle2D;
import java.util.logging.*;

/**
 * Simulationsklasse für das Verschieben von Diagrammelementen. Diese Klasse
 * stellt die Bounding Box des Elementes als ausgefülltes, schwarzes Rechteck
 * dar.
 */
public class DragSimulation extends Shape
{
  String title;
  Image dragImage;
  Point size;
  Rectangle2D textbounds;
  boolean primary;

  public DragSimulation(Shape s)
  {
    this.bounds = new Rectangle();
    this.size = new Point(50, 30);
    setBounds(s.bounds);
    setLocation(new Point(this.bounds.x, this.bounds.y));
    logger.log(Level.INFO, "Create new DragSimulation");
    dragging(s);
  }

  boolean contains(int x, int y)
  {
    return bounds.contains(x, y);
  }

  void paint(Graphics g)
  {
    g.drawImage(dragImage, location.x, location.y, null);
  }

  public void dragging(Shape s)
  {
    Rectangle dbounds = s.bounds;
    dragImage = new BufferedImage(dbounds.width, dbounds.height, BufferedImage.TYPE_INT_RGB);
    Graphics2D g = (Graphics2D) dragImage.getGraphics();
    g.translate(-dbounds.x, -dbounds.y);
    g.setComposite(AlphaComposite.Clear);
    s.paint(g);
  }


  public void setTitle(String s)
  {
    this.title = s;
  }

  public String getTitle()
  {
    return this.title;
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
    this.bounds.setSize(x, y);
    repaint();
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

}