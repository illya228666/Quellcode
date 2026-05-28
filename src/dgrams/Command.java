package dgrams;

import java.util.logging.*;


/**
 * Oberklasse für alle Klassen, die eine Manipulation/Aktion repräsentieren
 */
abstract class Command
{
  Logger logger = Logger.getLogger("dgrams");

  /**
   * Durchführen der Aktion
   */
  abstract void run();
  /**
   * Zurücksetzen der Aktion
   */
  abstract void undo();
}