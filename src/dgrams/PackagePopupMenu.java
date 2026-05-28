package dgrams;

import javax.swing.*;
import java.awt.event.*;





/**
 * Die Klasse PackagePopupMenu erzeugt ein Kontextmenü für ein Paket
 */

public class PackagePopupMenu extends JPopupMenu
{
  Diagram diagram;
  View view;
  PackagePropertyDialog ppdlg;
  boolean ppdlg_open = false;
  private JMenuItem jMenuItemAttribute = new JMenuItem();


  public PackagePopupMenu(View view)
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
    jMenuItemAttribute.setText("Paketinhalt bearbeiten...");
    jMenuItemAttribute.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemAttribute_actionPerformed(e);
      }
    });
    this.add(jMenuItemAttribute);
    this.setVisible(true);

  }


  void jMenuItemAttribute_actionPerformed(ActionEvent e)
  {
    if(ppdlg == null)
    {
      ppdlg = new PackagePropertyDialog(view, this);
      ppdlg.setLocation(600, 400);
      ppdlg.show();
      ppdlg_open = true;
    }
    else if(!ppdlg_open)
    {
      ppdlg.show();
      ppdlg_open = true;
    }
  }
}
