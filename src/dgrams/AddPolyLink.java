package dgrams;


import java.awt.Point;
import java.util.*;


/**
 * Klasse zum Hinzufügen einer verzweigten Verbindungslinie
 * in das aktuelle Diagramm
 */

public class AddPolyLink extends Command

{
  PolyLink link;
  PolyLink oldLink;
  String title;
  Diagram diagram;
  Point begin, end;
  Vector points;
  boolean dashed;
  int arrow;

  public AddPolyLink(Diagram diagram, Vector points,
                       boolean dashed, int arrow)
  {
    this.points = (Vector)points.clone();
    this.diagram = diagram;
    this.dashed = dashed;
    this.arrow = arrow;
  }

  void undo()
  {
    diagram.links.removeElementAt(diagram.links.size()-1);
  }

  void run()
  {
   link = new PolyLink(diagram, points);
   link.dashed = dashed;
   link.arrow = arrow;
   diagram.addLink((PolyLink)link);
  }
}