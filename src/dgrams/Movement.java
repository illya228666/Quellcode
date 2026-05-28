package dgrams;

import java.awt.Point;


/**
 * Command-Klassen zum Verschieben eines Shape-Objektes
 * Änderung der Position des aktuell marktierten Objekts nachdem
 * eine mouseDragged-Aktion durchgeführt wurde
 */
public class Movement extends Command

{
  Shape shape;
  Point oldLocation;
  Point newLocation;

  public Movement(Shape s, Point p)
  {
    shape = s;
    oldLocation = s.getLocation();
    newLocation = p;
  }

  /**
   * Position des Shape-Objektes wird auf die alten Werte zurückgesetzt
   */
  void undo()
  {
    shape.setLocation(oldLocation);
  }

  /**
   * Position des Shape-Objektes wird auf die neuen Werte gesetzt
   */
  void run()
  {
    shape.setLocation(newLocation);
  }
}