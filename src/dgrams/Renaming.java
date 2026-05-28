package dgrams;


import java.awt.geom.Rectangle2D;
import java.util.*;
import java.util.logging.*;

/**
 * Klasse zum Beschriften eines Shape- oder Link-Objektes
 */

public class Renaming extends Command
{
  Shape shape;
  Link link;
  String oldTitle;
  String newTitle;
  Rectangle2D newBounds, oldBounds;
  Diagram diagram;
  Logger logger = Logger.getLogger("dgrams");


  public Renaming(Diagram diagram, String newTitle)
  {
    this.diagram = diagram;
    if(diagram.selection != null)
    {
      shape = diagram.selection;
      oldTitle = shape.getTitle();
    }
    else if(diagram.selectedLink != null)
    {
      link = diagram.selectedLink;
      oldTitle = link.getTitle();
    }
    this.newTitle = newTitle;
    logger.log(Level.INFO, "Create new Renaming");
  }

  void undo()
  {
    if(shape != null)
    {
      shape.setTitle(oldTitle);
    }
    else if(link != null)
    {
      link.setTitle(oldTitle);
    }
  }

  void run()
  {
    if(shape != null)
    {
      shape.setTitle(newTitle);
    }
    else if(link != null)
    {
      link.setTitle(newTitle);
    }
  }

}