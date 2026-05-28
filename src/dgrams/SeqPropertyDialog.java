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
 * <p>Überschrift: Dgrams - Editor zur eER-/UML-Modellierung</p>
 * <p>Beschreibung: Modellierungswerkzeuge für eER- und UML-Diagramme</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Organisation: </p>
 * @author Anika Otten
 * @version 1.0
 */

public class SeqPropertyDialog extends JDialog {

  String object_title;
  View view;
  Font font;


  private Border border1;
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  SeqObjectPopupMenu spm;
  private JTextField jTextFieldBezeichnung3 = new JTextField();
  private JTextField jTextFieldBezeichnung4 = new JTextField();
  private JPanel jPanel1 = new JPanel();
  private TitledBorder titledBorder1;
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private GridBagLayout gridBagLayout3 = new GridBagLayout();
  private JButton jButtonOK = new JButton();
  private JButton jButtonCancel = new JButton();
  private JTextField jTextFieldFeature = new JTextField();

  public SeqPropertyDialog(Frame frame, SeqObjectPopupMenu spm) {
    super(frame);
    view = (View)frame;
    object_title = "";
    this.spm = spm;
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public SeqPropertyDialog()
  {
  }

  private void jbInit() throws Exception {
    this.setTitle("Merkmale");
    titledBorder1 = new TitledBorder(BorderFactory.createEtchedBorder(
        Color.white,new Color(148, 145, 140)),"Merkmale eintragen");
    this.setSize(new Dimension(130, 100));
    this.getContentPane().setLayout(gridBagLayout3);
    this.addWindowListener(new java.awt.event.WindowAdapter() {
      public void windowDeactivated(WindowEvent e) {
        this_windowDeactivated(e);
      }
    });
      jTextFieldBezeichnung3.setMinimumSize(new Dimension(60, 21));
    jTextFieldBezeichnung3.setPreferredSize(new Dimension(60, 21));
    jTextFieldBezeichnung4.setMinimumSize(new Dimension(60, 21));
    jTextFieldBezeichnung4.setPreferredSize(new Dimension(60, 21));
    jPanel1.setBorder(titledBorder1);
    jPanel1.setMinimumSize(new Dimension(120, 49));
    jPanel1.setPreferredSize(new Dimension(120, 49));
    jPanel1.setLayout(gridBagLayout1);
    jButtonOK.setText("OK");
    jButtonOK.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonOK_actionPerformed(e);
      }
    });
    jButtonCancel.setText("Abbrechen");
    jButtonCancel.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonCancel_actionPerformed(e);
      }
    });
    this.jTextFieldFeature.setText(((SeqObject)view.dviewer.diagram.selection).getFeatures());

    this.getContentPane().add(jPanel1,                       new GridBagConstraints(0, 0, 2, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.HORIZONTAL, new Insets(5, 0, 12, 0), 130, 72));
    jPanel1.add(jTextFieldFeature,    new GridBagConstraints(0, 0, 4, 1, 0.0, 0.0
            ,GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 154, 0));
    this.getContentPane().add(jButtonOK,     new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(5, 0, 5, 0), 0, 0));
    this.getContentPane().add(jButtonCancel,     new GridBagConstraints(1, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(5, 0, 5, 0), 0, 0));


  }

  void view_windowClosing(WindowEvent e) {
    this.hide();
    this.spm.spd_open = false;
  }

  void view_componentHidden(ComponentEvent e) {
    this.spm.spd_open = false;
  }

  void this_focusLost(FocusEvent e) {
    this.hide();
    this.spm.spd_open = false;
  }



  void this_windowDeactivated(WindowEvent e) {
    this.spm.spd_open = false;
  }

  void jButtonOK_actionPerformed(ActionEvent e)
  {
    ((SeqObject)view.dviewer.diagram.selection).setFeatures(this.jTextFieldFeature.getText());
    view.dviewer.diagram.repaint();
    this.hide();
  }

  void jButtonCancel_actionPerformed(ActionEvent e)
  {
    this.hide();
  }



}
