package dgrams;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

/**
 * Dialogfenster für Aktivitätsdiagramme. Umfasst alle möglichen
 * Symbole, die gezeichnet werden können.
 */

public class Activity_Dialog extends JDialog
{
  View view;
  Font font;
  private FlowLayout flowLayout1 = new FlowLayout();
  private JPanel jPanel1 = new JPanel();
  private JLabel jLabel1 = new JLabel();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel2 = new JPanel();
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JButton jButtonActivity = new JButton();
  private JButton jButtonStart = new JButton();
  private JButton jButtonEnd = new JButton();
  private JButton jButtonTransition = new JButton();
  JButton jButtonDecision = new JButton();
  private JButton jButtonSending = new JButton();
  private JButton jButtonReceive = new JButton();

  public Activity_Dialog()
  {
  }

  public Activity_Dialog(Frame f)
  {
    this.view = (View) f;
    this.font = view.getFont();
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
    this.setTitle("Modellierungsaspekte des Aktivitäts-Diagramms");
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
    jLabel1.setText("Aktivitäts-Diagramm");
    jPanel2.setLayout(gridBagLayout2);
    jPanel2.setBackground(UIManager.getColor("TextField.selectionForeground"));
    jButtonActivity.setBackground(Color.white);
    jButtonActivity.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonActivity.setMaximumSize(new Dimension(45, 45));
    jButtonActivity.setMinimumSize(new Dimension(45, 45));
    jButtonActivity.setPreferredSize(new Dimension(45, 45));
    jButtonActivity.setToolTipText("Aktivität");
    jButtonActivity.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/attribut.gif")));
    jButtonActivity.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonActivity_actionPerformed(e);

      }
    });
    jButtonStart.setBackground(Color.white);
    jButtonStart.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonStart.setMaximumSize(new Dimension(45, 45));
    jButtonStart.setMinimumSize(new Dimension(45, 45));
    jButtonStart.setPreferredSize(new Dimension(45, 45));
    jButtonStart.setToolTipText("Startzustand");
    jButtonStart.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/start.gif")));
    jButtonStart.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonStart_actionPerformed(e);
      }
    });
    jButtonEnd.setBackground(Color.white);
    jButtonEnd.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonEnd.setMaximumSize(new Dimension(45, 45));
    jButtonEnd.setMinimumSize(new Dimension(45, 45));
    jButtonEnd.setPreferredSize(new Dimension(45, 45));
    jButtonEnd.setToolTipText("Endzustand");
    jButtonEnd.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/end.gif")));
    jButtonEnd.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonEnd_actionPerformed(e);
      }
    });
    jButtonTransition.setBackground(Color.white);
    jButtonTransition.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonTransition.setMaximumSize(new Dimension(45, 45));
    jButtonTransition.setMinimumSize(new Dimension(45, 45));
    jButtonTransition.setPreferredSize(new Dimension(45, 45));
    jButtonTransition.setToolTipText("Splitting/Synchronisation");
    jButtonTransition.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/transition.gif")));
    jButtonTransition.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonTransition_actionPerformed(e);
      }
    });
    jButtonDecision.setBackground(Color.white);
    jButtonDecision.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonDecision.setMaximumSize(new Dimension(45, 45));
    jButtonDecision.setMinimumSize(new Dimension(45, 45));
    jButtonDecision.setPreferredSize(new Dimension(45, 45));
    jButtonDecision.setToolTipText("Entscheidung");
    jButtonDecision.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/beziehung.gif")));
    jButtonDecision.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonDecision_actionPerformed(e);
      }
    });
    jButtonSending.setBackground(Color.white);
    jButtonSending.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonSending.setMaximumSize(new Dimension(45, 45));
    jButtonSending.setMinimumSize(new Dimension(45, 45));
    jButtonSending.setPreferredSize(new Dimension(45, 45));
    jButtonSending.setToolTipText("senden");
    jButtonSending.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/send.gif")));
    jButtonSending.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonSending_actionPerformed(e);
      }
    });
    jButtonReceive.setBackground(Color.white);
    jButtonReceive.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonReceive.setMaximumSize(new Dimension(45, 45));
    jButtonReceive.setMinimumSize(new Dimension(45, 45));
    jButtonReceive.setPreferredSize(new Dimension(45, 45));
    jButtonReceive.setToolTipText("empfangen");
    jButtonReceive.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/receive.gif")));
    jButtonReceive.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonReceive_actionPerformed(e);
      }
    });
    jPanel1.add(jLabel1,                       new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 72, 7, 0), 239, 6));
    jPanel1.add(jScrollPane1,          new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(0, 0, 50, 0), 378, 82));
    jScrollPane1.getViewport().add(jPanel2, null);
    jPanel2.add(jButtonActivity,                                                                        new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 5, 3));
    jPanel2.add(jButtonStart,             new GridBagConstraints(1, 0, 1, 3, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 5, 3));
    jPanel2.add(jButtonEnd,             new GridBagConstraints(2, 0, 1, 4, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 5, 3));
    jPanel2.add(jButtonDecision,      new GridBagConstraints(4, 0, 1, 3, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 5, 3));
    jPanel2.add(jButtonTransition,     new GridBagConstraints(3, 0, 1, 4, 0.0, 0.0
            ,GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 5, 3));
    jPanel2.add(jButtonSending,      new GridBagConstraints(0, 1, 1, 2, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 5, 3));
    jPanel2.add(jButtonReceive,    new GridBagConstraints(1, 2, 1, 3, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 5, 4));
    this.getContentPane().add(jPanel1, null);
  }

  void this_windowClosing(WindowEvent e)
  {
    this.hide();
    view.adlg_open = false;
  }

  void this_componentHidden(ComponentEvent e)
  {
    view.adlg_open = false;
  }

  void this_focusLost(FocusEvent e)
  {
    view.adlg_open = false;
    this.hide();
  }

  void this_windowDeactivated(WindowEvent e)
  {
    view.adlg_open = false;
  }

  /**
   * Zeichnen eines Startzustandes
   * @param e
   */
  void jButtonStart_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(view.dviewer.diagram, "Start");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


    /**
     * Zeichnen einer Aktivität
     * @param e
     */
  void jButtonActivity_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Activity");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


    /**
     * Zeichnen eines Endzustandes
     * @param e
     */
  void jButtonEnd_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "End");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


  /**
   * Zeichnen eines Synchronisationsbalkens
   * @param e
   */

  void jButtonTransition_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Transition");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


    /**
     * Zeichnen einer Entscheidung
     * @param e
     */
  void jButtonDecision_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Decision");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


    /**
     * Zeichnen eines Senden-Symbols
     * @param e
     */

  void jButtonSending_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Sending");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


    /**
     * Zeichnen eines Empfangen-Symbols
     * @param e
     */

  void jButtonReceive_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Receiving");
    view.cp.execute(as);
    view.dviewer.repaint();
  }



}