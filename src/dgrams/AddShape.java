package dgrams;


import java.awt.Point;

/**
 * Command-Klasse zum Hinzufügen eines neuen Shape-Objektes in das Diagramm
 */
public class AddShape extends Command
{
  Diagram diagram;
  Point location;
  String type;
  Shape shape;

  public AddShape(Diagram diagram, String type)
  {
    this.diagram = diagram;
    this.type = type;
  }

  /**
   * Entfernen des Shape-Objektes aus dem Diagramm
   */
  void undo()
  {
    diagram.shapes.removeElementAt(diagram.shapes.size()-1);
  }

  /**
   * Hinzufügen des Shape-Objektes in das Diagramm
   */
  void run()
  {
    try{
      shape = (Shape)Class.forName("dgrams."+type).newInstance();
      shape.setLocation(new Point(4, 4));
      diagram.addShape(shape);
    }catch(Exception ex)
    {
      ex.printStackTrace();
    }
  }
}