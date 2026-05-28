package dgrams;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


/**
 * Die Klasse Collaboration_Dialog erzeugt ein Dialogfenster, in dem die
 * Zeichenelemente für ein Kollaborations-Diagramm zusammengefaßt sind.
 */

public class Collaboration_Dialog extends JDialog

{
  View view;
  private FlowLayout flowLayout1 = new FlowLayout();
  private JPanel jPanel1 = new JPanel();
  private JLabel jLabel1 = new JLabel();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel2 = new JPanel();
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JButton jButtonActor = new JButton();
  private JButton jButtonObject = new JButton();

  public Collaboration_Dialog()
  {
  }

  public Collaboration_Dialog(Frame f)
  {
    this.view = (View) f;
    try
    {
      jbInit();
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
  }
  private void jbInit() throws Exception
  {
    this.setResizable(false);
    this.setTitle("Modellierungsaspekte des Kollaborations-Diagramms");
    this.getContentPane().setLayout(flowLayout1);
    this.setSize(new Dimension(280, 180));
    this.addFocusListener(new java.awt.event.FocusAdapter()
    {
      public void focusLost(FocusEvent e)
      {
        this_focusLost(e);
      }
    });
    this.addComponentListener(new java.awt.event.ComponentAdapter()
    {
      public void componentHidden(ComponentEvent e)
      {
        this_componentHidden(e);
      }
    });
    this.addWindowListener(new java.awt.event.WindowAdapter()
    {
      public void windowClosing(WindowEvent e)
      {
        this_windowClosing(e);
      }
      public void windowDeactivated(WindowEvent e)
      {
        this_windowDeactivated(e);
      }
    });
    jPanel1.setMaximumSize(new Dimension(250, 180));
    jPanel1.setMinimumSize(new Dimension(250, 180));
    jPanel1.setPreferredSize(new Dimension(250, 180));
    jPanel1.setLayout(gridBagLayout1);
    jLabel1.setText("Kollaborations-Diagramm");
    jPanel2.setLayout(gridBagLayout2);
    jPanel2.setBackground(UIManager.getColor("TextField.selectionForeground"));
    jPanel2.setMaximumSize(new Dimension(180, 45));
    jButtonActor.setBackground(Color.white);
    jButtonActor.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonActor.setMaximumSize(new Dimension(45, 45));
    jButtonActor.setMinimumSize(new Dimension(45, 45));
    jButtonActor.setPreferredSize(new Dimension(45, 45));
    jButtonActor.setToolTipText("Akteur");
    jButtonActor.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/akteur.gif")));
    jButtonObject.setBackground(Color.white);
    jButtonObject.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonObject.setMaximumSize(new Dimension(45, 45));
    jButtonObject.setMinimumSize(new Dimension(45, 45));
    jButtonObject.setPreferredSize(new Dimension(45, 45));
    jButtonObject.setToolTipText("Objekt");
    jButtonObject.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/entity.gif")));
    jButtonObject.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonObject_actionPerformed(e);
      }
    });
    jButtonActor.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonActor_actionPerformed(e);
      }
    });

    jPanel1.add(jScrollPane1,          new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(0, 0, 50, 0), 378, 82));
    jPanel1.add(jLabel1,            new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(3, 62, 4, 36), 239, 6));
    jScrollPane1.getViewport().add(jPanel2, null);
    jPanel2.add(jButtonActor,    new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jPanel2.add(jButtonObject,     new GridBagConstraints(2, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    this.getContentPane().add(jPanel1, null);
  }

  void this_windowClosing(WindowEvent e)
  {
    this.hide();
    view.codlg_open = false;
  }

  void this_componentHidden(ComponentEvent e)
  {
   view.codlg_open = false;
  }

  void this_focusLost(FocusEvent e)
  {
    view.codlg_open = false;
    this.hide();
  }

  void this_windowDeactivated(WindowEvent e)
  {
    view.codlg_open = false;
  }


  /**
   * Zeichnen eines Objektes
   * @param e
   */
  void jButtonObject_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(view.dviewer.diagram, "SeqObject");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  /**
   * Zeichnen eines Akteurs
   * @param e
   */
  void jButtonActor_actionPerformed(ActionEvent e) {
      AddShape as = new AddShape(view.dviewer.diagram, "Actor");
      view.cp.execute(as);
      view.dviewer.repaint();
    }



}