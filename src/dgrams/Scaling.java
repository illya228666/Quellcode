package dgrams;



import java.awt.Point;
import java.util.logging.*;

/**
 * Command-Klasse zum Skalieren eines Elementes.
 */
public class Scaling extends Command
{
  Shape shape;
  int new_width;
  int new_height;
  int old_width;
  int old_height;
  Point old_location;

  public Scaling(Shape s, int x, int y)
  {
    old_width = s.bounds.width;
    old_height = s.bounds.height;
    shape = s;
    new_width = x;
    new_height = y;
    logger.log(Level.INFO, "Create new Scaling");
  }

  /**
   * Größe des Shape-Objekts wird auf die alten Werte zurückgesetzt.
   */
  void undo()
  {
    shape.setSize(old_width, old_height);
  }

  /**
   * Größe des Shape-Objekts wird auf die neuen Werte gesetzt
   */
  void run()
  {
    shape.setSize(new_width, new_height);
    shape.repaint();
  }
}