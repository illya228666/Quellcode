package dgrams;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;



/**
 * Dialogfenster für Klassendiagramm. Umfasst alle Symbole, die für ein
 * Klassendiagramm gezeichnet werden können.
 */

public class Class_Dialog extends JDialog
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
  private JButton jButtonClass = new JButton();
  JButton jButtonMore = new JButton();

  public Class_Dialog()
  {
  }

  public Class_Dialog(Frame f)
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
    this.setTitle("Modellierungsaspekte des Klassen-Diagramms");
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
    jLabel1.setText("Klassen-Diagramm");
    jPanel2.setLayout(gridBagLayout2);
    jPanel2.setBackground(UIManager.getColor("TextField.selectionForeground"));
    jButtonClass.setBackground(Color.white);
    jButtonClass.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonClass.setMaximumSize(new Dimension(45, 45));
    jButtonClass.setMinimumSize(new Dimension(45, 45));
    jButtonClass.setPreferredSize(new Dimension(45, 45));
    jButtonClass.setToolTipText("Klasse");
    jButtonClass.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/klassen.gif")));
    jButtonClass.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonClass_actionPerformed(e);

      }
    });
    jButtonMore.setBackground(Color.white);
    jButtonMore.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonMore.setMaximumSize(new Dimension(45, 45));
    jButtonMore.setMinimumSize(new Dimension(45, 45));
    jButtonMore.setPreferredSize(new Dimension(45, 45));
    jButtonMore.setToolTipText("mehrgliedrige Assoziation");
    jButtonMore.setText("");
    jButtonMore.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/beziehung.gif")));
    jButtonMore.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonMore_actionPerformed(e);
      }
    });
    jPanel1.add(jLabel1,                       new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 72, 7, 0), 239, 6));
    jPanel1.add(jScrollPane1,          new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(0, 0, 50, 0), 378, 82));
    jScrollPane1.getViewport().add(jPanel2, null);
    jPanel2.add(jButtonClass,                                                                    new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 3));
    jPanel2.add(jButtonMore,    new GridBagConstraints(1, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 3, 3));
    this.getContentPane().add(jPanel1, null);
  }

  void this_windowClosing(WindowEvent e)
  {
    this.hide();
    view.cdlg_open = false;
  }

  void this_componentHidden(ComponentEvent e)
  {
    view.cdlg_open = false;
  }

  void this_focusLost(FocusEvent e)
  {
    view.cdlg_open = false;
    this.hide();
  }

  void this_windowDeactivated(WindowEvent e)
  {
    view.cdlg_open = false;
  }



  void jButtonClass_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "ClassObject");
    view.cp.execute(as);
    view.dviewer.repaint();
  }


  void jButton7_actionPerformed(ActionEvent e)
  {
    view.dviewer.line = true;
  }

  void jButtonMore_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Decision");
    view.cp.execute(as);
    view.dviewer.repaint();
  }






}