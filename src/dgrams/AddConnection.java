package dgrams;



import java.awt.Point;

/**
 * Klasse zum Hinzufügen einer Verbindungslinie in das aktuelle Diagramm
 */

public class AddConnection extends Command
{
  Link link;
  Link oldLink;
  String title;
  Diagram diagram;
  Point begin, end;
  boolean dashed;
  int arrow;

  public AddConnection(Diagram diagram, Point begin, Point end,
                       boolean dashed, int arrow)
  {
    this.diagram = diagram;
    this.begin = (Point)begin.clone();
    this.oldLink = diagram.selectedLink;
    this.end = (Point)end.clone();
    this.dashed = dashed;
    this.arrow = arrow;
  }

  void undo()
  {
    diagram.links.removeElementAt(diagram.links.size()-1);
  }

  void run()
  {
   link = new Link(diagram, begin, end);
   link.dashed = dashed;
   link.arrow = arrow;
   if(this.oldLink != null && !this.oldLink.getTitle().equals(""))
   {
     link.setTitle(oldLink.getTitle());
   }
   diagram.addLink((Link)link);
  }
}