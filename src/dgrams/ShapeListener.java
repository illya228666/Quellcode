package dgrams;

/**
 * Interface zur Unterstützung des Verankerungsmechanismus
 * zwischen Linien und Shape-Objekten.
 * Nach dem Verschieben des Shape-Objektes soll die verankerte
 * Linie mitverschoben werden.
 */

public interface ShapeListener {
  public void moved(Shape shape);
}