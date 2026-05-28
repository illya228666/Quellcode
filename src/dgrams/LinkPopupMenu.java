package dgrams;

import javax.swing.*;
import java.awt.event.*;


/**
 * Aufklappmenü für eine Linie
 */

public class LinkPopupMenu extends JPopupMenu
{
  private JMenuItem jMenuItem1 = new JMenuItem();
  private JMenuItem jMenuItem2 = new JMenuItem();
  public Diagram diagram;
  public View view;
  private JMenu jMenu1 = new JMenu();
  private JMenuItem jMenuItemOhne = new JMenuItem();
  private JMenuItem jMenuItemVererbung = new JMenuItem();
  private JMenuItem jMenuItemKomposition = new JMenuItem();
  private JMenuItem jMenuItemAggregation = new JMenuItem();
  private JMenuItem jMenuItemNormalPfeil = new JMenuItem();
  JMenuItem jMenuItemLöschen = new JMenuItem();
  JMenuItem jMenuItemSmall = new JMenuItem();
  private JMenuItem jMenuItemMultiplicity = new JMenuItem();
  Multiplicity_Dialog mdlg = null;
  boolean mdlg_open = false;
  JMenuItem jMenuItemPrimary = new JMenuItem();
  JMenuItem jMenuItemOptional = new JMenuItem();
  private JMenuItem jMenuItemLife = new JMenuItem();
  private JMenuItem jMenuItemContains = new JMenuItem();
  private JMenuItem jMenuItemRole = new JMenuItem();
  private JMenu jMenu2 = new JMenu();
  private JMenuItem jMenuItemBLine = new JMenuItem();
  private JMenuItem jMenuItemELine = new JMenuItem();

  public LinkPopupMenu(View view)
  {
    this.view = view;
    this.diagram = view.dviewer.diagram;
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
    jMenuItem2.setToolTipText("gestrichelte Linie");
    jMenuItem2.setIcon(new ImageIcon(View.class.getResource("pictures/linie_gestrichelt.gif")));
    jMenuItem2.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItem2_actionPerformed(e);
      }
    });
    jMenuItem1.setToolTipText("durchgezogene Linie");
    jMenuItem1.setIcon(new ImageIcon(View.class.getResource("pictures/linie_durchgezogen.gif")));
    jMenuItem1.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItem1_actionPerformed(e);
      }
    });
    jMenu1.setText("Pfeilspitze...");
    jMenuItemOhne.setToolTipText("ohne Pfeilspitze");
    jMenuItemOhne.setText("- ohne -");
    jMenuItemOhne.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemOhne_actionPerformed(e);
      }
    });
    jMenuItemVererbung.setToolTipText("Vererbung");
    jMenuItemVererbung.setIcon(new ImageIcon(View.class.getResource("pictures/vererbPfeil.gif")));
    jMenuItemVererbung.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemVererbung_actionPerformed(e);
      }
    });
    jMenuItemKomposition.setToolTipText("Komposition");
    jMenuItemKomposition.setIcon(new ImageIcon(View.class.getResource("pictures/komposition.gif")));
    jMenuItemKomposition.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemKomposition_actionPerformed(e);
      }
    });
    jMenuItemAggregation.setToolTipText("Aggregation");
    jMenuItemAggregation.setIcon(new ImageIcon(View.class.getResource("pictures/aggregation.gif")));
    jMenuItemAggregation.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemAggregation_actionPerformed(e);
      }
    });
    jMenuItemNormalPfeil.setToolTipText("normaler Pfeil");
    jMenuItemNormalPfeil.setIcon(new ImageIcon(View.class.getResource("pictures/pfeil.gif")));
    jMenuItemNormalPfeil.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemNormalPfeil_actionPerformed(e);
      }
    });
    jMenuItemLöschen.setText("Löschen");
    jMenuItemLöschen.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemLöschen_actionPerformed(e);
      }
    });
    jMenuItemSmall.setToolTipText("kleiner Pfeil");
   jMenuItemSmall.setIcon(new ImageIcon(View.class.getResource("pictures/smallarrow.gif")));

    jMenuItemSmall.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemSmall_actionPerformed(e);
      }
    });
    jMenuItemMultiplicity.setText("Kardinalitäten...");
    jMenuItemMultiplicity.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemMultiplicity_actionPerformed(e);
      }
    });
    jMenuItemPrimary.setText("Primärschlüssel");
    jMenuItemPrimary.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemPrimary_actionPerformed(e);
      }
    });
    jMenuItemOptional.setText("optionales Attribut");
    jMenuItemOptional.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemOptional_actionPerformed(e);
      }
    });
    jMenuItemLife.setText("Ende des Lebenszyklus");
    jMenuItemLife.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemLife_actionPerformed(e);
      }
    });
    //jMenuItemContains.setText("enthaelt");
    jMenuItemContains.setIcon(new ImageIcon(View.class.getResource("pictures/enthaelt.gif")));
    jMenuItemContains.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemContains_actionPerformed(e);
      }
    });
    jMenuItemRole.setText("Rollen...");
    jMenuItemRole.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemRole_actionPerformed(e);
      }
    });
    jMenu2.setText("Verankerung lösen/aktivieren");
    jMenuItemBLine.setText("Linienanfang");
    jMenuItemBLine.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemBLine_actionPerformed(e);
      }
    });
    jMenuItemELine.setText("Linienende");
    jMenuItemELine.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemELine_actionPerformed(e);
      }
    });
    this.add(jMenuItem1);
    this.add(jMenuItem2);
    this.add(jMenu2);
    this.add(jMenu1);
    this.addSeparator();
    this.add(jMenuItemRole);
    this.add(jMenuItemMultiplicity);
    this.addSeparator();
    this.add(jMenuItemPrimary);
    this.add(jMenuItemOptional);
    this.addSeparator();
    this.add(jMenuItemLife);
    this.addSeparator();
    this.add(jMenuItemLöschen);
    jMenu1.add(jMenuItemOhne);
    jMenu1.add(jMenuItemSmall);
    jMenu1.add(jMenuItemVererbung);
    jMenu1.add(jMenuItemKomposition);
    jMenu1.add(jMenuItemAggregation);
    jMenu1.add(jMenuItemNormalPfeil);
    jMenu1.add(jMenuItemContains);
    jMenu2.add(jMenuItemBLine);
    jMenu2.add(jMenuItemELine);
    this.setVisible(true);
  }

  /**
   * Flag für durchgezogene Linie = true
   * @param e
   */
  void jMenuItem1_actionPerformed(ActionEvent e)
  {
    diagram.selectedLink.dashed = false;
    diagram.repaint();
  }

  /**
   * Flag für gestrichelte Linie = true
   * @param e
   */
  void jMenuItem2_actionPerformed(ActionEvent e)
  {
    if(diagram.selectedLink != null)
    {
      diagram.selectedLink.dashed = true;
    }
    diagram.repaint();
  }

  /**
   * Link-Variable arrow = 1 -> Vererbung
   * @param e
   */
  void jMenuItemVererbung_actionPerformed(ActionEvent e)
  {
    diagram.selectedLink.arrow = 1;
  }

  /**
   * Link-Variable arrow = 0 -> kein Pfeil
   * @param e
   */
  void jMenuItemOhne_actionPerformed(ActionEvent e)
  {
    diagram.selectedLink.arrow = 0;
  }


  /**
   * Link-Variable arrow = 2 -> Komposition
   * @param e
   */
  void jMenuItemKomposition_actionPerformed(ActionEvent e)
  {
    diagram.selectedLink.arrow = 2;
  }

  /**
   * Link-Variable arrow = 3 -> Aggregation
   * @param e
   */
  void jMenuItemAggregation_actionPerformed(ActionEvent e)
  {
    diagram.selectedLink.arrow = 3;
  }

  /**
   * Link-Variable arrow = 4 -> normaler Pfeil
   * @param e
   */
  void jMenuItemNormalPfeil_actionPerformed(ActionEvent e)
  {
    diagram.selectedLink.arrow = 4;
  }

  void jMenuItemLöschen_actionPerformed(ActionEvent e) {
    Removement rm;
    if(diagram.selection != null)
    {
      rm = new Removement(diagram.selection, diagram);
      view.cp.execute(rm);
    }
    else if(diagram.selectedLink != null)
    {
      rm = new Removement(diagram.selectedLink, diagram);
      view.cp.execute(rm);
    }
    else
    {
      view.showMsg("Auswahl fehlt", "Bitte wählen Sie ein Objekt aus, um es zu löschen.");
    }
  }

  /**
   * Link-Variable arrow = 5 -> kleine Pfeilspitze
   * @param e
   */
  void jMenuItemSmall_actionPerformed(ActionEvent e) {
    diagram.selectedLink.arrow = 5;
  }

  /**
   * Aufruf des Dialogfensters zur Eingabe von Kardinalitäten
   * @param e
   */
  void jMenuItemMultiplicity_actionPerformed(ActionEvent e)
  {
    if(mdlg == null)
       {
         mdlg = new Multiplicity_Dialog(view, this);
         mdlg.setLocation(600, 400);
         mdlg.checkClass("multiplicity");
         mdlg.show();
         mdlg_open = true;
       }
       else if(!mdlg_open)
       {
         mdlg.show();
         mdlg_open = true;
    }
  }

  void jMenuItemPrimary_actionPerformed(ActionEvent e)
  {
    Link l = diagram.selectedLink;
    l.setPrimary(!l.getPrimary());
    l.setOptionality(false);
  }

  /**
   * Flag für optionales Attribut setzen
   * @param e
   */
  void jMenuItemOptional_actionPerformed(ActionEvent e)
  {
     Link l = diagram.selectedLink;
     l.setOptionality(!l.getOptionality());
     l.setPrimary(false);
  }

  /**
   * Flag für Ende des Lebenszyklus setzen
   * @param e
   */
  void jMenuItemLife_actionPerformed(ActionEvent e)
  {
    Link l = diagram.selectedLink;
    if(!l.getLife())
      l.setLife(true);
    else
      l.setLife(false);
  }

  /**
   * Link-Variable arrow = 6 -> Symbol "enthaelt"
   * @param e
   */

  void jMenuItemContains_actionPerformed(ActionEvent e)
  {
    diagram.selectedLink.setArrow(6);
  }

  /**
   * Anzeigen des Dialogfensters zum Eintragen von Rollennamen
   * @param e
   */
  void jMenuItemRole_actionPerformed(ActionEvent e)
  {
    if(mdlg == null)
    {
      mdlg = new Multiplicity_Dialog(view, this);
      mdlg.setLocation(600, 400);
      mdlg.checkClass("role");
      mdlg.show();
      mdlg_open = true;
    }
    else if(!mdlg_open)
    {
      mdlg.show();
      mdlg_open = true;
    }
  }

  /**
   * Flag für Verankerungsmechanismus am Linienanfang setzen
   * @param e
   */
  void jMenuItemBLine_actionPerformed(ActionEvent e)
  {
    if(this.diagram.selectedLink.getAnchorBegin() == true)
    {
      this.diagram.selectedLink.setAnchorBegin(false);
    }
    else
      this.diagram.selectedLink.setAnchorBegin(true);
  }

  /**
   * Flag für Verankerungsmechanismus am Linienende setzen
   * @param e
   */
  void jMenuItemELine_actionPerformed(ActionEvent e)
  {
    if(this.diagram.selectedLink.getAnchorEnd() == true)
    {
      this.diagram.selectedLink.setAnchorEnd(false);
    }
    else
      this.diagram.selectedLink.setAnchorEnd(true);
  }

}
