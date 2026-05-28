package dgrams;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


/**
 * Die Klasse UseCase_Dialog erzeugt ein Dialogfenster, in dem die Zeichen-
 * elemente für ein Anwendungsfall-Diagramm zusammengefaßt sind.
 */
public class UseCase_Dialog extends JDialog
{
  View view;
  private FlowLayout flowLayout1 = new FlowLayout();
  private JPanel jPanel1 = new JPanel();
  private JLabel jLabel1 = new JLabel();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel2 = new JPanel();
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JButton jButtonSystem = new JButton();
  private JButton jButtonActor = new JButton();
  private JButton jButtonUseCase = new JButton();

  public UseCase_Dialog()
  {
  }

  public UseCase_Dialog(Frame f)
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
    this.setTitle("Modellierungsaspekte des Anwendungsfall-Diagramms");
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
    jLabel1.setText("Anwendungsfall-Diagramm");
    jPanel2.setLayout(gridBagLayout2);
    jPanel2.setBackground(UIManager.getColor("TextField.selectionForeground"));
    jPanel2.setMaximumSize(new Dimension(180, 45));
    jButtonSystem.setBackground(SystemColor.activeCaptionText);
    jButtonSystem.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonSystem.setMaximumSize(new Dimension(45, 45));
    jButtonSystem.setMinimumSize(new Dimension(45, 45));
    jButtonSystem.setPreferredSize(new Dimension(45, 45));
    jButtonSystem.setToolTipText("System");
    jButtonSystem.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/systemborder.gif")));
    jButtonSystem.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonSystem_actionPerformed(e);
      }
    });

    jButtonActor.setBackground(Color.white);
    jButtonActor.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonActor.setMaximumSize(new Dimension(45, 45));
    jButtonActor.setMinimumSize(new Dimension(45, 45));
    jButtonActor.setPreferredSize(new Dimension(45, 45));
    jButtonActor.setToolTipText("Akteur");
    jButtonActor.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/akteur.gif")));
    jButtonUseCase.setBackground(Color.white);
    jButtonUseCase.setBorder(BorderFactory.createLineBorder(Color.black));
    jButtonUseCase.setMaximumSize(new Dimension(45, 45));
    jButtonUseCase.setMinimumSize(new Dimension(45, 45));
    jButtonUseCase.setPreferredSize(new Dimension(45, 45));
    jButtonUseCase.setToolTipText("Anwendungsfall");
    jButtonUseCase.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/anwendungsfall.gif")));
    jButtonUseCase.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonUseCase_actionPerformed(e);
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
    jPanel2.add(jButtonSystem,         new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jPanel2.add(jButtonActor,    new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jPanel2.add(jButtonUseCase,     new GridBagConstraints(2, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    this.getContentPane().add(jPanel1, null);
  }

  void this_windowClosing(WindowEvent e)
  {
    this.hide();
    view.ucdlg_open = false;
  }

  void this_componentHidden(ComponentEvent e)
  {
   view.ucdlg_open = false;
  }

  void this_focusLost(FocusEvent e)
  {
    view.ucdlg_open = false;
    this.hide();
  }

  void this_windowDeactivated(WindowEvent e)
  {
    view.ucdlg_open = false;
  }


  void jButtonSystem_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "SystemBorder");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  void jButton6_actionPerformed(ActionEvent e)
  {
    view.dviewer.line = true;
  }

  void jButtonUseCase_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(view.dviewer.diagram, "UseCase");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  void jButtonActor_actionPerformed(ActionEvent e) {
      AddShape as = new AddShape(view.dviewer.diagram, "Actor");
      view.cp.execute(as);
      view.dviewer.repaint();
    }



}