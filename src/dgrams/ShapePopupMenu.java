package dgrams;

import javax.swing.*;
import java.awt.event.*;



/**
 * Die Klasse ShapePopupMenu erzeugt ein Kontextmenü für ein Shape-Objekt
 */

public class ShapePopupMenu extends JPopupMenu
{
  Diagram diagram;
  View view;
  private JMenuItem jMenuItemPrimary = new JMenuItem();
  JMenuItem jMenuItemSet = new JMenuItem();

  public ShapePopupMenu(View view)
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
    jMenuItemPrimary.setText("Primärschlüssel");

    jMenuItemPrimary.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemPrimary_actionPerformed(e);
      }
    });
    jMenuItemSet.setText("SET");
    jMenuItemSet.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemSet_actionPerformed(e);
      }
    });
    this.add(jMenuItemSet);
    this.add(jMenuItemPrimary);
  }

  void jMenuItemPrimary_actionPerformed(ActionEvent e)
  {
    try{
      if(diagram.selection != null && diagram.selection.getClass().equals(Class.forName("dgrams.Attribute")))
      {
        if(!diagram.selection.getPrimary() && !diagram.selection.getTitle().equals(""))
          {
            diagram.selection.setPrimary(true);
          }
          else
          {
            diagram.selection.setPrimary(false);
          }
      }
      else
      {
        view.showMsg("Kein Attribut ausgewählt",
                     "Bitte wählen Sie ein Attribut aus, um den Primärschlüssel zu setzen.");
      }
      diagram.repaint();
    }catch(ClassNotFoundException cnfe)
    {
      cnfe.printStackTrace();
    }
  }

  void jMenuItemSet_actionPerformed(ActionEvent e) {
    diagram.selection.set = !diagram.selection.set;
    //diagram.selection.setSize(diagram.selection.getSize().x + 15,
    //                          diagram.selection.getSize().y);
    diagram.repaint();
  }

}
