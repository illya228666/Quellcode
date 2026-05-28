package dgrams;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

/**
 *  Dialogfenster zum Abfragen des gewünschten Diagrammtyps:
 *  ER-Modell oder UML-Diagramm, bzw. zum Öffnen bereits vorhandener Diagramme
 */

public class NewDialog extends JDialog {
  JPanel panel1 = new JPanel();
  GridBagLayout gridBagLayout1 = new GridBagLayout();
  JLabel jLabel1 = new JLabel();
  JRadioButton jRadioButtonER = new JRadioButton();
  JRadioButton jRadioButtonUML = new JRadioButton();
  JButton jButtonOK = new JButton();
  View view;
  String type = "";
  ButtonGroup buttonGroup1 = new ButtonGroup();
  JButton jButtonOpen = new JButton();

  public NewDialog(Frame frame, String title, boolean modal) {
    super(frame, title, modal);
    this.view = (View)frame;
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public NewDialog() {
    this(null, "", false);
  }
  private void jbInit() throws Exception {
    panel1.setLayout(gridBagLayout1);
    panel1.setMinimumSize(new Dimension(240, 200));
    panel1.setPreferredSize(new Dimension(240, 200));
    panel1.addComponentListener(new NewDialog_panel1_componentAdapter(this));
    panel1.setMaximumSize(new Dimension(240, 200));
    jLabel1.setFont(new java.awt.Font("Dialog", 1, 12));
    jLabel1.setForeground(Color.black);
    jLabel1.setText("Wählen Sie einen Diagrammtyp aus:");
    jRadioButtonER.setText("Entity-Relationship-Modell");
    jRadioButtonER.addActionListener(new NewDialog_jRadioButtonER_actionAdapter(this));
    jRadioButtonUML.setText("UML-Diagramm");
    jRadioButtonUML.addActionListener(new NewDialog_jRadioButtonUML_actionAdapter(this));
    jButtonOK.setText("Neu");
    jButtonOK.addActionListener(new NewDialog_jButtonOK_actionAdapter(this));
    this.setModal(true);
    this.setTitle("Diagrammtyp auswählen");
    jButtonOpen.setText("Öffnen...");
    jButtonOpen.addActionListener(new NewDialog_jButtonOpen_actionAdapter(this));
    getContentPane().add(panel1);
    panel1.add(jLabel1,            new GridBagConstraints(0, 0, 3, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 3, 25, 0), 0, 0));
    panel1.add(jRadioButtonER,          new GridBagConstraints(0, 1, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 10, 0, 0), 0, 0));
    panel1.add(jRadioButtonUML,         new GridBagConstraints(0, 2, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 10, 0, 0), 0, 0));
    panel1.add(jButtonOpen,   new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.SOUTHEAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    panel1.add(jButtonOK,        new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0
            ,GridBagConstraints.SOUTH, GridBagConstraints.NONE, new Insets(25, 40, 0, 0), 0, 0));
    this.setLocation(new Point(view.getLocation().x + view.getWidth()/2-120, view.getLocation().y + view.getHeight()/2-100));
    buttonGroup1.add(jRadioButtonUML);
    buttonGroup1.add(jRadioButtonER);
  }

  void jRadioButtonUML_actionPerformed(ActionEvent e)
  {
    this.type = "uml";
  }

  void jRadioButtonER_actionPerformed(ActionEvent e)
  {
    this.type = "er";
  }

  void jButtonOK_actionPerformed(ActionEvent e) {
    if(!this.type.equals(""))
      this.hide();
  }

  void panel1_componentHidden(ComponentEvent e) {
    view.hide();
  }


  protected void processWindowEvent(WindowEvent e)
  {
    if (e.getID() == WindowEvent.WINDOW_CLOSING)
    {
      System.exit(0);
    }
    super.processWindowEvent(e);
  }

  void jButtonOpen_actionPerformed(ActionEvent e)
  {
    this.type = "open";
    this.hide();
  }


}

class NewDialog_jRadioButtonUML_actionAdapter implements java.awt.event.ActionListener {
  NewDialog adaptee;

  NewDialog_jRadioButtonUML_actionAdapter(NewDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jRadioButtonUML_actionPerformed(e);
  }
}

class NewDialog_jRadioButtonER_actionAdapter implements java.awt.event.ActionListener {
  NewDialog adaptee;

  NewDialog_jRadioButtonER_actionAdapter(NewDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jRadioButtonER_actionPerformed(e);
  }
}

class NewDialog_jButtonOK_actionAdapter implements java.awt.event.ActionListener {
  NewDialog adaptee;

  NewDialog_jButtonOK_actionAdapter(NewDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonOK_actionPerformed(e);
  }
}

class NewDialog_panel1_componentAdapter extends java.awt.event.ComponentAdapter {
  NewDialog adaptee;

  NewDialog_panel1_componentAdapter(NewDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void componentHidden(ComponentEvent e) {
    adaptee.panel1_componentHidden(e);
  }
}

class NewDialog_jButtonOpen_actionAdapter implements java.awt.event.ActionListener {
  NewDialog adaptee;

  NewDialog_jButtonOpen_actionAdapter(NewDialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jButtonOpen_actionPerformed(e);
  }
}