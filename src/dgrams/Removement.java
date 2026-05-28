package dgrams;


import java.util.logging.*;
import java.util.*;

/**
 * Command-Klassen zum Entfernen eines Elementes aus dem Diagramm
 */
public class Removement extends Command
{
  Link link;
  Shape shape;
  Diagram diagram;
  Logger logger = Logger.getLogger("dgrams");

  public Removement(Shape shape, Diagram diagram)
  {
    this.shape = shape;
    this.link = null;
    this.diagram = diagram;
    logger.log(Level.INFO, "Create new Removement");
  }


  public Removement(Link link, Diagram diagram)
  {
    this.link = link;
    this.shape = null;
    this.diagram = diagram;
    logger.log(Level.INFO, "Create new Removement");
  }

  /**
   * Hinzufügen des zuvor Entfernten Elementes
   */
  void undo()
  {
    if(shape != null)
    {
      this.diagram.addShape(shape);
    }
    else if(link != null)
    {
      this.diagram.addLink(link);
    }
  }


  /**
   * Entfernen des Elementes
   */
  void run()
  {
    if(shape != null)
    {
      shape.removeListener();
      this.diagram.removeShape(shape);
    }
    else if(link != null)
    {
      this.diagram.removeLink(link);
    }
    diagram.repaint();
  }


}