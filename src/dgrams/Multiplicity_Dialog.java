package dgrams;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.geom.Rectangle2D;
import java.awt.font.*;
import java.util.*;
import javax.swing.border.*;

/**
 * Dialogfenster zum Eingeben von Kardinalitäten und Rollennamen.
 */

public class Multiplicity_Dialog extends JDialog {

  String object_title;
  View view;
  Font font;

  private Border border1;
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JTabbedPane jTabbedPane1 = new JTabbedPane();
  private JTextArea jTextArea2 = new JTextArea();
  private JPanel panel1 = new JPanel();
  private JTextArea jTextArea1 = new JTextArea();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private JButton jButton2 = new JButton();
  private JButton jButton1 = new JButton();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel1 = new JPanel();
  private GridBagLayout gridBagLayout3 = new GridBagLayout();
  private JTextArea jTextArea4 = new JTextArea();
  private JButton jButton3 = new JButton();
  private JButton jButton4 = new JButton();
  private JTextField jTextField1 = new JTextField();
  private JTabbedPane jTabbedPane2 = new JTabbedPane();
  private JButton jButtonAbbrechen = new JButton();
  private JTextField jTextField2 = new JTextField();
  private JLabel jLabelEnd = new JLabel();
  private JButton jButtonOK = new JButton();
  private JLabel jLabelTitle = new JLabel();
  private JTextField jTextFieldBegin = new JTextField();
  private GridBagLayout gridBagLayout4 = new GridBagLayout();
  private JLabel jLabelBegin = new JLabel();
  private JPanel jPanel2 = new JPanel();
  private JPanel jPanel3 = new JPanel();
  private JLabel jLabel1 = new JLabel();
  private GridBagLayout gridBagLayout5 = new GridBagLayout();
  private JLabel jLabel2 = new JLabel();
  private JLabel jLabel3 = new JLabel();
  private JButton jButtonROK = new JButton();
  private JButton jButtonRAbbrechen = new JButton();
  LinkPopupMenu lpm;

  private final static String MULTIPLICITY = "multiplicity";
  private final static String ROLE = "role";
  private JScrollPane jScrollPane2 = new JScrollPane();
  private JTextArea jTextAreaBegin = new JTextArea();
  private JScrollPane jScrollPane3 = new JScrollPane();
  private JTextArea jTextAreaEnd = new JTextArea();

  public Multiplicity_Dialog(Frame frame, LinkPopupMenu lpm) {
    super(frame);
    view = (View)frame;
    this.lpm = lpm;
    object_title = "";
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public Multiplicity_Dialog() {
  }

  private void jbInit() throws Exception {
    jButtonAbbrechen.setText("Abbrechen");
    jButtonAbbrechen.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonAbbrechen_actionPerformed(e);
      }
    });
    jTextField2.setMinimumSize(new Dimension(40, 21));
    jTextField2.setPreferredSize(new Dimension(40, 21));
    jTextField2.setText(view.dviewer.diagram.selectedLink.getMultiplicityEnd());
    jLabelEnd.setText("Linienende:");
    jButtonOK.setText("OK");
    jButtonOK.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonOK_actionPerformed(e);
      }
    });
    jLabelTitle.setFont(new java.awt.Font("Dialog", 1, 12));
    jLabelTitle.setText("Kardinalitäten eintragen:");
    jTextFieldBegin.setMinimumSize(new Dimension(40, 21));
    jTextFieldBegin.setPreferredSize(new Dimension(40, 21));
    jTextFieldBegin.setText(view.dviewer.diagram.selectedLink.getMultiplicityBegin());
    jLabelBegin.setText("Linienanfang:");
    jPanel2.setLayout(gridBagLayout4);
    jPanel2.setMinimumSize(new Dimension(178, 200));
    jPanel2.setPreferredSize(new Dimension(178, 200));
    jLabel1.setFont(new java.awt.Font("Dialog", 1, 12));
    jLabel1.setText("Rollen eintragen:");
    jPanel3.setLayout(gridBagLayout5);
    jLabel2.setText("Linienanfang:");
    jLabel3.setText("Linienende:");
    //jTextAreaBegin.setRows(3);
    jPanel3.setMinimumSize(new Dimension(331, 200));
    jPanel3.setPreferredSize(new Dimension(331, 200));
    jTabbedPane2.setMinimumSize(new Dimension(336, 250));
    jTabbedPane2.setPreferredSize(new Dimension(336, 250));
    jButtonROK.setText("OK");
    jButtonROK.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonROK_actionPerformed(e);
      }
    });
    jButtonRAbbrechen.setText("Abbrechen");
    jButtonRAbbrechen.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonRAbbrechen_actionPerformed(e);
      }
    });
    jTextAreaBegin.setBorder(BorderFactory.createEtchedBorder());
    jTextAreaBegin.setWrapStyleWord(true);

    jScrollPane2.setBorder(null);
    jTextAreaEnd.setBorder(BorderFactory.createEtchedBorder());
    jTextAreaEnd.setWrapStyleWord(true);

    jScrollPane3.setBorder(null);
    jScrollPane3.getViewport().setMinimumSize(new Dimension(110, 18));
    jScrollPane3.getViewport().setPreferredSize(new Dimension(110, 18));
    jScrollPane2.getViewport().setMinimumSize(new Dimension(110, 18));
    jScrollPane2.getViewport().setPreferredSize(new Dimension(110, 18));
    jScrollPane2.setAutoscrolls(true);
    jScrollPane3.setAutoscrolls(true);
    jScrollPane3.getViewport().add(jTextAreaEnd, null);
    jScrollPane2.getViewport().add(jTextAreaBegin, null);
    this.getContentPane().add(jTabbedPane2, BorderLayout.NORTH);
    jTabbedPane2.add(jPanel2,   "Kardinalitäten");
    jPanel2.add(jLabelBegin, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(0, 5, 0, 5), 0, 0));
    jPanel2.add(jTextFieldBegin, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jPanel2.add(jLabelEnd, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 5), 0, 0));
    jPanel2.add(jTextField2, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jPanel2.add(jButtonOK, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(15, 0, 10, 0), 0, 0));
    jPanel2.add(jLabelTitle, new GridBagConstraints(1, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(15, -56, 35, 10), 0, 0));
    jPanel2.add(jButtonAbbrechen, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(15, -17, 10, 17), 0, 0));
    jTabbedPane2.add(jPanel3,   "Rollen");
    jPanel3.add(jLabel2,             new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 5), 0, 0));
    jPanel3.add(jLabel3,           new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 5), 0, 0));
    jPanel3.add(jLabel1,            new GridBagConstraints(1, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 54, 19, 105), 0, 0));
    jPanel3.add(jButtonROK,       new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(10, 24, 0, 0), 0, 0));
    jPanel3.add(jButtonRAbbrechen,      new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(11, 0, 1, 0), 0, 0));
    jPanel3.add(jScrollPane2,                   new GridBagConstraints(1, 1, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 1), 120, 18));
    jPanel3.add(jScrollPane3,         new GridBagConstraints(1, 2, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(5, 0, 0, 0), 120, 18));
//    jScrollPane3.getViewport().add(jTextAreaEnd);
//    jScrollPane2.getViewport().add(jTextAreaBegin);
    jTextAreaEnd.setText(view.dviewer.diagram.selectedLink.getRoleEnd());
    jTextAreaBegin.setText(view.dviewer.diagram.selectedLink.getRoleBegin());
//    jScrollPane3.setSize(206, 18);
//    jScrollPane2.setSize(206, 18);
    //checkClass();
  }



  public void checkClass(String tab)
  {
    if(tab.equals(MULTIPLICITY))
    {
      jTabbedPane2.setSelectedIndex(0);
    }
    else if(tab.equals(ROLE))
    {
      jTabbedPane2.setSelectedIndex(1);
    }
  }


  void view_windowClosing(WindowEvent e) {
    this.hide();
    this.lpm.mdlg_open = false;
  }

  void view_componentHidden(ComponentEvent e) {
      this.lpm.mdlg_open = false;
  }

  void this_focusLost(FocusEvent e) {
    this.hide();
    this.lpm.mdlg_open = false;
  }

  void jButtonOK_actionPerformed(ActionEvent e)
  {
    String begin = jTextFieldBegin.getText();
    view.dviewer.diagram.selectedLink.setMultiplicityBegin(begin);
    String end = jTextField2.getText();
    view.dviewer.diagram.selectedLink.setMultiplicityEnd(end);
    view.dviewer.diagram.selectedLink.setRoleBegin(this.jTextAreaBegin.getText());
    view.dviewer.diagram.selectedLink.setRoleEnd(this.jTextAreaEnd.getText());

    view.dviewer.diagram.repaint();
    this.hide();
  }

  void jButtonAbbrechen_actionPerformed(ActionEvent e)
  {
    this.hide();
  }

  void jButtonROK_actionPerformed(ActionEvent e)
  {
    view.dviewer.diagram.selectedLink.setRoleBegin(this.jTextAreaBegin.getText());
    view.dviewer.diagram.selectedLink.setRoleEnd(this.jTextAreaEnd.getText());
    String begin = jTextFieldBegin.getText();
    view.dviewer.diagram.selectedLink.setMultiplicityBegin(begin);
    String end = jTextField2.getText();
    view.dviewer.diagram.selectedLink.setMultiplicityEnd(end);
    view.dviewer.diagram.repaint();
    this.hide();
  }

  void jButtonRAbbrechen_actionPerformed(ActionEvent e)
  {

    this.hide();
  }
}
