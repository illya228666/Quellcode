package dgrams;

import javax.swing.table.*;
import java.util.*;
import java.util.logging.*;

/**
 * Tabellen-Modell für die Dialogfenster zum Eintragen von Attributen,
 * Methoden, etc.
 */

public class MyTableModel extends AbstractTableModel {

  Vector columnNames;
  Vector data;
  Logger logger = Logger.getLogger("dgrams");

  public MyTableModel()
  {
  }

  public int getColumnCount()
  {
    return columnNames.size();
  }

  public int getRowCount()
  {
    return data.size();
  }

  public String getColumnName(int col)
  {
    return (String)columnNames.elementAt(col);
  }

  public Object getValueAt(int row, int col)
  {
    return ((Vector)data.elementAt(row)).elementAt(col);
  }


  public Class getColumnClass(int c)
  {
    return getValueAt(0, c).getClass();
  }



  public boolean isCellEditable(int row, int col)
  {
    return true;
  }

  public void setValueAt(Object value, int row, int col)
  {
    try{
      ( (Vector) data.elementAt(row)).setElementAt(value, col);
      fireTableCellUpdated(row, col);
    }catch(Exception ex)
    {
      logger.log(Level.WARNING, "Fehler beim Tabelleneintrag", ex);
    }
   }



}