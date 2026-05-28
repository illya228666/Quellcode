package dgrams;

import java.awt.Point;
import java.util.*;

/**
 * Command-Klassen zum Verschieben aller Objekte eines Diagramms.
 * Änderung der Position aller Objekte nachdem
 * eine mouseDragged-Aktion durchgeführt wurde.
 */

public class MoveAll extends Command

{
  Shape shape;
  Vector shapes, shapes_old;
  Vector links, links_old;
  int x, y = -1;

  public MoveAll(Vector shapes, Vector links, Diagram diagram, int x, int y)
  {
    this.shapes = shapes;
    this.links = links;
    this.shapes_old = (Vector)shapes.clone();
    this.links_old = (Vector)links.clone();
    this.x = x;
    this.y = y;
  }

  void undo()
  {
    if(shapes.size() > 0)
    {
      for(int i=0; i < shapes.size(); i++)
      {
        Shape temp = (Shape)shapes.elementAt(i);
        temp.setLocation(new Point(temp.getLocation().x - this.x, temp.getLocation().y - this.y));
      }
    }
    if(links.size() > 0)
    {
      for(int i=0; i < links.size(); i++)
      {
        Link temp = (Link)links.elementAt(i);
        if(temp.getClass().getName().equals("dgrams.Link"))
        {
          temp.setBegin(new Point(temp.getBegin().x - this.x,
                                  temp.getBegin().y - this.y));
          temp.setEnd(new Point(temp.getEnd().x - this.x,
                                temp.getEnd().y - this.y));
        }
        else
        {
          Vector points = ((PolyLink)temp).getPoints();
          for(int j=0; j < points.size(); j++)
          {
            Point p = (Point)points.elementAt(j);
            p.x = p.x - this.x;
            p.y = p.y - this.y;
          }
        }
      }
    }
  }

  void run()
  {
    if(shapes.size() > 0)
    {
      for(int i=0; i < shapes.size(); i++)
      {
        Shape temp = (Shape)shapes.elementAt(i);
        temp.setLocation(new Point(temp.getLocation().x + this.x, temp.getLocation().y + this.y));
      }
    }
    if(links.size() > 0)
    {
      for(int i=0; i < links.size(); i++)
      {
        Link temp = (Link)links.elementAt(i);
        if(temp.getClass().getName().equals("dgrams.Link"))
        {
          temp.setBegin(new Point(temp.getBegin().x + this.x,
                                  temp.getBegin().y + this.y));
          temp.setEnd(new Point(temp.getEnd().x + this.x,
                                temp.getEnd().y + this.y));
        }
        else
        {
          Vector points = ((PolyLink)temp).getPoints();
          for(int j=0; j < points.size(); j++)
          {
            Point p = (Point)points.elementAt(j);
            p.x = p.x + this.x;
            p.y = p.y + this.y;
          }
        }
      }
    }

  }
}