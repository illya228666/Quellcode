package dgrams;

import javax.swing.*;
import java.awt.event.*;


/**
 * Die Klasse ClassPopupMenu erzeugt ein Kontextmenü für ein Klassen-Objekt
 */

public class ClassPopupMenu extends JPopupMenu

{
  Diagram diagram;
  View view;
  ClassPropertyDialog cpdlg;
  boolean cpdlg_open = false;
  private JMenuItem jMenuItemMethod = new JMenuItem();
  private JMenuItem jMenuItemAttribute = new JMenuItem();
  private JMenuItem jMenuItemProperties = new JMenuItem();


  public ClassPopupMenu(View view)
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
    jMenuItemAttribute.setText("Attribute bearbeiten...");
    jMenuItemAttribute.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemAttribute_actionPerformed(e);
      }
    });
    jMenuItemProperties.setText("weitere Eigenschaften...");
    jMenuItemProperties.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemProperties_actionPerformed(e);
      }
    });
    this.add(jMenuItemMethod);
    this.add(jMenuItemAttribute);
    this.add(jMenuItemProperties);
    this.setVisible(true);

  }

  /**
   * Aufruf des Dialogfensters zur Eingabe von Methoden
   * @param e
   */
  void jMenuItemMethod_actionPerformed(ActionEvent e)
  {
    if(cpdlg == null)
    {
      cpdlg = new ClassPropertyDialog(view, this);
      cpdlg.setLocation(600, 400);
      cpdlg.checkClass("method");
      cpdlg.show();
      cpdlg_open = true;
    }
    else if(!cpdlg_open)
    {
      cpdlg.show();
      cpdlg_open = true;
    }

  }


    /**
     * Aufruf des Dialogfensters zur Eingabe von Attributen
     * @param e
     */
  void jMenuItemAttribute_actionPerformed(ActionEvent e)
  {
    if(cpdlg == null)
    {
      cpdlg = new ClassPropertyDialog(view, this);
      cpdlg.setLocation(600, 400);
      cpdlg.checkClass("attribute");
      cpdlg.show();
      cpdlg_open = true;
    }
    else if(!cpdlg_open)
    {
      cpdlg.show();
      cpdlg_open = true;
    }
  }



    /**
     * Aufruf des Dialogfensters zur Eingabe von sonstigen Eigenschaften
     * @param e
     */
  void jMenuItemProperties_actionPerformed(ActionEvent e)
  {
    if(cpdlg == null)
    {
      cpdlg = new ClassPropertyDialog(view, this);
      cpdlg.setLocation(600, 400);
      cpdlg.checkClass("property");
      cpdlg.show();
      cpdlg_open = true;
    }
    else if(!cpdlg_open)
    {
      cpdlg.show();
      cpdlg_open = true;
    }
  }

}
