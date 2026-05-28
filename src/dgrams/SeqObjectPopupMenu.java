package dgrams;

import javax.swing.*;
import java.awt.event.*;


/**
 * <p>Überschrift: Dgrams - Editor zur eER-/UML-Modellierung</p>
 * <p>Beschreibung: Modellierungswerkzeuge für eER- und UML-Diagramme</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Organisation: </p>
 * @author Anika Otten
 * @version 1.0
 */

public class SeqObjectPopupMenu extends JPopupMenu
  //**************************************************************************
  // Die Klasse SeqObjectPopupMenu erzeugt ein Kontextmenü für ein
  // SeqObject-Objekt
  //**************************************************************************
{
  Diagram diagram;
  View view;
  private JMenuItem jMenuItemFeatures = new JMenuItem();
  SeqPropertyDialog spd;
  boolean spd_open = false;

  public SeqObjectPopupMenu(View view)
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

    //jMenuItemEnd.addActionListener(new ActionListener(this));
    jMenuItemFeatures.setText("Merkmale");
    jMenuItemFeatures.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemFeatures_actionPerformed(e);
      }
    });
    this.add(jMenuItemFeatures);
  }


  void jMenuItemFeatures_actionPerformed(ActionEvent e)
  {
    if(spd == null)
       {
         spd = new SeqPropertyDialog(view, this);
         spd.setLocation(600, 400);
         spd.show();
         spd_open = true;
       }
       else if(!spd_open)
       {
         spd.show();
         spd_open = true;
    }
  }

}

