package dgrams;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


/**
 * Die Klasse Package_Dialog erzeugt ein Dialogfenster, in dem die Zeichen-
 * elemente für ein Pakete-Diagramm zusammengefaßt sind.
 */

public class Package_Dialog extends JDialog
{
  View view;
  private FlowLayout flowLayout1 = new FlowLayout();
  private JPanel jPanel1 = new JPanel();
  private JLabel jLabel1 = new JLabel();
  private JScrollPane jScrollPane1 = new JScrollPane();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel2 = new JPanel();
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JButton jButton2 = new JButton();

  public Package_Dialog()
  {
  }

  public Package_Dialog(Frame f)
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
    this.setTitle("Modellierungsaspekte der Pakete");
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
    jLabel1.setText("Pakete");
    jPanel2.setLayout(gridBagLayout2);
    jPanel2.setBackground(UIManager.getColor("TextField.selectionForeground"));
    jButton2.setBackground(SystemColor.activeCaptionText);
    jButton2.setBorder(BorderFactory.createLineBorder(Color.black));
    jButton2.setMaximumSize(new Dimension(45, 45));
    jButton2.setMinimumSize(new Dimension(45, 45));
    jButton2.setPreferredSize(new Dimension(45, 45));
    jButton2.setToolTipText("Paket");
    jButton2.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/pakete.gif")));
    jButton2.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButton2_actionPerformed(e);

      }
    });
    jPanel1.add(jScrollPane1,          new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0
            ,GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(0, 0, 50, 0), 378, 82));
    jPanel1.add(jLabel1,          new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0
            ,GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(2, 107, 5, 85), 239, 6));
    jScrollPane1.getViewport().add(jPanel2, null);
    jPanel2.add(jButton2,       new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    this.getContentPane().add(jPanel1, null);
  }

  void this_windowClosing(WindowEvent e)
  {
    this.hide();
    view.pdlg_open = false;
  }

  void this_componentHidden(ComponentEvent e)
  {
   view.pdlg_open = false;
  }

  void this_focusLost(FocusEvent e)
  {
    view.pdlg_open = false;
    this.hide();
  }

  void this_windowDeactivated(WindowEvent e)
  {
    view.pdlg_open = false;
  }


  void jButton2_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(view.dviewer.diagram, "Package");
    view.cp.execute(as);
    view.dviewer.repaint();
  }

  void jButton6_actionPerformed(ActionEvent e)
  {
    view.dviewer.line = true;
  }




}