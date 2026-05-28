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
 * In diesem Dialogfenster können Attribute und Methoden
 *  für einen Zustand festgelegt werden.
 */


public class ConditionPropertyDialog extends JDialog {

  String object_title;
  View view;
  Font font;

  public static final String ATTRIBUTE = "attribute";
  public static final String METHOD = "method";

  private Border border1;
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JTabbedPane jTabbedPane1 = new JTabbedPane();
  Vector m_data = new Vector();
  Vector m_columns = new Vector();
  Vector a_data = new Vector();
  Vector a_columns = new Vector();
  GridBagLayout gridBagLayout1 = new GridBagLayout();
  JPanel panel1 = new JPanel();
  JPanel jPanel1 = new JPanel();
  GridBagLayout gridBagLayout3 = new GridBagLayout();
  ConditionPopupMenu conpm;
  JScrollPane jScrollPane1 = new JScrollPane();
  JTable jTableMethod;
  JScrollPane jScrollPane3 = new JScrollPane();
  JTable jTableAttribute;
  JButton jButtonMOK = new JButton();
  JButton jButtonAOK = new JButton();
  JButton jButtonAAbbrechen = new JButton();
  JButton jButtonMAbbrechen = new JButton();


  public ConditionPropertyDialog(Frame frame, ConditionPopupMenu conpm) {
    super(frame);
    view = (View)frame;
    object_title = "";
    this.conpm = conpm;
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public ConditionPropertyDialog()
  {
  }

  private void jbInit() throws Exception {
    jScrollPane1.getViewport().setBackground(SystemColor.activeCaptionBorder);
    jScrollPane3.getViewport().setBackground(SystemColor.activeCaptionBorder);
    jScrollPane3.setAutoscrolls(true);
    jButtonMOK.setToolTipText("");
    jButtonMOK.setText("OK");
    jButtonMOK.addActionListener(new ConditionPropertyDialog_jButtonMOK_actionAdapter(this));
    jButtonAOK.setText("OK");
    jButtonAOK.addActionListener(new ConditionPropertyDialog_jButtonAOK_actionAdapter(this));
    jButtonAAbbrechen.setText("Abbrechen");
    jButtonAAbbrechen.addActionListener(new ConditionPropertyDialog_jButtonAAbbrechen_actionAdapter(this));
    jButtonMAbbrechen.setText("Abbrechen");
    jButtonMAbbrechen.addActionListener(new ConditionPropertyDialog_jButtonMAbbrechen_actionAdapter(this));
    m_columns.add("Bezeichnung");
    a_columns.add("Bezeichnung");
    m_data = ((Condition)view.dviewer.diagram.selection).methods;
    a_data = ((Condition)view.dviewer.diagram.selection).attributes;
    jTableMethod = new JTable(new DefaultTableModel(m_data, m_columns));
    jTableAttribute = new JTable(new DefaultTableModel(a_data, a_columns));
    panel1.setPreferredSize(new Dimension(150, 170));
    panel1.setMinimumSize(new Dimension(150, 170));
    panel1.setBackground(SystemColor.activeCaptionBorder);
    panel1.setMaximumSize(new Dimension(150, 170));
    panel1.setLayout(gridBagLayout1);
    this.setSize(new Dimension(150, 150));
    this.addMouseListener(new ConditionPropertyDialog_this_mouseAdapter(this));
    this.addWindowListener(new ConditionPropertyDialog_this_windowAdapter(this));
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    this.setTitle("Zustandseigenschaften");
    this.setModal(false);


    jPanel1.setLayout(gridBagLayout3);
    jPanel1.setBackground(SystemColor.activeCaptionBorder);
    jPanel1.setMaximumSize(new Dimension(150, 170));
    jPanel1.setMinimumSize(new Dimension(150, 170));
    jPanel1.setPreferredSize(new Dimension(150, 170));
    jTableMethod.setMaximumSize(new Dimension(150, 130));
    jTableMethod.setPreferredSize(new Dimension(150, 130));
    jTableMethod.addMouseListener(new java.awt.event.MouseAdapter()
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
    jTableMethod.setDragEnabled(false);
    jTableMethod.getTableHeader().setReorderingAllowed(false);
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
    jScrollPane1.setMaximumSize(new Dimension(150, 150));
    jScrollPane1.setMinimumSize(new Dimension(150, 150));
    jScrollPane1.setPreferredSize(new Dimension(150, 150));
    jScrollPane3.setMaximumSize(new Dimension(150, 150));
    jScrollPane3.setMinimumSize(new Dimension(150, 150));
    jScrollPane3.setPreferredSize(new Dimension(150, 150));

    jTabbedPane1.setEnabled(true);
    jTabbedPane1.setMaximumSize(new Dimension(160, 180));
    jTabbedPane1.setMinimumSize(new Dimension(160, 180));
    jTabbedPane1.setPreferredSize(new Dimension(160, 180));
    this.getContentPane().add(jTabbedPane1);
    jTabbedPane1.add(panel1, "Methoden");
    panel1.add(jButtonMOK,    new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(5, 5, 0, 0), 0, 0));
    panel1.add(jScrollPane1, new GridBagConstraints(0, 0, 2, 1, 1.0, 1.0
            ,GridBagConstraints.SOUTH, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jScrollPane1.getViewport().add(jTableMethod);
    panel1.add(jButtonMAbbrechen,   new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0
        ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(5, 0, 0, 0), 0, 0));
    jTabbedPane1.add(jPanel1, "Attribute");
    jPanel1.add(jScrollPane3,    new GridBagConstraints(0, 0, 2, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jScrollPane3.getViewport().add(jTableAttribute);
    jPanel1.add(jButtonAOK,     new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(5, 5, 0, 0), 0, 0));
    jPanel1.add(jButtonAAbbrechen,   new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(5, 0, 0, 0), 0, 0));
  }


  public void checkClass(String tab)
  {
    if(tab.equals(ATTRIBUTE))
    {
      jTabbedPane1.setSelectedIndex(1);
    }
    else if(tab.equals(METHOD))
    {
      jTabbedPane1.setSelectedIndex(0);
    }
  }





  void view_windowClosing(WindowEvent e) {
    this.hide();
    this.conpm.conpdlg_open = false;
  }

  void view_componentHidden(ComponentEvent e) {
    this.conpm.conpdlg_open = false;
  }

  void this_focusLost(FocusEvent e) {
    this.hide();
    this.conpm.conpdlg_open = false;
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
    this.conpm.conpdlg_open = false;
  }

  /**
   * Kontextmenü zum Hinzufügen bzw. Entfernen von Methoden und
   * Attributen zu einem Zustand
   * @param e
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
            if(temp.equals(jTableMethod))
            {
              Vector v = new Vector();
              v.add("");
              m_data.add(v);
              jTableMethod.validate();
              jTableMethod.repaint();
            }
            else if(temp.equals(jTableAttribute))
            {
              Vector v = new Vector();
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
            if(temp.equals(jTableMethod))
            {
              if(m_data.size() > 0 && jTableMethod.getSelectedRowCount() > 0)
                m_data.remove(jTableMethod.getSelectedRow());
              jTableMethod.validate();
              jTableMethod.repaint();
            }
            else if(temp.equals(jTableAttribute))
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
    if(jTableAttribute.isEditing())
    {
      jTableAttribute.getCellEditor().stopCellEditing();
    }
    ((Condition)view.dviewer.diagram.selection).methods =
        updateTableContent(jTableMethod, m_data);
    ((Condition)view.dviewer.diagram.selection).attributes =
        updateTableContent(jTableAttribute, a_data);
    this.hide();
    this.conpm.conpdlg_open = false;
    view.dviewer.repaint();
  }

  void jButtonMAbbrechen_actionPerformed(ActionEvent e) {
    this.hide();
  }

  void jButtonAAbbrechen_actionPerformed(ActionEvent e) {
    this.hide();
  }

  void jButtonMOK_actionPerformed(ActionEvent e) {
    if(jTableMethod.isEditing())
    {
      jTableMethod.getCellEditor().stopCellEditing();
    }
    ((Condition)view.dviewer.diagram.selection).methods =
        updateTableContent(jTableMethod, m_data);
    ((Condition)view.dviewer.diagram.selection).attributes =
        updateTableContent(jTableAttribute, a_data);
    this.hide();
    this.conpm.conpdlg_open = false;
    view.dviewer.repaint();
  }

  public Vector updateTableContent(JTable ct, Vector vec)
  {
    int cols = ct.getModel().getColumnCount();
    int rows = ct.getModel().getRowCount();
    Vector new_data = new Vector();
    for(int j = 0; j < rows; j++)
    {
      Vector temp = new Vector();
      for (int i = 0; i < cols; i++) {
        temp.add(ct.getValueAt(j, i));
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

class ConditionPropertyDialog_this_windowAdapter extends java.awt.event.WindowAdapter {
  ConditionPropertyDialog adaptee;

  ConditionPropertyDialog_this_windowAdapter(ConditionPropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void windowDeactivated(WindowEvent e) {
    adaptee.this_windowDeactivated(e);
  }
}

class ConditionPropertyDialog_this_mouseAdapter extends java.awt.event.MouseAdapter {
  ConditionPropertyDialog adaptee;

  ConditionPropertyDialog_this_mouseAdapter(ConditionPropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void mousePressed(MouseEvent e) {
    adaptee.this_mousePressed(e);
  }
}

class ConditionPropertyDialog_jButtonAOK_actionAdapter implements java.awt.event.ActionListener {
  ConditionPropertyDialog adaptee;

  ConditionPropertyDialog_jButtonAOK_actionAdapter(ConditionPropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonAOK_actionPerformed(e);
  }
}

class ConditionPropertyDialog_jButtonMAbbrechen_actionAdapter implements java.awt.event.ActionListener {
  ConditionPropertyDialog adaptee;

  ConditionPropertyDialog_jButtonMAbbrechen_actionAdapter(ConditionPropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonMAbbrechen_actionPerformed(e);
  }
}

class ConditionPropertyDialog_jButtonAAbbrechen_actionAdapter implements java.awt.event.ActionListener {
  ConditionPropertyDialog adaptee;

  ConditionPropertyDialog_jButtonAAbbrechen_actionAdapter(ConditionPropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonAAbbrechen_actionPerformed(e);
  }
}

class ConditionPropertyDialog_jButtonMOK_actionAdapter implements java.awt.event.ActionListener {
  ConditionPropertyDialog adaptee;

  ConditionPropertyDialog_jButtonMOK_actionAdapter(ConditionPropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonMOK_actionPerformed(e);
  }
}
