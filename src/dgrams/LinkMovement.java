package dgrams;

import java.awt.Point;

/**
 * Command-Klasse zum Verschieben einer einfachen Linie.
 * Änderung der Position der aktuell marktierten Linie nachdem
 * eine mouseDragged-Aktion durchgeführt wurde
 */

public class LinkMovement extends Command

{
  Link link;
  Point oldbegin, oldend;
  Point newbegin, newend;


  public LinkMovement(Link l, Point begin, Point end)
  {
    link = l;
    oldbegin = (Point)l.getBegin().clone();
    oldend = (Point)l.getEnd().clone();
    newbegin = (Point)begin.clone();
    newend = (Point)end.clone();
  }

  /**
   * Start- und Endpunkt der Linie auf alte Werte zurücksetzen
   */
  void undo()
  {
    link.setBegin(oldbegin);
    link.setEnd(oldend);
    link.startShape = null;
    link.endShape = null;
  }

  /**
   * Start- und Endpunkt der Linie auf neue Werte setzen
   */
  void run()
  {
    link.setBegin(newbegin);
    link.setEnd(newend);
    link.startShape = null;
    link.endShape = null;
  }
}