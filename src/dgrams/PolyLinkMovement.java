package dgrams;


import java.awt.Point;
import java.util.*;


/**
 * Command-Klassen zum Verschieben einer verzweigten Linie.
 * Änderung der Position der aktuell markierten PolyLinie nachdem
 * eine mouseDragged-Aktion durchgeführt wurde.
 */

public class PolyLinkMovement extends Command
{
  PolyLink link;
  Vector oldpoints;
  Vector newpoints;

  public PolyLinkMovement(PolyLink l, Vector points)
  {
    oldpoints = (Vector)l.getPoints().clone();
    newpoints = (Vector)points.clone();
    link = l;
  }

  /**
   * Eckpunkte der Polylinie werden auf die alten Werte zurückgesetzt.
   */
  void undo()
  {
    link.setPoints(oldpoints);
    link.startShape = null;
    link.endShape = null;
  }


  /**
   * Eckpunkte der Polylinie werden auf die neuen Werte gesetzt
   */
  void run()
  {
    link.setPoints(newpoints);
    link.startShape = null;
    link.endShape = null;
  }
}