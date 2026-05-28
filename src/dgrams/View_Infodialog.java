package dgrams;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;


/**
 * Dialogfenster zur Anzeige von Version und Autor des Programms
 */
public class View_Infodialog extends JDialog{

  private JPanel panel1 = new JPanel();
  private JPanel panel2 = new JPanel();
  private JPanel insetsPanel3 = new JPanel();
  private JButton button1 = new JButton();
  private JLabel label1 = new JLabel();
  private JLabel label2 = new JLabel();
  private JLabel label3 = new JLabel();
  private String product = "Dgrams - Diagramm-Editor";
  private String version = "1.0";
  private String copyright = "Copyright (c) 2003, Anika Otten";
  private String comments = "Editor zum Erstellen von verschiedenen UML-Diagrammen";
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private GridBagLayout gridBagLayout3 = new GridBagLayout();
  private GridBagLayout gridBagLayout4 = new GridBagLayout();
  private JLabel imageLabel = new JLabel();

  public View_Infodialog(Frame parent) {
    super(parent);
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    try {
      jbInit();
    }
    catch(Exception e) {
      e.printStackTrace();
    }
  }
  //Initialisierung der Komponenten
  private void jbInit() throws Exception  {
    imageLabel.setIcon(new ImageIcon(View_Infodialog.class.getResource("pictures/dgrams_groﬂ.gif")));
    this.setTitle("Info");
    this.getContentPane().setLayout(gridBagLayout1);
    panel1.setLayout(gridBagLayout3);
    panel2.setLayout(gridBagLayout2);
    label1.setText("Dgrams - Diagramm-Editor");
    label2.setAlignmentY((float) 0.0);
    label2.setHorizontalAlignment(SwingConstants.LEFT);
    label2.setHorizontalTextPosition(SwingConstants.CENTER);
    label2.setText("Version 1.0");
    label3.setText(copyright);
    insetsPanel3.setLayout(gridBagLayout4);
    insetsPanel3.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 10));
    insetsPanel3.setMaximumSize(new Dimension(50, 50));
    insetsPanel3.setMinimumSize(new Dimension(50, 50));
    insetsPanel3.setPreferredSize(new Dimension(50, 50));
    button1.setText("OK");
    button1.addActionListener(new View_Infodialog_button1_actionAdapter(this));
    panel1.setMaximumSize(new Dimension(80, 50));
    panel1.setMinimumSize(new Dimension(80, 50));
    panel1.setPreferredSize(new Dimension(80, 50));
    imageLabel.setAlignmentX((float) 0.5);
    imageLabel.setMaximumSize(new Dimension(50, 50));
    imageLabel.setMinimumSize(new Dimension(50, 50));
    imageLabel.setPreferredSize(new Dimension(50, 50));
    insetsPanel3.add(label1,    new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 31, 5));
    insetsPanel3.add(label2,            new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 1, 1, 0), 22, -3));
    insetsPanel3.add(label3,         new GridBagConstraints(0, 2, 2, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 1), 36, -1));
    panel1.add(button1,                  new GridBagConstraints(6, 2, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTH, GridBagConstraints.NONE, new Insets(0, 0, 15, 25), 0, 0));
    panel1.add(panel2,                         new GridBagConstraints(0, 0, 1, 3, 0.0, 0.0
            ,GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 57, 0), 0, 121));
    panel2.add(imageLabel,                                                             new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.SOUTHEAST, GridBagConstraints.NONE, new Insets(57, 15, 4, 0), 0, 4));
    panel1.add(insetsPanel3,                                                      new GridBagConstraints(6, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(30, 0, 0, 24), 150, 115));
    this.getContentPane().add(panel1,             new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 24, 0), 182, 115));
    setResizable(false);
  }
  //‹berschrieben, so dass eine Beendigung beim Schlieﬂen des Fensters mˆglich ist.
  protected void processWindowEvent(WindowEvent e) {
    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
      cancel();
    }
    super.processWindowEvent(e);
  }
  //Dialog schlieﬂen
  void cancel() {
    dispose();
  }
  //Dialog bei Schalter-Ereignis schlieﬂen
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == button1) {
      cancel();
    }
  }

  void button1_actionPerformed(ActionEvent e) {
    if (e.getSource() == button1) {
      cancel();
    }
  }
}

class View_Infodialog_button1_actionAdapter implements java.awt.event.ActionListener {
  View_Infodialog adaptee;

  View_Infodialog_button1_actionAdapter(View_Infodialog adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.button1_actionPerformed(e);
  }
}