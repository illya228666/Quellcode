package dgrams;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.geom.Rectangle2D;
import java.awt.font.*;
import java.util.*;
import javax.swing.border.*;
import javax.swing.table.*;
import javax.swing.event.*;

/**
 * Dialogfenster zum Eintragen von Attributen für ein Paket.
 */

public class PackagePropertyDialog extends JDialog {

  String object_title;
  View view;
  Font font;

  public static final String ATTRIBUTE = "attribute";

  private Border border1;
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JTabbedPane jTabbedPane1 = new JTabbedPane();
  Vector a_data = new Vector();
  Vector a_columns = new Vector();
  GridBagLayout gridBagLayout1 = new GridBagLayout();
  JPanel jPanel1 = new JPanel();
  GridBagLayout gridBagLayout3 = new GridBagLayout();
  PackagePopupMenu ppm;
  JScrollPane jScrollPane3 = new JScrollPane();
  JTable jTableAttribute;
  JButton jButtonAOK = new JButton();
  JButton jButtonAAbbrechen = new JButton();
  Vector scope = new Vector();


  public PackagePropertyDialog(Frame frame, PackagePopupMenu ppm) {
    super(frame);
    view = (View)frame;
    object_title = "";
    this.ppm = ppm;
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public PackagePropertyDialog()
  {
  }

  private void jbInit() throws Exception {
    jScrollPane3.getViewport().setBackground(SystemColor.activeCaptionBorder);
    jScrollPane3.setAutoscrolls(true);
    jButtonAOK.setText("OK");
    jButtonAOK.addActionListener(new PackagePropertyDialog_jButtonAOK_actionAdapter(this));
    jButtonAAbbrechen.setText("Abbrechen");
    jButtonAAbbrechen.addActionListener(new PackagePropertyDialog_jButtonAAbbrechen_actionAdapter(this));

    scope.add("#");
    scope.add("+");
    scope.add("-");
    scope.add("~");

    a_columns.add("Bezeichnung");
    a_columns.add("Sichtbarkeit");
    a_data = ((Package)view.dviewer.diagram.selection).attributes;
    jTableAttribute = new JTable(new DefaultTableModel(a_data, a_columns));
    this.setSize(new Dimension(216, 150));
    this.addMouseListener(new PackagePropertyDialog_this_mouseAdapter(this));
    this.addWindowListener(new PackagePropertyDialog_this_windowAdapter(this));
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    this.setTitle("Paketeigenschaften");
    this.setModal(false);


    jPanel1.setLayout(gridBagLayout3);
    jPanel1.setBackground(SystemColor.activeCaptionBorder);
    jPanel1.setMaximumSize(new Dimension(250, 170));
    jPanel1.setMinimumSize(new Dimension(250, 170));
    jPanel1.setPreferredSize(new Dimension(250, 170));
    jTableAttribute.setMaximumSize(new Dimension(150, 130));
    jTableAttribute.setMinimumSize(new Dimension(150, 130));
    jTableAttribute.setPreferredSize(new Dimension(150, 130));
    jTableAttribute.getTableHeader().setReorderingAllowed(false);
    jTableAttribute.addMouseListener(new java.awt.event.MouseAdapter()
    {
      public void mousePressed(MouseEvent e)
      {
        this_mousePressed(e);
      }
      public void mouseReleased(MouseEvent e)
      {
        this_mouseReleased(e);
      }
    });
    jTableAttribute.setDragEnabled(false);
    jScrollPane3.setMaximumSize(new Dimension(250, 150));
    jScrollPane3.setMinimumSize(new Dimension(250, 150));
    jScrollPane3.setPreferredSize(new Dimension(250, 150));

    jTabbedPane1.setEnabled(true);
    jTabbedPane1.setMaximumSize(new Dimension(250, 180));
    jTabbedPane1.setMinimumSize(new Dimension(250, 180));
    jTabbedPane1.setPreferredSize(new Dimension(250, 180));
    this.getContentPane().add(jTabbedPane1);
    jTabbedPane1.add(jPanel1,  "Elemente");
    jPanel1.add(jScrollPane3,        new GridBagConstraints(0, 0, 2, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jScrollPane3.getViewport().add(jTableAttribute);
    jPanel1.add(jButtonAAbbrechen,    new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(2, 0, 1, 0), 0, 0));
    jPanel1.add(jButtonAOK,   new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(2, 44, 1, 0), 0, 0));
  }


  void view_windowClosing(WindowEvent e) {
    this.hide();
    this.ppm.ppdlg_open = false;
  }

  void view_componentHidden(ComponentEvent e) {
    this.ppm.ppdlg_open = false;
  }

  void this_focusLost(FocusEvent e) {
    this.hide();
    this.ppm.ppdlg_open = false;
  }



  void this_mousePressed(MouseEvent e)
  {
    checkPopup(e);
    repaint();
  }

  void this_mouseReleased(MouseEvent e)
  {
    checkPopup(e);
    repaint();
  }

  void this_windowDeactivated(WindowEvent e) {
    this.hide();
    this.ppm.ppdlg_open = false;
  }


 /**
  * Kontextmenü zum Hinzufügen bzw. Entfernen von Attributen zu einem
  * Paket
  */
  public void checkPopup(MouseEvent e)
  {
      if(e.isPopupTrigger())
      {
        JPopupMenu jpm = new JPopupMenu();
        JMenuItem jmi_neu = new JMenuItem("Neu...");
        JMenuItem jmi_delete = new JMenuItem("Löschen...");
        final JTable temp = (JTable)e.getComponent();
        jmi_neu.addActionListener(new java.awt.event.ActionListener()
        {
          public void actionPerformed(ActionEvent ae)
          {
           if(temp.equals(jTableAttribute))
            {
              Vector v = new Vector();
              v.add("");
              TableColumn scopeColumn = jTableAttribute.getColumnModel().getColumn(1);
              JComboBox jcb = new JComboBox(scope);
              scopeColumn.setCellEditor(new DefaultCellEditor(jcb));

              v.add("");
              a_data.add(v);
              jTableAttribute.validate();
              jTableAttribute.repaint();
            }
          }
        });
        jmi_delete.addActionListener(new java.awt.event.ActionListener()
        {
          public void actionPerformed(ActionEvent ae)
          {
            if(temp.equals(jTableAttribute))
            {
              if(a_data.size() > 0 && jTableAttribute.getSelectedRowCount() > 0)
                a_data.remove(jTableAttribute.getSelectedRow());
              jTableAttribute.validate();
              jTableAttribute.repaint();
            }
          }
        });

        jpm.add(jmi_neu);
        jpm.add(jmi_delete);
        jpm.show(e.getComponent(), e.getX(), e.getY());
      }
   }

  void jButtonAOK_actionPerformed(ActionEvent e)
  {
    ((Package)view.dviewer.diagram.selection).attributes =
        updateTableContent(jTableAttribute, a_data);
    this.hide();
    this.ppm.ppdlg_open = false;
    view.dviewer.repaint();
  }

  void jButtonMAbbrechen_actionPerformed(ActionEvent e) {
    this.hide();
  }

  void jButtonAAbbrechen_actionPerformed(ActionEvent e) {
    this.hide();
  }

  /**
   * Aktualisieren des Vektors mit den Datensätzen(z.B. für Methoden).
   * Neue Tabelleneinträge werden hinzugefügt, gelöschte werden entfernt.
   * @param ct Tabelle, die über das Dialogfenster geändert wurde
   * @param vec Vektor, in dem die Tabelleneinträge gespeichert werden
   * @return Vektor mit aktualisierten Tabelleneinträgen
   */
  public Vector updateTableContent(JTable ct, Vector vec)
  {
    int cols = ct.getModel().getColumnCount();
    int rows = ct.getModel().getRowCount();

    Vector new_data = new Vector();
    for(int j = 0; j < rows; j++)
    {
      Vector temp = new Vector();
      for (int i = 0; i < cols; i++) {
        temp.add(((String)ct.getValueAt(j, i)).trim());
      }
      temp = removeSpace(temp);
      new_data.add(temp);
    }
    vec.removeAllElements();
    vec = (Vector)new_data.clone();
    return vec;
  }


  public Vector removeSpace(Vector vec)
   {
     Vector old = vec;
     Vector newVec = new Vector();
     for(int i=0; i < old.size(); i++)
     {
       Object o = old.elementAt(i);
       if(o.getClass().getName().equals("java.lang.String"))
       {
          String temp = ((String)o).trim();
          newVec.add(temp);
       }
       else if(o.getClass().getName().equals("java.lang.Boolean"))
       {
         newVec.add(o);
       }
     }
     return newVec;
   }



  public Vector convertVector(Vector vec)
  {
    Vector result = new Vector();
    for(int i=0; i < vec.size(); i++)
    {
      Vector temp = new Vector();
      temp.add(vec.elementAt(i));
      result.add(temp);
    }
    return result;
  }

}

class PackagePropertyDialog_this_windowAdapter extends java.awt.event.WindowAdapter {
  PackagePropertyDialog adaptee;

  PackagePropertyDialog_this_windowAdapter(PackagePropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void windowDeactivated(WindowEvent e) {
    adaptee.this_windowDeactivated(e);
  }
}

class PackagePropertyDialog_this_mouseAdapter extends java.awt.event.MouseAdapter {
  PackagePropertyDialog adaptee;

  PackagePropertyDialog_this_mouseAdapter(PackagePropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void mousePressed(MouseEvent e) {
    adaptee.this_mousePressed(e);
  }
}

class PackagePropertyDialog_jButtonAOK_actionAdapter implements java.awt.event.ActionListener {
  PackagePropertyDialog adaptee;

  PackagePropertyDialog_jButtonAOK_actionAdapter(PackagePropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonAOK_actionPerformed(e);
  }
}



class PackagePropertyDialog_jButtonAAbbrechen_actionAdapter implements java.awt.event.ActionListener {
  PackagePropertyDialog adaptee;

  PackagePropertyDialog_jButtonAAbbrechen_actionAdapter(PackagePropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonAAbbrechen_actionPerformed(e);
  }
}

