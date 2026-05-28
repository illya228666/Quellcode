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
import java.util.logging.*;

/**
 * In diesem Dialogfenster können Attribute, Methoden und sonstige Eigen-
 * schaften für eine Klasse festgelegt werden.
 */

public class ClassPropertyDialog extends JDialog {

  String object_title;
  View view;
  Font font;

  public static final String ATTRIBUTE = "attribute";
  public static final String METHOD = "method";
  public static final String PROPERTY = "property";

  private Border border1;
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JTabbedPane jTabbedPane1 = new JTabbedPane();
  private JPanel panel1 = new JPanel();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private JButton jButton2 = new JButton();
  private JButton jButtonMOK = new JButton();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel1 = new JPanel();
  private GridBagLayout gridBagLayout3 = new GridBagLayout();
  private JButton jButton3 = new JButton();
  private JButton jButtonAOK = new JButton();
  private JTable jTableMethod;
  private JTable jTableAttribute;
  Vector m_data, m_old = new Vector();
  Vector m_columns = new Vector();
  Vector a_data, a_old = new Vector();
  Vector a_columns = new Vector();
  Logger logger = Logger.getLogger("dgrams");
  private JScrollPane jScrollPane2 = new JScrollPane();
  private JPanel jPanel2 = new JPanel();
  private GridBagLayout gridBagLayout4 = new GridBagLayout();
  private JCheckBox jCheckBoxStereotyp = new JCheckBox();
  private JTextField jTextFieldBezeichnung1 = new JTextField();
  private JLabel jLabelBezeichnung1 = new JLabel();
  private JCheckBox jCheckBoxMerkmale = new JCheckBox();
  private JLabel jLabelBezeichnung2 = new JLabel();
  private JTextField jTextFieldBezeichnung2 = new JTextField();
  private JButton jButtonPOK = new JButton();
  private JButton jButton4 = new JButton();
  ClassPopupMenu cpm;
  public Vector scope = new Vector();
  JCheckBox jCheckBoxObject = new JCheckBox();
  JCheckBox jCheckBoxMulti = new JCheckBox();
  java.awt.Component component1;
  JCheckBox jCheckBoxQuali = new JCheckBox();
  JTextField jTextFieldQuali = new JTextField();
  JLabel jLabelBezeichnung3 = new JLabel();
  GridBagLayout gridBagLayout5 = new GridBagLayout();
  GridBagLayout gridBagLayout6 = new GridBagLayout();

  public ClassPropertyDialog(Frame frame, ClassPopupMenu cpm) {
    super(frame);
    view = (View)frame;
    object_title = "";
    this.cpm = cpm;
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public ClassPropertyDialog()
  {
  }

  private void jbInit() throws Exception {
    component1 = Box.createHorizontalStrut(8);
    this.setSize(new Dimension(350, 254));
    this.getContentPane().setLayout(gridBagLayout6);
    this.addWindowListener(new java.awt.event.WindowAdapter() {
      public void windowDeactivated(WindowEvent e) {
        this_windowDeactivated(e);
      }
    });
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    this.setTitle("Klasseneigenschaften");
    this.setModal(false);


    panel1.setLayout(gridBagLayout1);
    panel1.setMinimumSize(new Dimension(300, 250));
    panel1.setPreferredSize(new Dimension(300, 250));
    jScrollPane1.setAutoscrolls(true);
    jScrollPane1.setMinimumSize(new Dimension(200, 80));
    jScrollPane1.setPreferredSize(new Dimension(200, 89));
    jButton2.setMaximumSize(new Dimension(93, 25));
    jButton2.setMinimumSize(new Dimension(93, 25));
    jButton2.setPreferredSize(new Dimension(93, 25));
    jButton2.setText("Abbrechen");
    jButton2.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton2_actionPerformed(e);
      }
    });
    jButtonMOK.setMaximumSize(new Dimension(49, 25));
    jButtonMOK.setMinimumSize(new Dimension(49, 25));
    jButtonMOK.setPreferredSize(new Dimension(49, 25));
    jButtonMOK.setText("OK");
    jButtonMOK.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonMOK_actionPerformed(e);
      }
    });
    jTabbedPane1.setMinimumSize(new Dimension(300, 250));
    jTabbedPane1.setPreferredSize(new Dimension(350, 250));
    jPanel1.setLayout(gridBagLayout3);
    jButton3.setMaximumSize(new Dimension(93, 25));
    jButton3.setMinimumSize(new Dimension(93, 25));
    jButton3.setPreferredSize(new Dimension(93, 25));
    jButton3.setText("Abbrechen");
    jButton3.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton3_actionPerformed(e);
      }
    });

    jButtonAOK.setMaximumSize(new Dimension(49, 25));
    jButtonAOK.setMinimumSize(new Dimension(49, 25));
    jButtonAOK.setPreferredSize(new Dimension(49, 25));
    jButtonAOK.setText("OK");
    jButtonAOK.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonAOK_actionPerformed(e);
      }
    });

    jScrollPane2.setPreferredSize(new Dimension(200, 89));
    jScrollPane2.setMinimumSize(new Dimension(200, 80));
    jScrollPane2.setAutoscrolls(true);
    jPanel1.setMinimumSize(new Dimension(300, 250));
    jPanel1.setPreferredSize(new Dimension(300, 250));
    jPanel2.setLayout(gridBagLayout4);
    jCheckBoxStereotyp.setText("Stereotyp:");
    jCheckBoxStereotyp.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jCheckBoxStereotyp_actionPerformed(e);
      }
    });
    jLabelBezeichnung1.setText("Bezeichnung:");
    jTextFieldBezeichnung1.setMinimumSize(new Dimension(60, 21));
    jTextFieldBezeichnung1.setPreferredSize(new Dimension(60, 21));
    if(!(((ClassObject)view.dviewer.diagram.selection).stereotype.trim()).equals(""))
    {
      jTextFieldBezeichnung1.setText(
          ( (ClassObject) view.dviewer.diagram.selection).stereotype.trim());
    }
    if(jTextFieldBezeichnung1.getText().equals(""))
    {
      jLabelBezeichnung1.setEnabled(false);
      jTextFieldBezeichnung1.setEnabled(false);
      jTextFieldBezeichnung1.setEditable(false);
      jCheckBoxStereotyp.setSelected(false);
    }
    else if(!jTextFieldBezeichnung1.getText().equals(""))
    {
      jLabelBezeichnung1.setEnabled(true);
      jTextFieldBezeichnung1.setEnabled(true);
      jTextFieldBezeichnung1.setEditable(true);
      jCheckBoxStereotyp.setSelected(true);
    }
    jCheckBoxMerkmale.setText("Merkmale:");
    jCheckBoxMerkmale.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jCheckBoxMerkmale_actionPerformed(e);
      }
    });
    jLabelBezeichnung2.setText("Bezeichnung:");
    jTextFieldBezeichnung2.setMinimumSize(new Dimension(60, 21));
    jTextFieldBezeichnung2.setPreferredSize(new Dimension(60, 21));
    jTextFieldBezeichnung2.setText(
        ((ClassObject)view.dviewer.diagram.selection).feature);
    if(jTextFieldBezeichnung2.getText().equals(""))
    {
      jLabelBezeichnung2.setEnabled(false);
      jTextFieldBezeichnung2.setEnabled(false);
      jTextFieldBezeichnung2.setEditable(false);
      jCheckBoxMerkmale.setSelected(false);
    }
    else if(!jTextFieldBezeichnung2.getText().equals(""))
    {
      jLabelBezeichnung2.setEnabled(true);
      jTextFieldBezeichnung2.setEnabled(true);
      jTextFieldBezeichnung2.setEditable(true);
      jCheckBoxMerkmale.setSelected(true);
    }


    jButtonPOK.setText("OK");
    jButtonPOK.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonPOK_actionPerformed(e);
      }
    });
    jButton4.setText("Abbrechen");
    jButton4.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton4_actionPerformed(e);
      }
    });

    jCheckBoxObject.setText("Objekt");
    jCheckBoxObject.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jCheckBoxObject_actionPerformed(e);
      }
    });

    jCheckBoxMulti.setText("Multiobjekt");
    jCheckBoxMulti.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jCheckBoxMulti_actionPerformed(e);
      }
    });

    jCheckBoxQuali.setText("Qualifizierer:");
    jCheckBoxQuali.addActionListener(new ClassActionListener(this));
    jCheckBoxQuali.addActionListener(new ClassActionListener(this));
    jCheckBoxQuali.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jCheckBoxQuali_actionPerformed(e);
      }
    });

    jTextFieldQuali.setText("");
    jLabelBezeichnung3.setText("Bezeichnung:");
    scope.add("#");
    scope.add("+");
    scope.add("-");
    scope.add("~");

    m_columns.add("Sichtbarkeit");
    m_columns.add("Methodenname");
    m_columns.add("Parameter");
    m_columns.add("Rückgabetyp");
    m_columns.add("Klassenmethode");
    a_columns.add("Sichtbarkeit");
    a_columns.add("Attributname");
    a_columns.add("Typ");
    a_columns.add("Initialisierung");
    a_columns.add("Klassenattribut");
    m_data = ((ClassObject)view.dviewer.diagram.selection).methods;
    m_old = (Vector)m_data.clone();
    a_data = ((ClassObject)view.dviewer.diagram.selection).attributes;
    a_old = (Vector)a_data.clone();
    MyTableModel mtm = new MyTableModel();
    mtm.columnNames = m_columns;
    mtm.data = m_data;
    jTableMethod = new JTable(mtm);

    if(m_data.size() <= 8)
    {
      jTableMethod.setMinimumSize(new Dimension(200, 100));
      jTableMethod.setPreferredSize(new Dimension(250, 150));
      jTableMethod.setMaximumSize(new Dimension(250000, 1000000));
    }
    TableColumn scopeColumn = jTableMethod.getColumnModel().getColumn(0);
    JComboBox jcb = new JComboBox(scope);
    scopeColumn.setCellEditor(new DefaultCellEditor(jcb));

    jTableMethod.setShowGrid(true);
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
    //jTable1.setAutoCreateColumnsFromModel(true);
    MyTableModel mtm2 = new MyTableModel();
    mtm2.columnNames = a_columns;
    mtm2.data = a_data;
    //jTableAttribute = new JTable(new DefaultTableModel(a_data, a_columns));
    jTableAttribute = new JTable(mtm2);
    if(a_data.size() > 8)
      jTableAttribute.setSize(new Dimension(250, 150));
    else
    {
      jTableAttribute.setMinimumSize(new Dimension(250, 150));
      jTableAttribute.setPreferredSize(new Dimension(250, 150));
      jTableAttribute.setMaximumSize(new Dimension(250000, 10000000));
    }
    scopeColumn = jTableAttribute.getColumnModel().getColumn(0);
    scopeColumn.setCellEditor(new DefaultCellEditor(jcb));

    jTableAttribute.setShowGrid(true);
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
    jTableMethod.setDragEnabled(false);
    jTableMethod.getTableHeader().setReorderingAllowed(false);
    jTableAttribute.getTableHeader().setReorderingAllowed(false);
    this.getContentPane().add(jTabbedPane1,  new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
    jTabbedPane1.add(panel1,     "Methoden");
    panel1.add(jButton2,        new GridBagConstraints(1, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(1, 0, 0, 0), 0, 0));
    panel1.add(jScrollPane1,            new GridBagConstraints(0, 1, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(5, 0, 0, 0), 177, 66));
    jScrollPane1.getViewport().add(jTableMethod, null);
    panel1.add(jButtonMOK,        new GridBagConstraints(0, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(1, 0, 0, 0), 13, 0));

    jTabbedPane1.add(jPanel1,   "Attribute");
    jPanel1.add(jButton3,           new GridBagConstraints(1, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(1, 0, 46, 0), 0, 0));
    jPanel1.add(jButtonAOK,           new GridBagConstraints(0, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(1, 0, 0, 0), 20, 0));
    jPanel1.add(jScrollPane2,              new GridBagConstraints(0, 1, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(5, 0, 0, 0), 172, 65));
    jTabbedPane1.add(jPanel2,  "weitere Eigenschaften");
    jPanel2.add(jCheckBoxStereotyp,                  new GridBagConstraints(0, 4, 4, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 25, 0, 0), 0, 0));
    jPanel2.add(jTextFieldBezeichnung1,                   new GridBagConstraints(3, 5, 1, 2, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 5, 0, 50), 51, 0));
    jPanel2.add(jLabelBezeichnung1,                   new GridBagConstraints(2, 5, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(1, 0, 5, 0), 0, 0));
    jPanel2.add(jCheckBoxMerkmale,              new GridBagConstraints(0, 6, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 25, 0, 0), 0, 0));
    jPanel2.add(jLabelBezeichnung2,          new GridBagConstraints(2, 7, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(1, 0, 0, 0), 0, 0));
    jPanel2.add(jTextFieldBezeichnung2,          new GridBagConstraints(3, 7, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 5, 0, 50), 51, 0));
    jScrollPane2.getViewport().add(jTableAttribute, null);
    jPanel2.add(jCheckBoxObject,         new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(20, 25, 0, 0), 0, 0));
    jPanel2.add(jCheckBoxMulti,         new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 25, 0, 0), 0, 0));
    jPanel2.add(jCheckBoxQuali,     new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 25, 0, 0), 0, 0));
    jPanel2.add(jButton4,     new GridBagConstraints(3, 8, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(15, 0, 17, 0), 0, 0));
    jPanel2.add(jButtonPOK,      new GridBagConstraints(0, 8, 3, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(15, 0, 5, 0), 0, 0));
    jPanel2.add(jTextFieldQuali,          new GridBagConstraints(3, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 5, 0, 0), 105, 0));
    this.getContentPane().add(component1,  new GridBagConstraints(0, 1, 1, GridBagConstraints.REMAINDER, 1.0, 1.0
            ,GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(0, 342, 0, 0), 0, 4));
    jPanel2.add(jLabelBezeichnung3, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    if(((ClassObject)view.dviewer.diagram.selection).getMulti() == true)
      {
        jCheckBoxMulti.setSelected(true);
        jCheckBoxQuali.setEnabled(false);
        jCheckBoxObject.setEnabled(false);
      }
      else if(((ClassObject)view.dviewer.diagram.selection).getMulti() == false)
      {
        jCheckBoxMulti.setSelected(false);
        jCheckBoxQuali.setEnabled(true);
        jCheckBoxObject.setEnabled(true);
      }
      if(((ClassObject)view.dviewer.diagram.selection).getObject() == true)
      {
        jCheckBoxObject.setSelected(true);
        jCheckBoxQuali.setEnabled(false);
        jCheckBoxMulti.setEnabled(false);
        this.jTabbedPane1.setEnabledAt(0, false);
      }
      else if(((ClassObject)view.dviewer.diagram.selection).getObject() == false)
      {
        jCheckBoxObject.setSelected(false);
        jCheckBoxQuali.setEnabled(true);
        jCheckBoxMulti.setEnabled(true);
        this.jTabbedPane1.setEnabledAt(0, true);
      }
      if(!((ClassObject)view.dviewer.diagram.selection).getQuali().equals(""))
      {
        jCheckBoxQuali.setSelected(true);
        this.jTextFieldQuali.setText(((ClassObject)view.dviewer.diagram.selection).
                                     getQuali());
        this.jTextFieldQuali.setEditable(true);
        this.jTextFieldQuali.setEnabled(true);
        this.jLabelBezeichnung3.setEnabled(true);
        jCheckBoxObject.setEnabled(false);
        jCheckBoxMulti.setEnabled(false);

      }
      else
      {
        jCheckBoxQuali.setSelected(false);
        this.jTextFieldQuali.setEditable(false);
        this.jTextFieldQuali.setEnabled(false);
        this.jLabelBezeichnung3.setEnabled(true);
        jCheckBoxObject.setEnabled(true);
        jCheckBoxMulti.setEnabled(true);

      }

  }

  /**
   * Welche Registerkarte soll angezeigt werden: Methoden, Attribute,
   * Eigenschaften?
   * @param tab Name der Registerkarte
   */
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
    else if(tab.equals(PROPERTY))
    {
      jTabbedPane1.setSelectedIndex(2);
    }

  }

  /**
   * OK-Button der Methoden:
   * alle Daten werden aktualisiert: Methoden, Attribute, Eigenschaften
   * @param e
   */
  void jButtonMOK_actionPerformed(ActionEvent e)
  {
    if(jTableMethod.isEditing())
    {
      jTableMethod.getCellEditor().stopCellEditing();
    }
    ((ClassObject)view.dviewer.diagram.selection).methods =
        updateTableContent(jTableMethod, m_data);
    ((ClassObject)view.dviewer.diagram.selection).attributes =
        updateTableContent(jTableAttribute, a_data);
    ((ClassObject)view.dviewer.diagram.selection).stereotype =
        jTextFieldBezeichnung1.getText();
    ((ClassObject)view.dviewer.diagram.selection).feature =
        jTextFieldBezeichnung2.getText();

    if(jCheckBoxMulti.isSelected())
      ( (ClassObject) view.dviewer.diagram.selection).setMulti(true);
    else
      ( (ClassObject) view.dviewer.diagram.selection).setMulti(false);
    if(jCheckBoxObject.isSelected())
    {
      ( (ClassObject) view.dviewer.diagram.selection).setObject(true);
      ((ClassObject)view.dviewer.diagram.selection).methods = new Vector();
    }
    else
      ( (ClassObject) view.dviewer.diagram.selection).setObject(false);
    if(jCheckBoxQuali.isSelected())
      ( (ClassObject) view.dviewer.diagram.selection).setQuali(this.jTextFieldQuali.getText());
    else
      ( (ClassObject) view.dviewer.diagram.selection).setQuali("");




    this.hide();
    view.dviewer.repaint();
  }

  /**
   * Vektor mit Datensätzen wird aktualisiert, nachdem neue Tabelleneintraege
   * vorgenommen worden sind bzw. Eintraege entfernt wurden
   * @param ct Tabelle
   * @param vec Datenvektor
   * @return aktualisierter Datenvektor
   */
  public Vector updateTableContent(JTable ct, Vector vec)
  {
    int cols = ct.getModel().getColumnCount();
    int rows = ct.getModel().getRowCount();
    Vector new_data = new Vector();
    for(int j = 0; j < rows; j++)
    {
      Vector temp = new Vector();
      for (int i = 0; i < cols; i++)
      {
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
        String temp = (String)o;
        if(!temp.equals(" "))
        {
          temp = ( (String) o).trim();
          newVec.add(temp);
        }
        else
          newVec.add(temp);
      }
      else if(o.getClass().getName().equals("java.lang.Boolean"))
      {
        newVec.add(o);
      }
    }
    return newVec;
  }


  void view_windowClosing(WindowEvent e) {
    this.hide();
    this.cpm.cpdlg_open = false;
  }

  void view_componentHidden(ComponentEvent e) {
    this.cpm.cpdlg_open = false;
  }

  void this_focusLost(FocusEvent e) {
    this.hide();
    this.cpm.cpdlg_open = false;
  }

  void jButton2_actionPerformed(ActionEvent e)
  {
    ((ClassObject)view.dviewer.diagram.selection).attributes =
        a_old;
    ((ClassObject)view.dviewer.diagram.selection).methods =
        m_old;

    this.hide();
    view.dviewer.repaint();
  }

  void jButtonAOK_actionPerformed(ActionEvent e)
  {
    //jTableAttribute.getCellEditor().stopCellEditing();
    if(jTableAttribute.isEditing())
    {
      jTableAttribute.getCellEditor().stopCellEditing();
    }
    ((ClassObject)view.dviewer.diagram.selection).attributes =
        updateTableContent(jTableAttribute, a_data);
    ((ClassObject)view.dviewer.diagram.selection).methods =
        updateTableContent(jTableMethod, m_data);
    ((ClassObject)view.dviewer.diagram.selection).stereotype =
        jTextFieldBezeichnung1.getText();
    ((ClassObject)view.dviewer.diagram.selection).feature =
        jTextFieldBezeichnung2.getText();
    if(jCheckBoxMulti.isSelected())
      ( (ClassObject) view.dviewer.diagram.selection).setMulti(true);
    else
      ( (ClassObject) view.dviewer.diagram.selection).setMulti(false);
    if(jCheckBoxObject.isSelected())
    {
      ( (ClassObject) view.dviewer.diagram.selection).setObject(true);
      ((ClassObject)view.dviewer.diagram.selection).methods = new Vector();
    }
    else
      ( (ClassObject) view.dviewer.diagram.selection).setObject(false);
    if(jCheckBoxQuali.isSelected())
      ( (ClassObject) view.dviewer.diagram.selection).setQuali(this.jTextFieldQuali.getText());
    else
      ( (ClassObject) view.dviewer.diagram.selection).setQuali("");




    this.hide();
    view.dviewer.repaint();
  }

  void jButton3_actionPerformed(ActionEvent e)
  {
    ((ClassObject)view.dviewer.diagram.selection).attributes =
        a_old;
    ((ClassObject)view.dviewer.diagram.selection).methods =
        m_old;


    this.hide();
    view.dviewer.repaint();
  }


  void this_mousePressed(MouseEvent e)
  {
    checkPopup(e);
    this.jTabbedPane1.repaint();
    this.jTableAttribute.repaint();
    this.jTableMethod.repaint();
    repaint();
  }

  void this_mouseReleased(MouseEvent e)
  {
    checkPopup(e);
    this.jTabbedPane1.repaint();
    this.jTableAttribute.repaint();
    this.jTableMethod.repaint();
    repaint();
  }


  /**
   * Kontextmenü zum Hinzufügen bzw. Entfernen von Methoden und
   * Attributen zu einer Klasse
   * @param e
   */
  public void checkPopup(MouseEvent e)
  {
    try{
      if (e.isPopupTrigger()) {
        JPopupMenu jpm = new JPopupMenu();
        JMenuItem jmi_neu = new JMenuItem("Neu...");
        JMenuItem jmi_delete = new JMenuItem("Löschen...");
        final JTable temp = (JTable) e.getComponent();
        jmi_neu.addActionListener(new java.awt.event.ActionListener() {
          public void actionPerformed(ActionEvent ae) {
            if (temp.equals(jTableMethod)) {
              Vector v = new Vector();
              v.add(" ");
              TableColumn scopeColumn = jTableMethod.getColumnModel().
                  getColumn(0);
              JComboBox jcb = new JComboBox(scope);
              scopeColumn.setCellEditor(new DefaultCellEditor(jcb));
              v.add(" ");
              v.add(" ");
              v.add(" ");
              v.add(Boolean.valueOf(false));
              m_data.add(v);

              jTableMethod.revalidate();
              //jTableMethod.doLayout();
            }
            else if (temp.equals(jTableAttribute)) {
              Vector v = new Vector();
              v.add(" ");
              TableColumn scopeColumn = jTableAttribute.getColumnModel().
                  getColumn(0);
              JComboBox jcb = new JComboBox(scope);
              scopeColumn.setCellEditor(new DefaultCellEditor(jcb));
              v.add(" ");
              v.add(" ");
              v.add(" ");
              v.add(Boolean.valueOf(false));
              a_data.add(v);
              jTableAttribute.revalidate();
            }
          }
        });
        jmi_delete.addActionListener(new java.awt.event.ActionListener() {
          public void actionPerformed(ActionEvent ae) {
            if (temp.equals(jTableMethod)) {
              if (m_data.size() > 0 && jTableMethod.getSelectedRowCount() > 0)
                m_data.remove(jTableMethod.getSelectedRow());
              jTableMethod.revalidate();
            }
            else if (temp.equals(jTableAttribute)) {
              if (a_data.size() > 0 &&
                  jTableAttribute.getSelectedRowCount() > 0) {
                if (jTableAttribute != null)
                  a_data.remove(jTableAttribute.getSelectedRow());
              }
              jTableAttribute.revalidate();
            }
          }
        });

        jpm.add(jmi_neu);
        jpm.add(jmi_delete);
        jpm.show(e.getComponent(), e.getX(), e.getY());
        this.repaint();
      }
      this.repaint();
    }catch(Exception ex)
    {
      logger.log(Level.WARNING, "Fehler beim Hinzufügen/Entfernen von Methoden/Attributen", ex);
    }
  }

    void jCheckBoxStereotyp_actionPerformed(ActionEvent e)
  {
    if(jCheckBoxStereotyp.isSelected())
    {
      jLabelBezeichnung1.setEnabled(true);
      jTextFieldBezeichnung1.setEditable(true);
      jTextFieldBezeichnung1.setEnabled(true);
    }
    else if(!jCheckBoxStereotyp.isSelected())
    {
      jLabelBezeichnung1.setEnabled(false);
      jTextFieldBezeichnung1.setEditable(false);
      jTextFieldBezeichnung1.setEnabled(false);
      jTextFieldBezeichnung1.setText("");
    }
  }

  void jButton4_actionPerformed(ActionEvent e)
  {
    this.hide();
  }

  void jButtonPOK_actionPerformed(ActionEvent e)
  {
    ((ClassObject)view.dviewer.diagram.selection).attributes =
        updateTableContent(jTableAttribute, a_data);
    ((ClassObject)view.dviewer.diagram.selection).methods =
        updateTableContent(jTableMethod, m_data);
    if(jTextFieldBezeichnung1.getText() != null)
    {
      ( (ClassObject) view.dviewer.diagram.selection).stereotype =
          jTextFieldBezeichnung1.getText();
    }
    if(jTextFieldBezeichnung2.getText() != null)
    {
      ( (ClassObject) view.dviewer.diagram.selection).feature =
          jTextFieldBezeichnung2.getText();
    }
    if(jCheckBoxMulti.isSelected())
      ( (ClassObject) view.dviewer.diagram.selection).setMulti(true);
    else
      ( (ClassObject) view.dviewer.diagram.selection).setMulti(false);
    if(jCheckBoxObject.isSelected())
    {
      ( (ClassObject) view.dviewer.diagram.selection).setObject(true);
      ((ClassObject)view.dviewer.diagram.selection).methods = new Vector();
    }
    else
      ( (ClassObject) view.dviewer.diagram.selection).setObject(false);
    if(jCheckBoxQuali.isSelected())
      ( (ClassObject) view.dviewer.diagram.selection).setQuali(this.jTextFieldQuali.getText());
    else
      ( (ClassObject) view.dviewer.diagram.selection).setQuali("");


    this.hide();
    view.dviewer.repaint();
  }

  void jCheckBoxMerkmale_actionPerformed(ActionEvent e)
  {
    if(jCheckBoxMerkmale.isSelected())
    {
      jLabelBezeichnung2.setEnabled(true);
      jTextFieldBezeichnung2.setEditable(true);
      jTextFieldBezeichnung2.setEnabled(true);
    }
    else if(!jCheckBoxMerkmale.isSelected())
    {
      jLabelBezeichnung2.setEnabled(false);
      jTextFieldBezeichnung2.setEditable(false);
      jTextFieldBezeichnung2.setEnabled(false);
      jTextFieldBezeichnung2.setText("");
    }
  }

  void this_windowDeactivated(WindowEvent e) {
    this.cpm.cpdlg_open = false;
  }

  void jCheckBoxObject_actionPerformed(ActionEvent e) {
    if(jCheckBoxObject.isSelected())
    {
      this.jTabbedPane1.setEnabledAt(0, false);
      this.jCheckBoxMulti.setEnabled(false);
      this.jCheckBoxQuali.setEnabled(false);
      this.jTextFieldQuali.setText("");
      this.jTextFieldQuali.setEnabled(false);
      this.jTextFieldQuali.setEditable(false);
      this.jLabelBezeichnung3.setEnabled(false);
    }
    else
    {
      this.jTabbedPane1.setEnabledAt(0, true);
      this.jCheckBoxMulti.setEnabled(true);
      this.jCheckBoxQuali.setEnabled(true);
      this.jTextFieldQuali.setEnabled(true);
      this.jTextFieldQuali.setEditable(true);
      this.jLabelBezeichnung3.setEnabled(true);
    }
  }

  void jCheckBoxMulti_actionPerformed(ActionEvent e)
  {
    if(jCheckBoxMulti.isSelected())
        {
          this.jCheckBoxObject.setEnabled(false);
          this.jCheckBoxQuali.setEnabled(false);
          this.jTextFieldQuali.setText("");
          this.jTextFieldQuali.setEnabled(false);
          this.jTextFieldQuali.setEditable(false);
          this.jLabelBezeichnung3.setEnabled(false);
        }
        else
        {
          this.jCheckBoxObject.setEnabled(true);
          this.jCheckBoxQuali.setEnabled(true);
          this.jTextFieldQuali.setEnabled(true);
          this.jTextFieldQuali.setEditable(true);
          this.jLabelBezeichnung3.setEnabled(true);
    }
  }

  void jCheckBoxQuali_actionPerformed(ActionEvent e)
  {
    if(jCheckBoxQuali.isSelected())
        {
          this.jCheckBoxMulti.setEnabled(false);
          this.jCheckBoxObject.setEnabled(false);
          this.jTextFieldQuali.setEditable(true);
          this.jTextFieldQuali.setEnabled(true);
          this.jLabelBezeichnung3.setEnabled(true);
        }
        else
        {
          this.jCheckBoxMulti.setEnabled(true);
          this.jCheckBoxObject.setEnabled(true);
          this.jTextFieldBezeichnung1.setText("");
          this.jTextFieldQuali.setEditable(false);
          this.jTextFieldQuali.setEnabled(false);
          this.jLabelBezeichnung3.setEnabled(false);
        }

  }

}

class ClassActionListener implements java.awt.event.ActionListener {
  ClassPropertyDialog adaptee;

  ClassActionListener(ClassPropertyDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jCheckBoxQuali_actionPerformed(e);
  }
}


