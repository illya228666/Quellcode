package dgrams;

/**
 * <p>Überschrift: Dgrams - Editor zur eER-/UML-Modellierung</p>
 * <p>Beschreibung: Modellierungswerkzeuge für eER- und UML-Diagramme</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Organisation: </p>
 * @author Anika Otten
 * @version 1.0
 */

import java.awt.Point;

public class MoveShape extends Command
{
  Shape shape;
  Point newLocation;
  Point oldLocation;

  public MoveShape(Shape s, Point p)
  {
    this.shape = s;
    this.newLocation = p;
    this.oldLocation = s.bounds.getLocation();
  }

  void undo()
  {
    shape.setLocation(oldLocation);
  }

  void run()
  {
    shape.setLocation(newLocation);
  }
}