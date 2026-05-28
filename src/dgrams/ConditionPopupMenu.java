package dgrams;

import javax.swing.*;
import java.awt.event.*;


/**
 * Die Klasse ConditionPopupMenu erzeugt ein Kontextmenü für einen Zustand
 */

public class ConditionPopupMenu extends JPopupMenu

{
  Diagram diagram;
  View view;
  ConditionPropertyDialog conpdlg;
  boolean conpdlg_open = false;
  private JMenuItem jMenuItemMethod = new JMenuItem();
  private JMenuItem jMenuItemAttribute = new JMenuItem();


  public ConditionPopupMenu(View view)
  {
    this.diagram = view.dviewer.diagram;
    this.view = view;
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
    jMenuItemMethod.setText("Methoden bearbeiten...");
    jMenuItemMethod.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemMethod_actionPerformed(e);
      }
    });
    if(diagram.selection.getClass().getName().equals("dgrams.Package"))
    {
      jMenuItemMethod.setEnabled(false);
    }
    jMenuItemAttribute.setText("Attribute bearbeiten...");
    jMenuItemAttribute.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemAttribute_actionPerformed(e);
      }
    });
    this.add(jMenuItemMethod);
    this.add(jMenuItemAttribute);
    this.setVisible(true);

  }

  void jMenuItemMethod_actionPerformed(ActionEvent e)
  {
    if(conpdlg == null)
    {
      conpdlg = new ConditionPropertyDialog(view, this);
      conpdlg.setLocation(600, 400);
      conpdlg.checkClass("method");
      conpdlg.show();
      conpdlg_open = true;
    }
    else if(!conpdlg_open)
    {
      conpdlg.show();
      conpdlg_open = true;
    }

  }

  void jMenuItemAttribute_actionPerformed(ActionEvent e)
  {
    if(conpdlg == null)
    {
      conpdlg = new ConditionPropertyDialog(view, this);
      conpdlg.setLocation(600, 400);
      conpdlg.checkClass("attribute");
      conpdlg.show();
      conpdlg_open = true;
    }
    else if(!conpdlg_open)
    {
      conpdlg.show();
      conpdlg_open = true;
    }
  }
}
