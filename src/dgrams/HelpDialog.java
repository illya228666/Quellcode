package dgrams;

import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.io.*;
import java.awt.event.*;

/**
 * Dialogfenster zum Anzeigen der Hilfedatei. Die Hilfedatei muss als
 * HTML-Dokument vorliegen.
 */

public class HelpDialog extends JDialog implements HyperlinkListener{
  JPanel panel1 = new JPanel();
  JScrollPane jScrollPane1 = new JScrollPane();
  JEditorPane jEditorPane1 = new JEditorPane();
  JButton jButtonSchliessen = new JButton();
  GridBagLayout gridBagLayout1 = new GridBagLayout();
  View view;

  public HelpDialog(Frame frame, String title, boolean modal) {
    super(frame, title, modal);
    this.view = (View) frame;
    try {
      jbInit();
      pack();
    }
    catch(Exception ex) {
      ex.printStackTrace();
    }
  }

  public HelpDialog() {
    this(null, "", false);
  }
  void jbInit() throws Exception {
    panel1.setLayout(gridBagLayout1);
    jButtonSchliessen.setToolTipText("Schlieﬂt das Hilfe-Fenster");
    jButtonSchliessen.setMnemonic('S');
    jButtonSchliessen.setText("Schlieﬂen");
    jButtonSchliessen.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonSchliessen_actionPerformed(e);
      }
    });
    jEditorPane1.setEditable(false);
    this.addComponentListener(new java.awt.event.ComponentAdapter() {
      public void componentHidden(ComponentEvent e) {
        this_componentHidden(e);
      }
    });
    this.setTitle("");
    getContentPane().add(panel1);
    panel1.add(jScrollPane1, new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(5, 5, 5, 5), 0, 0));
    panel1.add(jButtonSchliessen, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0
            ,GridBagConstraints.SOUTH, GridBagConstraints.NONE, new Insets(5, 5, 5, 5), 0, 0));
    jScrollPane1.getViewport().add(jEditorPane1, null);
    jEditorPane1.addHyperlinkListener(this);

    File helpFile = new File("dgrams_help.html");

    if(!helpFile.exists()){
      JOptionPane.showMessageDialog(
        this,
        "Die Hilfe-Datei konnte nicht gefunden werden:\n"+helpFile.getAbsolutePath(),
        "FEHLER",
        JOptionPane.ERROR_MESSAGE
      );
    }
    else{
      try {
        jEditorPane1.setPage(helpFile.toURL());
      } catch (IOException e) {
        e.printStackTrace(System.err);
      }
    }
  }

  public void hyperlinkUpdate(HyperlinkEvent event) {
    if (event.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
      try {
        jEditorPane1.setPage(event.getURL());
      } catch(Exception e) {
        // Some warning to user
      }
    }
  }

  void jButtonSchliessen_actionPerformed(ActionEvent e) {
    this.hide();
  }

  void this_componentHidden(ComponentEvent e) {
    view.helpdlg_open = false;
  }
}