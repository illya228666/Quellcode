package dgrams;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.geom.Rectangle2D;
import java.awt.font.*;
import java.util.*;
import javax.swing.border.*;

/**
 * Die Klasse TextDialog repräsentiert ein Dialogfenster zur Beschriftung von
 * Diagrammelementen. Es beinhaltet zwei Registerkarten, von denen die eine mit
 * einem Textfeld für einzeilige Texteingabe und die andere mit einem Textfeld
 * für mehrzeilige Texteingabe versehen ist. Zusätzlich kann auf der einen Re-
 * gisterkarte eine Leserichtung mittels Checkboxen ausgewählt werden.
 */
public class TextDialog extends JDialog {

  String object_title;
  View view;
  Font font;

  private Border border1;
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JTabbedPane jTabbedPane1 = new JTabbedPane();
  private JPanel panel1 = new JPanel();
  private JButton jButton2 = new JButton();
  private JButton jButton1 = new JButton();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel1 = new JPanel();
  private GridBagLayout gridBagLayout3 = new GridBagLayout();
  private JButton jButton3 = new JButton();
  private JButton jButton4 = new JButton();
  private JPanel jPanel2 = new JPanel();
  private JTextArea jTextArea4 = new JTextArea();
  private JTextField jTextField1 = new JTextField();
  private GridBagLayout gridBagLayout4 = new GridBagLayout();
  private TitledBorder titledBorder1;
  private JPanel jPanel4 = new JPanel();
  private JTextArea jTextArea2 = new JTextArea();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private GridBagLayout gridBagLayout6 = new GridBagLayout();
  private JTextArea jTextArea1 = new JTextArea();
  private JCheckBox jCheckBoxLeft = new JCheckBox();
  private JCheckBox jCheckBoxRight = new JCheckBox();
  private JPanel jPanel3 = new JPanel();
  private GridBagLayout gridBagLayout5 = new GridBagLayout();

  public TextDialog(Frame frame) {
    super(frame);
    view = (View)frame;
    object_title = "";
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public TextDialog() {
  }

  private void jbInit() throws Exception {
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    titledBorder1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140)),"Leserichtung (für Linien)");
    this.setTitle("Beschriftung eingeben");
    this.addFocusListener(new TextDialog_this_focusAdapter(this));
    this.setModal(false);
    view.addWindowListener(new TextDialog_view_windowAdapter(this));
    view.addComponentListener(new TextDialog_view_componentAdapter(this));
    //jTextArea2.setMinimumSize(new Dimension(160, 50));
    //jTextArea2.setPreferredSize(new Dimension(160, 50));
    panel1.setLayout(gridBagLayout1);
    panel1.setMaximumSize(new Dimension(250, 250));
    panel1.setMinimumSize(new Dimension(250, 250));
    panel1.setPreferredSize(new Dimension(250, 250));
    jButton2.setMaximumSize(new Dimension(93, 25));
    jButton2.setMinimumSize(new Dimension(93, 25));
    jButton2.setPreferredSize(new Dimension(93, 25));
    jButton2.setText("Abbrechen");
    jButton2.addActionListener(new TextDialog_jButton2_actionAdapter(this));
    jButton1.setMaximumSize(new Dimension(49, 25));
    jButton1.setMinimumSize(new Dimension(49, 25));
    jButton1.setPreferredSize(new Dimension(49, 25));
    jButton1.setText("OK");
    jButton1.addActionListener(new TextDialog_jButton1_actionAdapter(this));
    jTabbedPane1.setMinimumSize(new Dimension(300, 350));
    jTabbedPane1.setPreferredSize(new Dimension(300, 350));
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

    jButton4.setMaximumSize(new Dimension(49, 25));
    jButton4.setMinimumSize(new Dimension(49, 25));
    jButton4.setPreferredSize(new Dimension(49, 25));
    jButton4.setText("OK");
    jButton4.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton4_actionPerformed(e);
      }
    });

    jTextArea4.setWrapStyleWord(true);
    jTextArea4.setRows(1);
    jTextArea4.setText("Bitte geben Sie einen Titel für\ndas markierte Objekt ein.");
    jTextArea4.setEditable(false);
    jTextArea4.setFont(new java.awt.Font("Dialog", 0, 12));
    jTextArea4.setBackground(SystemColor.controlHighlight);
    jPanel2.setLayout(gridBagLayout4);
    jPanel2.setMinimumSize(new Dimension(600, 132));
    jPanel2.setPreferredSize(new Dimension(600, 132));
    jTextArea2.setBorder(border1);
    jTextArea2.setLineWrap(true);
    jTextArea2.setWrapStyleWord(true);
    jTextArea2.setEditable(true);
    jTextArea2.setEnabled(true);
    jScrollPane1.setAutoscrolls(true);
    jScrollPane1.setMinimumSize(new Dimension(240, 140));
    jScrollPane1.setPreferredSize(new Dimension(240, 140));
    jPanel4.setLayout(gridBagLayout6);
    jTextArea1.setBackground(SystemColor.controlHighlight);
    jTextArea1.setFont(new java.awt.Font("Dialog", 0, 12));
    jTextArea1.setEditable(false);
    jTextArea1.setText("Bitte geben Sie einen Text für\ndas markierte Objekt ein.");
    jTextArea1.setRows(1);
    jTextArea1.setWrapStyleWord(true);
    jCheckBoxLeft.setSelected(false);
    jCheckBoxLeft.setText("Links");
    jCheckBoxRight.setSelected(false);
    jCheckBoxRight.setText("Rechts");
    jPanel3.setLayout(gridBagLayout5);
    jPanel3.setBorder(titledBorder1);
    jPanel1.setMinimumSize(new Dimension(822, 320));
    jPanel1.setPreferredSize(new Dimension(822, 320));
    jPanel4.setMinimumSize(new Dimension(252, 180));
    jPanel4.setPreferredSize(new Dimension(252, 180));
    this.getContentPane().add(jTabbedPane1, BorderLayout.NORTH);
    jTabbedPane1.add(panel1,    "Text");
    panel1.add(jPanel4,                                  new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 0, 7, 0), 0, 0));
    jScrollPane1.getViewport().add(jTextArea2);
    jPanel4.add(jScrollPane1,           new GridBagConstraints(0, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 0, 1, 2), 0, 0));
    jPanel4.add(jTextArea1,             new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(8, 40, 2, 1), 36, 0));
    panel1.add(jPanel3,                          new GridBagConstraints(0, 1, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 6, 1, 6), 687, 5));
    jPanel3.add(jCheckBoxRight, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jPanel3.add(jCheckBoxLeft, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    panel1.add(jButton2,        new GridBagConstraints(1, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(5, 0, 3, 0), 0, 0));
    panel1.add(jButton1,     new GridBagConstraints(0, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(5, 0, 3, 0), 13, 0));


    jTabbedPane1.add(jPanel1,  "Titel");
    jPanel1.add(jButton3,            new GridBagConstraints(1, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jPanel1.add(jButton4,             new GridBagConstraints(0, 2, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 20, 0));
    jPanel1.add(jPanel2,             new GridBagConstraints(0, 0, 3, 1, 0.0, 0.0
            ,GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(40, 0, 0, 0), 222, 0));
    jPanel2.add(jTextArea4,       new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.BOTH, new Insets(15, 116, 0, 116), 0, 0));
    jPanel2.add(jTextField1,             new GridBagConstraints(0, 1, 2, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(15, 88, 47, 91), 0, 0));
    checkClass();
    jTextField1.requestFocus();

  }


  public void checkClass() throws Exception
  {
    if(view.dviewer.diagram.selection != null &&
       (view.dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Relation"))
       || view.dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Package"))
       || view.dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.SystemBorder"))
       || view.dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.ClassObject"))
       || view.dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Sending"))
       || view.dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Receiving"))))
   {
     jTabbedPane1.setEnabledAt(0, false);
     jTabbedPane1.setEnabledAt(1, true);
     jTabbedPane1.setSelectedIndex(1);
     jTabbedPane1.getComponentAt(0).setEnabled(false);
     jTabbedPane1.getComponentAt(1).setEnabled(true);
     if(view.dviewer.diagram.selection != null)
       jTextField1.setText(view.dviewer.diagram.selection.getTitle());

     jTextField1.requestFocus();

   }
   else
   {
     jTabbedPane1.setEnabledAt(1, false);
     jTabbedPane1.setEnabledAt(0, true);
     jTabbedPane1.setSelectedIndex(0);
     jTabbedPane1.getComponentAt(0).setEnabled(true);
     jTabbedPane1.getComponentAt(1).setEnabled(false);
     if(view.dviewer.diagram.selection != null)
       jTextArea2.setText(view.dviewer.diagram.selection.getTitle());
     if(view.dviewer.diagram.selectedLink != null)
     {
       jTextArea2.setText(view.dviewer.diagram.selectedLink.getTitle());
       if(view.dviewer.diagram.selectedLink.getLeft())
         this.jCheckBoxLeft.setSelected(true);
       else
         this.jCheckBoxLeft.setSelected(false);
       if(view.dviewer.diagram.selectedLink.getRight())
         this.jCheckBoxRight.setSelected(true);
       else
         this.jCheckBoxRight.setSelected(false);
     }
     jTextArea2.requestFocus();
    }
  }

  void jButton1_actionPerformed(ActionEvent e) {
    object_title = jTextArea2.getText();
    if(view.dviewer.diagram.selection != null || view.dviewer.diagram.selectedLink != null)
    {
      Renaming rs = new Renaming(view.dviewer.diagram,
                                       object_title);
      view.cp.execute(rs);
      view.dviewer.repaint();
    }
    if(view.dviewer.diagram.selectedLink != null)
    {
      if(this.jCheckBoxLeft.isSelected())
      {
        view.dviewer.diagram.selectedLink.setLeft(true);
      }
      else
      {
        view.dviewer.diagram.selectedLink.setLeft(false);
      }
      if(this.jCheckBoxRight.isSelected())
      {
        view.dviewer.diagram.selectedLink.setRight(true);
      }
      else
      {
        view.dviewer.diagram.selectedLink.setRight(false);
      }
    }
    this.hide();
  }

  public void setObjectText(String title)
  {
    this.object_title = title;
  }

  public String getObjectText()
  {
    return object_title;
  }

  void view_windowClosing(WindowEvent e) {
    this.hide();
    view.textdlg_open = false;
  }

  void view_componentHidden(ComponentEvent e) {
    view.textdlg_open = false;
  }

  void this_focusLost(FocusEvent e) {
    this.hide();
    view.textdlg_open = false;
  }

  void jButton2_actionPerformed(ActionEvent e) {
    this.hide();
  }

  void jButton4_actionPerformed(ActionEvent e)
  {
    object_title = jTextField1.getText();
    if(view.dviewer.diagram.selection != null || view.dviewer.diagram.selectedLink != null)
    {
      Renaming rs = new Renaming(view.dviewer.diagram,
                                       object_title);
      view.cp.execute(rs);
      view.dviewer.repaint();
    }

    this.hide();
  }

  void jButton3_actionPerformed(ActionEvent e)
  {
    this.hide();
  }
}


class TextDialog_jButton1_actionAdapter implements java.awt.event.ActionListener {
  TextDialog adaptee;

  TextDialog_jButton1_actionAdapter(TextDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButton1_actionPerformed(e);
  }
}

class TextDialog_view_windowAdapter extends java.awt.event.WindowAdapter {
  TextDialog adaptee;

  TextDialog_view_windowAdapter(TextDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void windowClosing(WindowEvent e) {
    adaptee.view_windowClosing(e);
  }
}

class TextDialog_view_componentAdapter extends java.awt.event.ComponentAdapter {
  TextDialog adaptee;

  TextDialog_view_componentAdapter(TextDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void componentHidden(ComponentEvent e) {
    adaptee.view_componentHidden(e);
  }
}

class TextDialog_this_focusAdapter extends java.awt.event.FocusAdapter {
  TextDialog adaptee;

  TextDialog_this_focusAdapter(TextDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void focusLost(FocusEvent e) {
    adaptee.this_focusLost(e);
  }
}

class TextDialog_jButton2_actionAdapter implements java.awt.event.ActionListener {
  TextDialog adaptee;

  TextDialog_jButton2_actionAdapter(TextDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButton2_actionPerformed(e);
  }
}