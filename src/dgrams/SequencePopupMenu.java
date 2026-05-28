package dgrams;

import javax.swing.*;
import java.awt.event.*;

/**
 * Die Klasse SequencePopupMenu erzeugt ein Kontextmenü für ein
 * ControlFocus-Objekt
 */

public class SequencePopupMenu extends JPopupMenu
{
  Diagram diagram;
  View view;
  JMenuItem jMenuItemEnd = new JMenuItem();
  JMenuItem jMenuItemhorizontal = new JMenuItem();
  private JMenuItem jMenuItemVor = new JMenuItem();

  public SequencePopupMenu(View view)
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

    jMenuItemEnd.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemEnd_actionPerformed(e);
      }
    });
    jMenuItemEnd.setText("Ende des Lebenszyklus");
    //jMenuItemEnd.addActionListener(new ActionListener(this));
    jMenuItemhorizontal.setText("vertikale/horizontale Ausrichtung");
    jMenuItemhorizontal.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemhorizontal_actionPerformed(e);
      }
    });
    jMenuItemVor.setText("in den Vordergrund");
    jMenuItemVor.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemVor_actionPerformed(e);
      }
    });
    this.add(jMenuItemVor);
    this.add(jMenuItemhorizontal);
    this.add(jMenuItemEnd);
  }


  void jMenuItemEnd_actionPerformed(ActionEvent e)
  {
    ControlFocus cf = (ControlFocus)diagram.selection;
    if(cf.getEnd())
      cf.setEnd(false);
    else
      cf.setEnd(true);
    diagram.repaint();
  }

  void jMenuItemhorizontal_actionPerformed(ActionEvent e)
  {
    ControlFocus cf = (ControlFocus)diagram.selection;
    if(cf.getVertical())
      cf.setVertical(false);
    else
      cf.setVertical(true);
    diagram.repaint();

  }

  void jMenuItemVor_actionPerformed(ActionEvent e)
  {
    if(diagram.selection != null)
    {
      Shape shape = diagram.selection;
      diagram.removeShape(shape);
      diagram.addShape(shape);
      diagram.repaint();
    }
  }

}

class ActionListener implements java.awt.event.ActionListener {
  SequencePopupMenu adaptee;

  ActionListener(SequencePopupMenu adaptee) {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) {
    adaptee.jMenuItemEnd_actionPerformed(e);
  }
}
