package dgrams;


import java.util.logging.*;
import java.util.*;

/**
 * Command-Klassen zum Entfernen aller Elementes aus dem Diagramm
 */
public class RemoveAll extends Command
{
  Link link;
  Shape shape;
  Vector shapes, shapes_old;
  Vector links, links_old;
  Diagram diagram;
  Logger logger = Logger.getLogger("dgrams");

  public RemoveAll(Vector shapes, Vector links, Diagram diagram)
  {
    this.shapes = shapes;
    this.links = links;
    this.shapes_old = (Vector)shapes.clone();
    this.links_old = (Vector)links.clone();
    this.diagram = diagram;
    logger.log(Level.INFO, "Create new RemoveAll");
  }

  void undo()
  {
    if(shapes_old.size() > 0)
    {
      for(int i=0; i < shapes_old.size(); i++)
      {
        Shape temp = (Shape)shapes_old.elementAt(i);
        this.diagram.addShape(temp);
      }
    }
    if(links_old.size() > 0)
    {
      for(int i=0; i < links_old.size(); i++)
      {
        Link temp = (Link)links_old.elementAt(i);
        this.diagram.addLink(temp);
      }
    }
  }



  void run()
  {
    if(shapes.size() > 0)
    {
      int size = shapes.size();
      for(int i=0; i < size; i++)
      {
        Shape temp = (Shape)shapes.elementAt(i);
        temp.removeListener();
      }
        this.diagram.shapes.removeAllElements();
    }
    if(links.size() > 0)
    {
        this.diagram.links.removeAllElements();
    }
    diagram.repaint();
  }


}