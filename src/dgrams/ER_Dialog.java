package dgrams;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

/**
 * Dialogfenster für (E)ER-Modelle. Umfasst alle Symbole sowohl für
 * ER-Modelle als auch für dessen Erweiterung.
 */

public class ER_Dialog extends JDialog
{
  View view;
  Font font;
  private FlowLayout flowLayout1 = new FlowLayout();
  private JPanel jPanel1 = new JPanel();
  private JLabel jLabel1 = new JLabel();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel2 = new JPanel();
  private JButton jButton1 = new JButton();
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JButton jButton2 = new JButton();
  private JButton jButton3 = new JButton();
  private JButton jButton4 = new JButton();
  private JButton jButton5 = new JButton();

  public ER_Dialog()
  {
  }

  public ER_Dialog(Frame f)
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
    this.setTitle("Modellierungsaspekte des ER-/eER-Modells");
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
    jLabel1.setText("Entity-Relationship-Modell");
    jPanel2.setLayout(gridBagLayout2);
    jPanel2.setBackground(UIManager.getColor("TextField.selectionForeground"));
    jButton1.setBackground(Color.white);
    jButton1.setBorder(BorderFactory.createLineBorder(Color.black));
    jButton1.setMaximumSize(new Dimension(45, 45));
    jButton1.setMinimumSize(new Dimension(45, 45));
    jButton1.setPreferredSize(new Dimension(45, 45));
    jButton1.setToolTipText("Attribut");
    jButton1.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/attribut.gif")));
    jButton1.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton1_actionPerformed(e);

      }
    });
    jButton2.setBackground(Color.white);
    jButton2.setBorder(BorderFactory.createLineBorder(Color.black));
    jButton2.setMaximumSize(new Dimension(45, 45));
    jButton2.setMinimumSize(new Dimension(45, 45));
    jButton2.setPreferredSize(new Dimension(45, 45));
    jButton2.setToolTipText("Entity");
    jButton2.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/entity.gif")));
    jButton2.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButton2_actionPerformed(e);

      }
    });
    jButton3.setBackground(Color.white);
    jButton3.setBorder(BorderFactory.createLineBorder(Color.black));
    jButton3.setMaximumSize(new Dimension(45, 45));
    jButton3.setMinimumSize(new Dimension(45, 45));
    jButton3.setPreferredSize(new Dimension(45, 45));
    jButton3.setToolTipText("Beziehung");
    jButton3.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/beziehung.gif")));
    jButton3.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButton3_actionPerformed(e);
      }
    });
    jButton4.setBackground(Color.white);
    jButton4.setBorder(BorderFactory.createLineBorder(Color.black));
    jButton4.setMaximumSize(new Dimension(45, 45));
    jButton4.setMinimumSize(new Dimension(45, 45));
    jButton4.setPreferredSize(new Dimension(45, 45));
    jButton4.setToolTipText("Partitionierung");
    jButton4.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/partitionierung.gif")));
    jButton4.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton4_actionPerformed(e);
      }
    });
    jButton5.setBackground(Color.white);
    jButton5.setBorder(BorderFactory.createLineBorder(Color.black));
    jButton5.setMaximumSize(new Dimension(45, 45));
    jButton5.setMinimumSize(new Dimension(45, 45));
    jButton5.setPreferredSize(new Dimension(45, 45));
    jButton5.setToolTipText("Generalisierung/Spezialisierung");
    jButton5.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/generalisierung.gif")));
    jButton5.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton5_actionPerformed(e);
      }
    });
    jPanel1.add(jLabel1,                       new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 72, 7, 0), 239, 6));
    jPanel1.add(jScrollPane1,          new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(0, 0, 50, 0), 378, 82));
    jScrollPane1.getViewport().add(jPanel2, null);
    jPanel2.add(jButton2,                                                                   new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 3));
    jPanel2.add(jButton3,        new GridBagConstraints(2, 0, 1, 2, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 1, 3));
    jPanel2.add(jButton4,        new GridBagConstraints(3, 0, 1, 2, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 2, 3));
    jPanel2.add(jButton1,        new GridBagConstraints(1, 0, 1, 2, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, -3, 0, 0), 2, 3));
    jPanel2.add(jButton5,        new GridBagConstraints(4, 0, 1, 2, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 2, 3));
    this.getContentPane().add(jPanel1, null);
  }

  void this_windowClosing(WindowEvent e)
  {
    this.hide();
    view.erdlg_open = false;
  }

  void this_componentHidden(ComponentEvent e)
  {
    view.erdlg_open = false;
  }

  void this_focusLost(FocusEvent e)
  {
    view.erdlg_open = false;
    this.hide();
  }

  void this_windowDeactivated(WindowEvent e)
  {
    view.erdlg_open = false;
  }

  /**
   * Hinzufügen einer Beziehung
   * @param e
   */
  void jButton3_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(view.dviewer.diagram, "Relation");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  /**
   * Hinzufügen einer Entität
   * @param e
   */
  void jButton2_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Entity");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

    /**
     * Hinzufügen eines Attributs
     * @param e
     */
  void jButton1_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Attribute");
    view.cp.execute(as);
    view.dviewer.repaint();
  }



    /**
     * Hinzufügen einer Partition
     * @param e
     */

  void jButton4_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Partition");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


    /**
     * Hinzufügen einer Generalisierung
     * @param e
     */

  void jButton5_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Generalization");
    view.cp.execute(as);
    view.dviewer.repaint();
  }



}