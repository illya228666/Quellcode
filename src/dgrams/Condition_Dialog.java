package dgrams;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


/**
 * Dialogfenster für Zustandsdiagramme. Umfasst alle Symbole, die für ein
 * Zustandsdiagramm gezeichnet werden können.
 */

public class Condition_Dialog extends JDialog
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
  private JButton jButtonCondition = new JButton();
  JButton jButtonStart = new JButton();
  JButton jButtonEnd = new JButton();
  JButton jButtonSub = new JButton();

  public Condition_Dialog()
  {
  }

  public Condition_Dialog(Frame f)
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
    this.setTitle("Modellierungsaspekte des Zustands-Diagramms");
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
    jLabel1.setText("Zustands-Diagramm");
    jPanel2.setLayout(gridBagLayout2);
    jPanel2.setBackground(UIManager.getColor("TextField.selectionForeground"));
    jButtonCondition.setBackground(Color.white);
    jButtonCondition.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonCondition.setMaximumSize(new Dimension(45, 45));
    jButtonCondition.setMinimumSize(new Dimension(45, 45));
    jButtonCondition.setPreferredSize(new Dimension(45, 45));
    jButtonCondition.setToolTipText("Zustand");
    jButtonCondition.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/attribut.gif")));
    jButtonCondition.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonCondition_actionPerformed(e);
      }
    });
    jButtonStart.setBackground(Color.white);
    jButtonStart.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonStart.setMaximumSize(new Dimension(45, 45));
    jButtonStart.setMinimumSize(new Dimension(45, 45));
    jButtonStart.setPreferredSize(new Dimension(45, 45));
    jButtonStart.setToolTipText("Startzustand");
    jButtonStart.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/start.gif")));
    jButtonStart.setText("");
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
    jButtonEnd.setText("");
    jButtonEnd.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonEnd_actionPerformed(e);
      }
    });
    jButtonSub.setBackground(Color.white);
    jButtonSub.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonSub.setMaximumSize(new Dimension(45, 45));
    jButtonSub.setMinimumSize(new Dimension(45, 45));
    jButtonSub.setPreferredSize(new Dimension(45, 45));
    jButtonSub.setToolTipText("Unterzustand");
    jButtonSub.setText("");
    jButtonSub.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/subcondition.gif")));
    jButtonSub.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonSub_actionPerformed(e);
      }
    });
    jPanel1.add(jLabel1,                       new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 72, 7, 0), 239, 6));
    jPanel1.add(jScrollPane1,          new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(0, 0, 50, 0), 378, 82));
    jScrollPane1.getViewport().add(jPanel2, null);
    jPanel2.add(jButtonCondition,     new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 3, 3));
    jPanel2.add(jButtonStart,      new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 3, 3));
    jPanel2.add(jButtonEnd,   new GridBagConstraints(3, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 3, 3));
    jPanel2.add(jButtonSub,   new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 3));
    this.getContentPane().add(jPanel1, null);
  }

  void this_windowClosing(WindowEvent e)
  {
    this.hide();
    view.condlg_open = false;
  }

  void this_componentHidden(ComponentEvent e)
  {
    view.condlg_open = false;
  }

  void this_focusLost(FocusEvent e)
  {
    view.condlg_open = false;
    this.hide();
  }

  void this_windowDeactivated(WindowEvent e)
  {
    view.condlg_open = false;
  }


  /**
   * Zeichnen eines Zustands
   * @param e
   */
  void jButtonCondition_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Condition");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  /**
   * Zeichnen eines Startzustands
   * @param e
   */
  void jButtonStart_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(view.dviewer.diagram, "Start");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  /**
   * Zeichnen eines Endzustands
   * @param e
   */
  void jButtonEnd_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(view.dviewer.diagram, "End");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  /**
   * Zeichnen eines Unterzustands
   * @param e
   */
  void jButtonSub_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "SubCondition");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

}