package dgrams;


import java.util.Vector;


/**
 * Diese Klasse speichert alle Aktionen/Manipulationen in Forma von Command-
 * Klassen ab und sorgt für die Ausführung einer Aktion, außerdem kann hier
 * eine "undo" vorgenommen werden
 */

public class CommandProcessor
{
  Vector commands;
  View view;

  public CommandProcessor(View v)
  {
    commands = new Vector();
    view = v;
  }

  /**
   * Durchführung der letzen Aktion
   * @param c Aktion
   */
  public void execute(Command c)
  {
    commands.add(c);
    c.run();
    if(!view.jMenuItemRueckgaengig.isEnabled())
    {
      view.jMenuItemRueckgaengig.setEnabled(true);
    }
  }

  /**
   * Rückgängig-machen der letzten Aktion
   */
  public void undo()
  {
    if(commands.size() > 0)
    {
      ((Command)commands.remove(commands.size()-1)).undo();
      if(commands.size() == 0)
      {
        view.jMenuItemRueckgaengig.setEnabled(false);
      }
    }
  }
}