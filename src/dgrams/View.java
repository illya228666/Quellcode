package dgrams;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.print.*;
import javax.print.attribute.*;
import javax.print.attribute.standard.*;
import java.awt.print.*;
import java.io.*;
import java.util.*;
import java.awt.image.*;
import com.sun.media.jai.codec.*;
import com.sun.media.*;
import java.io.*;
import java.util.logging.*;

/**
 * Hauptfenster des Editors
 */
public class View extends JFrame {

  // hinzugefügt ...
  public ER_Dialog erdlg;
  public boolean erdlg_open = false;
  public TextDialog tdlg;
  public boolean textdlg_open = false;
  public Package_Dialog pdlg;
  public boolean pdlg_open = false;
  public DiagramViewer dviewer;
  public CommandProcessor cp;
  public SaveDialog savedlg;
  public boolean savedlg_open = false;
  public UseCase_Dialog ucdlg;
  public boolean ucdlg_open = false;
  public Class_Dialog cdlg;
  public boolean cdlg_open = false;
  public Sequence_Dialog sdlg;
  public boolean sdlg_open = false;
  public Activity_Dialog adlg;
  public boolean adlg_open = false;
  public Collaboration_Dialog codlg;
  public boolean codlg_open = false;
  public Condition_Dialog condlg;
  public boolean condlg_open = false;
  public boolean helpdlg_open = false;
  public Logger logger;
  public String type;
  public String filename;
  boolean cancel = false;
  int shapes = 0;
  int links = 0;
  boolean open = false;


  // automatisch erzeugt ...
  private JPanel contentPane;
  private JMenuBar jMenuBar1 = new JMenuBar();
  private JMenu jMenuFile = new JMenu();
  private JMenuItem jMenuFileExit = new JMenuItem();
  private JMenu jMenuHelp = new JMenu();
  private JMenuItem jMenuHelpAbout = new JMenuItem();
  private ImageIcon image1;
  private ImageIcon image2;
  private ImageIcon image3;
  private JMenuItem jMenuItemNeu = new JMenuItem();
  private JMenuItem jMenuItemOeffnen = new JMenuItem();
  private GridBagLayout gridBagLayout1 = new GridBagLayout();
  private JPanel jPanel1 = new JPanel();
  private GridBagLayout gridBagLayout2 = new GridBagLayout();
  private JToolBar jToolBar1 = new JToolBar();
  public JScrollPane jScrollPane1 = new JScrollPane();
  private JMenuItem jMenuItemPrint = new JMenuItem();
  private JButton jButtonPackage = new JButton();
  private JButton jButtonERModel = new JButton();
  private JMenu jMenu1 = new JMenu();
  private JMenu jMenu2 = new JMenu();
  private JMenuItem jMenuItemPackage = new JMenuItem();
  private JMenuItem jMenuItemERModel = new JMenuItem();
  private JMenuItem jMenuItemKlasse = new JMenuItem();
  private JButton jButtonKlasse = new JButton();
  private JButton jButtonUseCase = new JButton();
  private JMenuItem jMenuItemSaveAs = new JMenuItem();
  private JMenuItem jMenuItemUseCase = new JMenuItem();
  public JMenuItem jMenuItemRueckgaengig = new JMenuItem();
  private JToolBar jToolBar2 = new JToolBar();
  private TitledBorder titledBorder1;
  private Border border1;
  JButton jButtonText = new JButton();
  private JMenuItem jMenuItemLoeschen = new JMenuItem();
  private GridLayout gridLayout1 = new GridLayout();
  private JButton jButtonComment = new JButton();
  private JButton jButton1 = new JButton();
  JToggleButton jToggleButtonScale = new JToggleButton();
  JButton jButtonNew = new JButton();
  JButton jButtonSave = new JButton();
  JButton jButtonOpen = new JButton();
  JButton jButtonDelete = new JButton();
  JButton jButtonSequence = new JButton();
  JMenuItem jMenuItemSequence = new JMenuItem();
  JButton jButtonMirror = new JButton();
  TitledBorder titledBorder2;
  TitledBorder titledBorder3;
  JButton jButtonActivity = new JButton();
  JMenuItem jMenuItemActivity = new JMenuItem();
  JButton jButtonCollaboration = new JButton();
  JMenuItem jMenuItemCollaboration = new JMenuItem();
  JButton jButtonCondition = new JButton();
  JMenuItem jMenuItemCondition = new JMenuItem();
  private JButton jButtonPoly = new JButton();
  private JMenuItem jMenuItemDoku = new JMenuItem();
  private JButton jButtonHelp = new JButton();
  JMenuItem jMenuItemSave = new JMenuItem();
  JMenuItem jMenuItemAll = new JMenuItem();
  private JButton jButtonUCL = new JButton();
  private JButton jButtonText2 = new JButton();
  String title;

  //Den Frame konstruieren
  public View() {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    try {
      jbInit();
      this.testDiagram();
    }
    catch(Exception e) {
      e.printStackTrace();
    }
  }
  //Initialisierung der Komponenten
  private void jbInit() throws Exception  {
    logger = Logger.getLogger("dgrams");
    FileHandler fh = new FileHandler("dgrams.log", false);
    SimpleFormatter sf = new SimpleFormatter();
    fh.setFormatter(sf);
    logger.addHandler(fh);
    logger.setUseParentHandlers(false);
    filename = "";
    image1 = new ImageIcon(dgrams.View.class.getResource("pictures/openFile.gif"));
    image2 = new ImageIcon(dgrams.View.class.getResource("pictures/closeFile.gif"));
    image3 = new ImageIcon(dgrams.View.class.getResource("pictures/help.gif"));
    cp = new CommandProcessor(this);
    dviewer = new DiagramViewer(this);
    titledBorder1 = new TitledBorder("");
    border1 = BorderFactory.createEmptyBorder();
    titledBorder2 = new TitledBorder("");
    titledBorder3 = new TitledBorder("");
    setIconImage(Toolkit.getDefaultToolkit().createImage(View.class.getResource("pictures/dgrams_klein.gif")));
    this.setJMenuBar(jMenuBar1);
    contentPane = (JPanel) this.getContentPane();
    this.setSize(new Dimension(600, 550));
    this.setTitle("Dgrams - Diagramm-Editor ");
    title = this.getTitle();
    this.addFocusListener(new java.awt.event.FocusAdapter() {
      public void focusLost(FocusEvent e) {
        this_focusLost(e);
      }
    });
    jToolBar2.setSize(this.getWidth(), 22);
    jMenuFile.setBorderPainted(true);
    jMenuFile.setMnemonic('D');
    jMenuFile.setText("Datei");
    jMenuFileExit.setMnemonic('B');
    jMenuFileExit.setText("Beenden");
    jMenuFileExit.addActionListener(new java.awt.event.ActionListener(){
      public void actionPerformed(java.awt.event.ActionEvent e) {
        jMenuFileExit_actionPerformed(e);
      }
    });
    jMenuHelp.setMnemonic('H');
    jMenuHelp.setText("Hilfe");
    jMenuHelpAbout.setMnemonic('I');
    jMenuHelpAbout.setText("Info");
    jMenuHelpAbout.addActionListener(new java.awt.event.ActionListener()  {
      public void actionPerformed(ActionEvent e) {
        jMenuHelpAbout_actionPerformed(e);
      }
    });
    contentPane.setMaximumSize(new Dimension(2147483647, 2147483647));
    contentPane.setMinimumSize(new Dimension(600, 600));
    contentPane.setPreferredSize(new Dimension(600, 600));
    contentPane.setLayout(gridBagLayout1);
    jMenuBar1.setAlignmentX((float) 0.0);
    jMenuBar1.setBorder(BorderFactory.createEtchedBorder());
    jMenuItemNeu.setMnemonic('N');
    jMenuItemNeu.setText("Neu");
    jMenuItemNeu.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemNeu_actionPerformed(e);
      }
    }
    );
    jMenuItemOeffnen.setMnemonic('F');
    jMenuItemOeffnen.setText("Öffnen");
    jMenuItemOeffnen.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemOeffnen_actionPerformed(e);
      }
    });
    jPanel1.setBackground(SystemColor.menu);
    jPanel1.setBorder(null);
    jPanel1.setMinimumSize(new Dimension(600, 500));
    jPanel1.setPreferredSize(new Dimension(600, 500));
    jPanel1.setMaximumSize(new Dimension(2147483647, 2147483647));
    jPanel1.setLayout(gridBagLayout2);
    jScrollPane1.getViewport().setBackground(Color.white);
    jScrollPane1.setBorder(null);
    jScrollPane1.setMaximumSize(new Dimension(2147483647, 2147483647));
    jScrollPane1.setPreferredSize(new Dimension(400, 450));
    jScrollPane1.setAutoscrolls(true);
    jButtonComment.setMaximumSize(new Dimension(22, 22));
    jButtonComment.setMinimumSize(new Dimension(22, 22));
    jButtonComment.setPreferredSize(new Dimension(22, 22));
    jButtonComment.setToolTipText("Notiz");
    jButtonComment.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/comment.gif")));
    jButtonComment.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonComment_actionPerformed(e);
      }
    });
    jScrollPane1.setViewportView(dviewer);
    jToolBar1.setOrientation(JToolBar.VERTICAL);
    jToolBar1.setBorder(BorderFactory.createEtchedBorder());
    jToolBar1.setFloatable(false);
    jMenuItemPrint.setMnemonic('R');
    jMenuItemPrint.setText("Drucken...");
    jMenuItemPrint.setEnabled(false);
    jButtonPackage.setMaximumSize(new Dimension(45, 45));
    jButtonPackage.setMinimumSize(new Dimension(45, 45));
    jButtonPackage.setPreferredSize(new Dimension(45, 45));
    jButtonPackage.setToolTipText("Pakete");
    jButtonPackage.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/pakete.gif")));
    jButtonPackage.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonPackage_actionPerformed(e);
      }
    });
    jButtonERModel.setMaximumSize(new Dimension(45, 45));
    jButtonERModel.setMinimumSize(new Dimension(45, 45));
    jButtonERModel.setPreferredSize(new Dimension(45, 45));
    jButtonERModel.setToolTipText("ER-Modelle");
    jButtonERModel.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/eerModell.gif")));
    jButtonERModel.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonERModel_actionPerformed(e);
      }
    });
    jMenu1.setMnemonic('B');
    jMenu1.setText("Bearbeiten");
    jMenu2.setMnemonic('A');
    jMenu2.setText("Ansicht");
    jMenuItemPackage.setMnemonic('P');
    jMenuItemPackage.setText("Pakete...");
    jMenuItemPackage.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemPackage.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemPackage_actionPerformed(e);
      }
    });
    jMenuItemERModel.setMnemonic('E');
    jMenuItemERModel.setText("ER-Modell...");
    jMenuItemERModel.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemERModel.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemERModel_actionPerformed(e);
      }
    });
    jMenuItemKlasse.setActionCommand("Klassen-Diagramm...");
    jMenuItemKlasse.setMnemonic('K');
    jMenuItemKlasse.setText("Klassen-Diagramm...");
    jMenuItemKlasse.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemKlasse.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemKlasse_actionPerformed(e);
      }
    });
    jButtonKlasse.setMaximumSize(new Dimension(45, 45));
    jButtonKlasse.setMinimumSize(new Dimension(45, 45));
    jButtonKlasse.setPreferredSize(new Dimension(45, 45));
    jButtonKlasse.setToolTipText("Klassen-Diagramme");
    jButtonKlasse.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/klassen2.gif")));
    jButtonKlasse.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonKlasse_actionPerformed(e);
      }
    });
    jButtonUseCase.setMaximumSize(new Dimension(45, 45));
    jButtonUseCase.setMinimumSize(new Dimension(45, 45));
    jButtonUseCase.setPreferredSize(new Dimension(45, 45));
    jButtonUseCase.setToolTipText("Anwendungsfall-Diagramme");
    jButtonUseCase.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/UseCase.gif")));
    jButtonUseCase.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonUseCase_actionPerformed(e);
      }
    });
    jMenuItemSaveAs.setMnemonic('S');
    jMenuItemSaveAs.setText("Speichern unter...");
    jMenuItemSaveAs.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemSaveAs_actionPerformed(e);
      }
    });
    jMenuItemUseCase.setMnemonic('W');
    jMenuItemUseCase.setText("Anwendungsfall-Diagramm...");
    jMenuItemUseCase.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemUseCase.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemUseCase_actionPerformed(e);
      }
    });
    jMenuItemRueckgaengig.setText("Rückgängig");
    jMenuItemRueckgaengig.setEnabled(false);
    jMenuItemRueckgaengig.setMnemonic('R');
    jMenuItemRueckgaengig.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemRueckgaengig_actionPerformed(e);
      }
    });

    jToolBar2.setAlignmentX((float) 0.0);
    jToolBar2.setAlignmentY((float) 0.0);
    jToolBar2.setBorder(BorderFactory.createEtchedBorder());
    jToolBar2.setFloatable(false);
    jButtonText.setMaximumSize(new Dimension(22, 22));
    jButtonText.setMinimumSize(new Dimension(22, 22));
    jButtonText.setPreferredSize(new Dimension(22, 22));
    jButtonText.setToolTipText("Text");
    jButtonText.setIcon(new ImageIcon(View.class.getResource("pictures/text.gif")));
    jButtonText.setText("");
    jButtonText.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonText_actionPerformed(e);
      }
    });
    jMenuItemLoeschen.setMnemonic('L');
    jMenuItemLoeschen.setText("Löschen");
    jMenuItemLoeschen.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemLoeschen_actionPerformed(e);
      }
    });
    jButton1.setMaximumSize(new Dimension(22, 22));
    jButton1.setMinimumSize(new Dimension(22, 22));
    jButton1.setPreferredSize(new Dimension(22, 22));
    jButton1.setToolTipText("Linie zeichnen");
    jButton1.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/line.gif")));
    jButton1.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButton1_actionPerformed(e);
      }
    });
    jToggleButtonScale.setMaximumSize(new Dimension(22, 22));
    jToggleButtonScale.setMinimumSize(new Dimension(22, 22));
    jToggleButtonScale.setPreferredSize(new Dimension(22, 22));
    jToggleButtonScale.setToolTipText("skalieren");
    jToggleButtonScale.setText("");
    jToggleButtonScale.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/skalieren.gif")));
    jToggleButtonScale.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jToggleButtonScale_actionPerformed(e);
      }
    });
    jButtonNew.setMaximumSize(new Dimension(22, 22));
    jButtonNew.setMinimumSize(new Dimension(22, 22));
    jButtonNew.setPreferredSize(new Dimension(22, 22));
    jButtonNew.setToolTipText("neu");
    jButtonNew.setText("");
    jButtonNew.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonNew_actionPerformed(e);
      }
    });
    jButtonNew.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/new.gif")));
    jButtonSave.setMaximumSize(new Dimension(22, 22));
    jButtonSave.setMinimumSize(new Dimension(22, 22));
    jButtonSave.setPreferredSize(new Dimension(22, 22));
    jButtonSave.setToolTipText("speichern");
    jButtonSave.setIcon(image2);
    jButtonSave.setText("");
    jButtonSave.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonSave_actionPerformed(e);
      }
    });
    jButtonOpen.setMaximumSize(new Dimension(22, 22));
    jButtonOpen.setMinimumSize(new Dimension(22, 22));
    jButtonOpen.setPreferredSize(new Dimension(22, 22));
    jButtonOpen.setToolTipText("öffnen");
    jButtonOpen.setIcon(image1);
    jButtonOpen.setText("");
    jButtonOpen.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonOpen_actionPerformed(e);
      }
    });
    jButtonDelete.setMaximumSize(new Dimension(22, 22));
    jButtonDelete.setMinimumSize(new Dimension(22, 22));
    jButtonDelete.setPreferredSize(new Dimension(22, 22));
    jButtonDelete.setToolTipText("löschen");
    jButtonDelete.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/delete.gif")));
    jButtonDelete.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonDelete_actionPerformed(e);
      }
    });
    jButtonSequence.setMaximumSize(new Dimension(45, 45));
    jButtonSequence.setMinimumSize(new Dimension(45, 45));
    jButtonSequence.setPreferredSize(new Dimension(45, 45));
    jButtonSequence.setToolTipText("Sequenz-Diagramme");
    jButtonSequence.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/sequence.gif")));
    jButtonSequence.setText("");
    jButtonSequence.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonSequence_actionPerformed(e);
      }
    });
    jMenuItemSequence.setMnemonic('S');
    jMenuItemSequence.setText("Sequenz-Diagramm...");
    jMenuItemSequence.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemSequence.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemSequence_actionPerformed(e);
      }
    });
    jButtonMirror.setMaximumSize(new Dimension(22, 22));
    jButtonMirror.setMinimumSize(new Dimension(22, 22));
    jButtonMirror.setPreferredSize(new Dimension(22, 22));
    jButtonMirror.setToolTipText("spiegeln");
    jButtonMirror.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/spiegeln.gif")));
    jButtonMirror.setText("");
    jButtonMirror.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonMirror_actionPerformed(e);
      }
    });

    jButtonActivity.setMaximumSize(new Dimension(45, 45));
    jButtonActivity.setMinimumSize(new Dimension(45, 45));
    jButtonActivity.setPreferredSize(new Dimension(45, 45));
    jButtonActivity.setToolTipText("Aktivitäts-Diagramme");
    jButtonActivity.setText("");
    jButtonActivity.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/activity.gif")));
    jButtonActivity.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonActivity_actionPerformed(e);
      }
    });
    jMenuItemActivity.setMnemonic('T');
    jMenuItemActivity.setText("Aktivitäts-Diagramm...");
    jMenuItemActivity.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemActivity.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemActivity_actionPerformed(e);
      }
    });
    jButtonCollaboration.setMaximumSize(new Dimension(45, 45));
    jButtonCollaboration.setMinimumSize(new Dimension(45, 45));
    jButtonCollaboration.setPreferredSize(new Dimension(45, 45));
    jButtonCollaboration.setToolTipText("Kollaborations-Diagramm");
    jButtonCollaboration.setText("");
    jButtonCollaboration.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonCollaboration_actionPerformed(e);
      }
    });
    jButtonCollaboration.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/collaboration.gif")));
    jMenuItemCollaboration.setMnemonic('O');
    jMenuItemCollaboration.setText("Kollaborations-Diagramm...");
    jMenuItemCollaboration.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemCollaboration.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemCollaboration_actionPerformed(e);
      }
    });
    jButtonCondition.setMaximumSize(new Dimension(45, 45));
    jButtonCondition.setMinimumSize(new Dimension(45, 45));
    jButtonCondition.setPreferredSize(new Dimension(45, 45));
    jButtonCondition.setToolTipText("Zustands-Diagramme");
    jButtonCondition.setText("");
    jButtonCondition.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/condition.gif")));
    jButtonCondition.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jButtonCondition_actionPerformed(e);
      }
    });
    jMenuItemCondition.setMnemonic('Z');
    jMenuItemCondition.setText("Zustands-Diagramm...");
    jMenuItemCondition.setAccelerator(javax.swing.KeyStroke.getKeyStroke('\uFFFF'));
    jMenuItemCondition.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemCondition_actionPerformed(e);
      }
    });
    jButtonPoly.setMaximumSize(new Dimension(22, 22));
    jButtonPoly.setMinimumSize(new Dimension(22, 22));
    jButtonPoly.setPreferredSize(new Dimension(22, 22));
    jButtonPoly.setToolTipText("verzweigbare Linie zeichnen");
    jButtonPoly.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/polyline.gif")));
    jButtonPoly.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonPoly_actionPerformed(e);
      }
    });

    jMenuItemDoku.setMnemonic('D');
    jMenuItemDoku.setText("Dokumentation");
    jMenuItemDoku.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jMenuItemDoku_actionPerformed(e);
      }
    });
    jButtonHelp.setMaximumSize(new Dimension(22, 22));
    jButtonHelp.setMinimumSize(new Dimension(22, 22));
    jButtonHelp.setPreferredSize(new Dimension(22, 22));
    jButtonHelp.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/help.gif")));
    jButtonHelp.setToolTipText("Hilfe");
    jButtonHelp.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonHelp_actionPerformed(e);
      }
    });

    jMenuItemSave.setText("Speichern");
    jMenuItemSave.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemSave_actionPerformed(e);
      }
    });
    jMenuItemAll.setEnabled(true);
    jMenuItemAll.setText("Alles auswählen...");
    jMenuItemAll.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(ActionEvent e) {
        jMenuItemAll_actionPerformed(e);
      }
    });
    jButtonUCL.setMaximumSize(new Dimension(22, 22));
    jButtonUCL.setMinimumSize(new Dimension(22, 22));
    jButtonUCL.setPreferredSize(new Dimension(22, 22));
    jButtonUCL.setToolTipText("UCL-Notiz");
    jButtonUCL.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/ucl_comment.gif")));
    jButtonUCL.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonUCL_actionPerformed(e);
      }
    });
    jButtonText2.setMaximumSize(new Dimension(22, 22));
    jButtonText2.setMinimumSize(new Dimension(22, 22));
    jButtonText2.setPreferredSize(new Dimension(22, 22));
    jButtonText2.setIcon(new ImageIcon(dgrams.View.class.getResource("pictures/textfield.gif")));
    jButtonText2.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jButtonText2_actionPerformed(e);
      }
    });
    jMenuFile.add(jMenuItemNeu);
    jMenuFile.add(jMenuItemOeffnen);
    jMenuFile.addSeparator();
    jMenuFile.add(jMenuItemSave);
    jMenuFile.add(jMenuItemSaveAs);
    jMenuFile.addSeparator();
    //jMenuFile.add(jMenuItemPrint);
    jMenuFile.add(jMenuFileExit);
    jMenuHelp.add(jMenuItemDoku);
    jMenuHelp.add(jMenuHelpAbout);
    jMenuBar1.add(jMenuFile);
    jMenuBar1.add(jMenu1);
    jMenuBar1.add(jMenu2);
    jMenuBar1.add(jMenuHelp);



    jPanel1.add(jToolBar1,                               new GridBagConstraints(0, 0, 1, 2, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(25, 2, 0, 0), 0, 0));

    jToolBar1.add(jButtonERModel, null);
    jToolBar1.add(jButtonKlasse, null);
    jToolBar1.add(jButtonUseCase, null);
    jToolBar1.add(jButtonPackage, null);
    jToolBar1.add(jButtonSequence, null);
    jToolBar1.add(jButtonActivity, null);
    jToolBar1.add(jButtonCollaboration, null);
    jToolBar1.add(jButtonCondition, null);
    jScrollPane1.getViewport().setScrollMode(JViewport.BACKINGSTORE_SCROLL_MODE);
    jScrollPane1.getViewport().add(dviewer);
    jPanel1.add(jScrollPane1,           new GridBagConstraints(1, 1, 2, 2, 1.0, 1.0
            ,GridBagConstraints.SOUTHEAST, GridBagConstraints.BOTH, new Insets(0, 0, 25, 5), 535, 475));

    jPanel1.add(jToolBar2,         new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0
            ,GridBagConstraints.NORTHWEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
    jToolBar2.add(jButtonNew, null);
    jToolBar2.add(jButtonOpen, null);
    jToolBar2.add(jButtonSave, null);
    jToolBar2.add(jButtonDelete, null);
    jToolBar2.add(jButtonHelp, null);
    jToolBar2.addSeparator();
    jToolBar2.add(jButtonText, null);
    jToolBar2.add(jButtonText2, null);
    jToolBar2.add(jButtonComment, null);
    jToolBar2.add(jButtonUCL, null);
    jToolBar2.add(jButton1, null);
    jToolBar2.add(jButtonPoly, null);
    jToolBar2.add(jToggleButtonScale, null);
    jToolBar2.add(jButtonMirror, null);
    contentPane.add(jPanel1,    new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));

    jMenu2.add(jMenuItemERModel);
    jMenu2.add(jMenuItemKlasse);
    jMenu2.add(jMenuItemUseCase);
    jMenu2.add(jMenuItemPackage);
    jMenu2.addSeparator();
    jMenu2.add(jMenuItemSequence);
    jMenu2.add(jMenuItemActivity);
    jMenu2.add(jMenuItemCollaboration);
    jMenu2.add(jMenuItemCondition);
    jMenu1.add(jMenuItemRueckgaengig);
    jMenu1.add(jMenuItemAll);
    jMenu1.addSeparator();
    jMenu1.add(jMenuItemLoeschen);

    this.setJMenuBar(jMenuBar1);

    dviewer.requestFocus();
  }

  //Aktion Datei | Beenden durchgeführt
  public void jMenuFileExit_actionPerformed(ActionEvent e)
  {
    this.cancel = false;
    if(dviewer.diagram.getLinks().size() != links
       || dviewer.diagram.getShapes().size() != shapes)
    {
      saveQuestion(e);
    }
    if(!this.cancel)
    {
      dviewer.requestFocus();
      System.exit(0);
    }
  }
  //Aktion Hilfe | Info durchgeführt
  public void jMenuHelpAbout_actionPerformed(ActionEvent e)
  {
    dviewer.requestFocus();
    View_Infodialog dlg = new View_Infodialog(this);
    Dimension dlgSize = dlg.getPreferredSize();
    Dimension frmSize = getSize();
    Point loc = getLocation();
    dlg.setLocation((frmSize.width - dlgSize.width) / 2 + loc.x, (frmSize.height - dlgSize.height) / 2 + loc.y);
    dlg.setModal(true);
    dlg.pack();
    dlg.show();
  }
  //Überschrieben, so dass eine Beendigung beim Schließen des Fensters möglich ist.
  protected void processWindowEvent(WindowEvent e)
  {
    if (e.getID() == WindowEvent.WINDOW_CLOSING)
    {
      jMenuFileExit_actionPerformed(null);
    }
    if(!this.cancel)
      super.processWindowEvent(e);
  }

  /**
   * Öffnen des Dialogfensters für ER-Modelle (über Schaltfläche)
   */
  void jButtonERModel_actionPerformed(ActionEvent e)
  {
    dviewer.requestFocus();
    if(erdlg == null)
    {
      erdlg = new ER_Dialog(this);
      erdlg.setLocation(600, 300);
      erdlg.show();
      erdlg_open = true;
    }
    else if(!erdlg_open)
    {
      erdlg.show();
      erdlg_open = true;
    }
  }


  /**
   * Öffnen des Dialogfensters für ER-Modelle (über Menü)
   */
  void jMenuItemERModel_actionPerformed(ActionEvent e)
  {
    dviewer.requestFocus();
    if(erdlg == null)
   {
     erdlg = new ER_Dialog(this);
     erdlg.setLocation(600, 300);
     erdlg.show();
     erdlg_open = true;
   }
   else if(!erdlg_open)
   {
     erdlg.show();
     erdlg_open = true;
   }

  }

  /**
   * letzte Aktion rückgängig machen:
   * letztes erzeugtes Command-Objekt wird auf
   */
  void jMenuItemRueckgaengig_actionPerformed(ActionEvent e)
  {
    dviewer.requestFocus();
    cp.undo();
    dviewer.repaint();
  }

  void jMenuItemNeu_actionPerformed(ActionEvent e)
  {
    if(dviewer.diagram.getShapes().size() != shapes
       || dviewer.diagram.getLinks().size() != links)
    {
      saveQuestion(e);
    }
    shapes = dviewer.diagram.getShapes().size();
    links = dviewer.diagram.getLinks().size();
    this.jButtonNew_actionPerformed(e);
  }

  void jButton5_actionPerformed(ActionEvent e)
  {
    if(!dviewer.scale)
    {
      dviewer.scale = true;
    }
    else
    {
      dviewer.scale = false;
    }
    dviewer.requestFocus();
  }


  /**
   * Zeichnen eines Kommentars in UML-Notation
   */
  void jButtonComment_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(dviewer.diagram, "Comment");
    cp.execute(as);
    repaint();
    dviewer.requestFocus();
  }

  /**
   * Methode zum Aufruf des TextDialogs zum Beschriften von Elementen
   */
  void jButtonText_actionPerformed(ActionEvent e)
  {
    try{
      // Überprüfung, ob das ausgewählte Objekt beschriftet werden kann
      if((dviewer.diagram.selection != null
         && !dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Partition"))
         && !dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Generalization"))
         && !dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Decision"))
         && !dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Start"))
         && !dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.End"))
         && !dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Transition")))
         || dviewer.diagram.selectedLink != null)
      {
        if(!textdlg_open)
        {
          tdlg = new TextDialog(this);
          tdlg.setLocation(600, 400);
          tdlg.show();
          textdlg_open = true;
        }
        else
        {
          try{
            // Abfrage, ob ein- oder mehrzeiliger Text
            tdlg.checkClass();
          } catch(Exception ex)
          {
            ex.printStackTrace();
          }
          tdlg.show();
        }
      }
      else
      {
        showMsg("Fehlerhafte Auswahl", "Es wurde kein Objekt ausgewählt, das beschriftet werden kann.");
      }
      //dviewer.requestFocus();
    }catch(Exception ex)
    {
      //dviewer.requestFocus();
      ex.printStackTrace();
    }
  }

  void this_focusLost(FocusEvent e) {
    //dviewer.requestFocus();
  }

  /**
   * Zeichnen eines Paketes aus dem Pakete-Diagramm (über Schaltfläche)
   */
  void jButtonPackage_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(dviewer.diagram, "Package");
    cp.execute(as);
    dviewer.repaint();
    dviewer.requestFocus();
  }

  /**
   * Zeichnen eines Paketes aus dem Pakete-Diagramm (über Menü)
   */
  void jMenuItemPackage_actionPerformed(ActionEvent e) {
    AddShape as = new AddShape(dviewer.diagram, "Package");
    cp.execute(as);
    dviewer.repaint();
    dviewer.requestFocus();
  }


  /**
   * Öffnen des Dialogfensters zum Speichern eines Diagrammes
   */
  void jMenuItemSaveAs_actionPerformed(ActionEvent e)
  {
    if(!savedlg_open)
    {
      savedlg = new SaveDialog(this);
    }
    //dviewer.requestFocus();
    shapes = dviewer.diagram.getShapes().size();
    links = dviewer.diagram.getLinks().size();
    this.repaint();
  }

  /**
   * Löschen eines ausgewählten Objekts oder einer ausgewählten Linie
   * aus dem aktuellen Diagram
   */
  void jMenuItemLoeschen_actionPerformed(ActionEvent e)
  {
    Command rm;
    boolean all = dviewer.diagram.selectedAll;
    if(all)
    {
      rm = new RemoveAll(dviewer.diagram.shapes, dviewer.diagram.links, dviewer.diagram);
      cp.execute(rm);
    }
    else if(dviewer.diagram.selection != null)
    {
      rm = new Removement(dviewer.diagram.selection, dviewer.diagram);
      cp.execute(rm);
    }
    else if(dviewer.diagram.selectedLink != null)
    {
      rm = new Removement(dviewer.diagram.selectedLink, dviewer.diagram);
      cp.execute(rm);
    }
    else
    {
      showMsg("Auswahl fehlt", "Bitte wählen Sie ein Objekt aus, um es zu löschen.");
    }
    dviewer.requestFocus();
  }

  /**
   * Erzeugen eines Nachrichtenfensters mit dem übergebenen Text als Inhalt
   */
  void showMsg(String title, String text){

      JOptionPane.showMessageDialog(
        this,
        text,
        title,
        JOptionPane.INFORMATION_MESSAGE,
        null
      );
  }

  /**
   * Öffnen eines Dialogfensters zum Auswählen und Laden einer Datei
   */
  void jMenuItemOeffnen_actionPerformed(ActionEvent e)
  {
    this.cancel = false;
    if(dviewer.diagram.getShapes().size() != shapes
       || dviewer.diagram.getLinks().size() != links)
    {
      saveQuestion(e);
    }
    if(!this.cancel)
    {
      //this.filename = null;

      JFileChooser chooser = null;
      if(filename != null && !filename.equals(""))
      {
        //chooser = new JFileChooser(calcPath(filename));
        chooser = new JFileChooser(filename);
      }
      else
      {
        chooser = new JFileChooser(".");
      }
      chooser.setMultiSelectionEnabled(false);
      chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
      ExampleFileFilter filter = new ExampleFileFilter();
      filter.addExtension("png");
      filter.addExtension("xml");
      chooser.setAcceptAllFileFilterUsed(false);
      chooser.setFileFilter(filter);
      int returnVal = chooser.showOpenDialog(this);
      if(returnVal == JFileChooser.APPROVE_OPTION)
      {
        jScrollPane1.getViewport().remove(dviewer);
        dviewer = new DiagramViewer(this);
        jScrollPane1.getViewport().add(dviewer);
        cp = new CommandProcessor(this);
        dviewer.requestFocus();

        File f = chooser.getSelectedFile();
        //********************************************************************
         // Soll eine PNG-Datei geladen werden, wird aus dem Inhalt der Datei
         // ein neues Image erzeugt und in den Editor geladen. Das Image kann
         // nicht verändert werden, aber es können weitere Objekte dazuge-
         // zeichnet werden.
         //********************************************************************
        filename = f.getPath();
        if (f.getName().endsWith("png")) {
          String img = f.getPath();
          dviewer.diagram.setImage(img);
        }
        else if (f.getName().endsWith("xml")) {
          XMLLoader xmll = new XMLLoader(f, dviewer.diagram);
          Vector shapelist = null;
          Vector linklist = null;
          String image = null;
          try {
            image = xmll.loadImage();
            shapelist = xmll.loadShapes();
            linklist = xmll.loadLinks();
            testDiagram(xmll.dtype);
          }
          catch (Exception ex) {
            logger.log(Level.WARNING, "Error while reading from XML-File!", ex);
          }
          dviewer.diagram.setImage(image);
          dviewer.diagram.shapes = shapelist;
          dviewer.diagram.links = linklist;
          dviewer.repaint();
        }
      }
    }
    this.setTitle(title + filename);
    shapes = dviewer.diagram.getShapes().size();
    links = dviewer.diagram.getLinks().size();
    this.repaint();
    dviewer.requestFocus();
  }


 /**
  * Öffnen des Dialog-Fensters für Anwendungsfalldiagramme (über Schaltfläche)
  */
  void jButtonUseCase_actionPerformed(ActionEvent e)
  {
    if(ucdlg == null)
    {
      ucdlg = new UseCase_Dialog(this);
      ucdlg.setLocation(600, 200);
      ucdlg.show();
      ucdlg_open = true;
    }
    else if(!ucdlg_open)
    {
      ucdlg.show();
      ucdlg_open = true;
    }
  }

 /**
  * Öffnen des Dialog-Fensters für Anwendungsfalldiagramme (über Menü)
  */
  void jMenuItemUseCase_actionPerformed(ActionEvent e)
   {
    if(ucdlg == null)
    {
      ucdlg = new UseCase_Dialog(this);
      ucdlg.setLocation(600, 500);
      ucdlg.show();
      ucdlg_open = true;
    }
    else if(!ucdlg_open)
    {
      ucdlg.show();
      ucdlg_open = true;
    }
  }

  /**
   * Öffnen des Dialogfenster für Klassendiagramme (über Schaltfläche)
   */
  void jButtonKlasse_actionPerformed(ActionEvent e)
  {
    if(cdlg == null)
    {
      cdlg = new Class_Dialog(this);
      cdlg.setLocation(600, 250);
      cdlg.show();
      cdlg_open = true;
    }
    else if(!cdlg_open)
    {
      cdlg.show();
      cdlg_open = true;
    }

  }

  /**
   * Öffnen des Dialogfensters für Klassendiagramme (über Menü)
   */
  void jMenuItemKlasse_actionPerformed(ActionEvent e)
  {
    if(cdlg == null)
    {
      cdlg = new Class_Dialog(this);
      cdlg.setLocation(600, 250);
      cdlg.show();
      cdlg_open = true;
    }
    else if(!cdlg_open)
    {
      cdlg.show();
      cdlg_open = true;
    }

  }

  void jButton1_actionPerformed(ActionEvent e)
  // Zeichnen von normalen Linien aktivieren
  {
    dviewer.line = true;
    dviewer.polyline = false;
    dviewer.scale = false;
    dviewer.requestFocus();
  }

 /**
  * Skalier-Modus aktivieren/deaktivieren
  */
  void jToggleButtonScale_actionPerformed(ActionEvent e)
  {
    dviewer.polyline = false;
    dviewer.line = false;
    if(dviewer.diagram.selection != null)
    {
      if(dviewer.scale == true)
        dviewer.scale = false;
      else
        dviewer.scale = true;
    }
    else
    {
      showMsg("Auswahl fehlt", "Es wurde kein Objekt zum Skalieren ausgewählt.");
    }
    dviewer.requestFocus();
  }

  /**
   * Erzeugen einer neuen Zeichenfläche für ein neues Diagramm
   */
  void jButtonNew_actionPerformed(ActionEvent e)
  {
    this.cancel = false;
    if((!this.filename.endsWith("png") && !this.filename.endsWith("xml"))
       ||
       (dviewer.diagram.getShapes().size() != shapes
       || dviewer.diagram.getLinks().size() != links))
    {
      saveQuestion(e);
    }
    if(!cancel)
    {
      this.testDiagram();
      if(!filename.endsWith("\\"))
        this.filename = calcPath(filename);
      this.setTitle(title);
      if(!this.open)
      {
        jScrollPane1.getViewport().remove(dviewer);
        dviewer = new DiagramViewer(this);
      }
      shapes = dviewer.diagram.getShapes().size();
      links = dviewer.diagram.getLinks().size();
      jScrollPane1.getViewport().add(dviewer);
      cp = new CommandProcessor(this);
      this.repaint();
      dviewer.requestFocus();
      this.open = false;
    }
  }

  /**
   * Ermitteln des aktuellen Pfads
   */
  public String calcPath(String path)
  {
    String test = "";
    if(path != null || !path.equals(""))
    {
      StringTokenizer st = new StringTokenizer(path, "\\");
      Vector temp = new Vector();
      if(st.hasMoreTokens())
        temp.add(st.nextToken());
      while(st.hasMoreTokens())
      {
        temp.add("\\");
        temp.add(st.nextToken());
      }
      for(int i=0; i < temp.size()-1; i++)
      {
        test += (String)temp.elementAt(i);
      }
    }
    return test;
  }

  /**
   * je nachdem, welcher Diagrammtyp ausgewählt wurde, werden
   * die übrigen Schaltflächen und Menüeinträge aktiviert bzw. deaktiviert
   */
  public void testDiagram()
  {
    NewDialog nd = new NewDialog(this, "Diagrammtyp auswählen", true);
    nd.show();
    if(nd.type.equals("er"))
    {
      this.type = "er";
      this.jButtonActivity.setEnabled(false);
      this.jButtonCollaboration.setEnabled(false);
      this.jButtonKlasse.setEnabled(false);
      this.jButtonPackage.setEnabled(false);
      this.jButtonSequence.setEnabled(false);
      this.jButtonUseCase.setEnabled(false);
      this.jButtonCondition.setEnabled(false);
      this.jMenuItemActivity.setEnabled(false);
      this.jMenuItemCollaboration.setEnabled(false);
      this.jMenuItemKlasse.setEnabled(false);
      this.jMenuItemPackage.setEnabled(false);
      this.jMenuItemSequence.setEnabled(false);
      this.jMenuItemUseCase.setEnabled(false);
      this.jMenuItemCondition.setEnabled(false);
      this.jButtonERModel.setEnabled(true);
      this.jMenuItemERModel.setEnabled(true);
    }
    else if(nd.type.equals("uml"))
    {
      this.type = "uml";
      this.jButtonActivity.setEnabled(true);
      this.jButtonCollaboration.setEnabled(true);
      this.jButtonKlasse.setEnabled(true);
      this.jButtonPackage.setEnabled(true);
      this.jButtonSequence.setEnabled(true);
      this.jButtonUseCase.setEnabled(true);
      this.jButtonCondition.setEnabled(true);
      this.jMenuItemActivity.setEnabled(true);
      this.jMenuItemCollaboration.setEnabled(true);
      this.jMenuItemKlasse.setEnabled(true);
      this.jMenuItemPackage.setEnabled(true);
      this.jMenuItemSequence.setEnabled(true);
      this.jMenuItemUseCase.setEnabled(true);
      this.jMenuItemCondition.setEnabled(true);
      this.jButtonERModel.setEnabled(false);
      this.jMenuItemERModel.setEnabled(false);
    }
    else if(nd.type.equals("open"))
    {
      this.jMenuItemOeffnen_actionPerformed(null);
      open = true;
    }
  }


  /**
   * Schaltflächen und Menüeinträge des ausgewählten Diagrammtyps
   * werden aktiviert, alle anderen deaktiviert
   */
  public void testDiagram(String typ)
  {
    if(typ.equals("er"))
    {
      this.type = "er";
      this.jButtonActivity.setEnabled(false);
      this.jButtonCollaboration.setEnabled(false);
      this.jButtonKlasse.setEnabled(false);
      this.jButtonPackage.setEnabled(false);
      this.jButtonSequence.setEnabled(false);
      this.jButtonUseCase.setEnabled(false);
      this.jButtonCondition.setEnabled(false);
      this.jMenuItemActivity.setEnabled(false);
      this.jMenuItemCollaboration.setEnabled(false);
      this.jMenuItemKlasse.setEnabled(false);
      this.jMenuItemPackage.setEnabled(false);
      this.jMenuItemSequence.setEnabled(false);
      this.jMenuItemUseCase.setEnabled(false);
      this.jMenuItemCondition.setEnabled(false);
      this.jButtonERModel.setEnabled(true);
      this.jMenuItemERModel.setEnabled(true);
    }
    else if(typ.equals("uml"))
    {
      this.type = "uml";
      this.jButtonActivity.setEnabled(true);
      this.jButtonCollaboration.setEnabled(true);
      this.jButtonKlasse.setEnabled(true);
      this.jButtonPackage.setEnabled(true);
      this.jButtonSequence.setEnabled(true);
      this.jButtonUseCase.setEnabled(true);
      this.jButtonCondition.setEnabled(true);
      this.jMenuItemActivity.setEnabled(true);
      this.jMenuItemCollaboration.setEnabled(true);
      this.jMenuItemKlasse.setEnabled(true);
      this.jMenuItemPackage.setEnabled(true);
      this.jMenuItemSequence.setEnabled(true);
      this.jMenuItemUseCase.setEnabled(true);
      this.jMenuItemCondition.setEnabled(true);

      this.jButtonERModel.setEnabled(false);
      this.jMenuItemERModel.setEnabled(false);

    }

  }

  /**
   * Speichern des Diagrammes. Ist noch kein Dateiname vorhanden, öffnet
   * sich das Dialogfenster für "Speichern unter"
   */
  void jButtonSave_actionPerformed(ActionEvent e)
  {
    this.jMenuItemSave_actionPerformed(e);
      //dviewer.requestFocus();
  }

  /**
   * Öffnen des Dialogfensters zum Laden einer Datei
   */
  void jButtonOpen_actionPerformed(ActionEvent e) {
    jMenuItemOeffnen_actionPerformed(e);
  }

  /**
   * Entfernen des aktuell markierten Diagrammelementes
   */
  void jButtonDelete_actionPerformed(ActionEvent e)
  {
    jMenuItemLoeschen_actionPerformed(e);
  }

  /**
   * Öffnen des Dialog-Fensters für Sequenzdiagramme (über Schalfläche)
   */
  void jButtonSequence_actionPerformed(ActionEvent e)
  {
    if(sdlg == null)
    {
      sdlg = new Sequence_Dialog(this);
      sdlg.setLocation(600, 500);
      sdlg.show();
      sdlg_open = true;
    }
    else if(!sdlg_open)
    {
      sdlg.show();
      sdlg_open = true;
    }
  }

  /**
   * Öffnen des Dialog-Fensters für Sequenzdiagramme (über Menü)
   */
  void jMenuItemSequence_actionPerformed(ActionEvent e)
  {
    if(sdlg == null)
    {
      sdlg = new Sequence_Dialog(this);
      sdlg.setLocation(600, 600);
      sdlg.show();
      sdlg_open = true;
    }
    else if(!sdlg_open)
    {
      sdlg.show();
      sdlg_open = true;
    }
      //dviewer.requestFocus();
  }


  /**
   * Spiegeln des markierten Diagrammelementes
   */
  void jButtonMirror_actionPerformed(ActionEvent e)
  // Kann das ausgewählte Objekt gespiegelt werden?
  {
    if(dviewer.diagram.selection != null)
    {
      try {
        if (dviewer.diagram.selection.getClass().equals(Class.forName(
            "dgrams.Partition"))
            ||
            dviewer.diagram.selection.getClass().equals(Class.forName("dgrams.Generalization"))) {
          dviewer.diagram.selection.mirror = !dviewer.diagram.selection.mirror;
          dviewer.diagram.repaint();
        }
        else
        {
          showMsg("Spiegeln nicht möglich", "Das ausgewählte Objekt kann nicht gespiegelt werden.");
        }
      } catch (Exception ex)
      {
        ex.printStackTrace();
      }
    }
    else
    {
      showMsg("Spiegeln nicht möglich", "Wählen Sie ein Objekt aus, das gespiegelt werden kann.");
    }
    dviewer.requestFocus();
  }

  /**
   * Öffnen des Dialogfensters für Aktivitätsdiagramme (über Schaltfläche)
   */
  void jButtonActivity_actionPerformed(ActionEvent e) {
    if(adlg == null)
    {
      adlg = new Activity_Dialog(this);
      adlg.setLocation(600, 600);
      adlg.show();
      adlg_open = true;
    }
    else if(!adlg_open)
    {
      adlg.show();
      adlg_open = true;
    }
  }


  /**
   * Öffnen des Dialogfensters für Aktivitätsdiagramme (über Menü)
   */
  void jMenuItemActivity_actionPerformed(ActionEvent e)
  {
    if(adlg == null)
    {
      adlg = new Activity_Dialog(this);
      adlg.setLocation(600, 600);
      adlg.show();
      adlg_open = true;
    }
    else if(!adlg_open)
    {
      adlg.show();
      adlg_open = true;
    }
  }


  /**
   * Öffnen des Dialogfensters für Kollaborationsdiagramme (über Schaltfläche)
   */
  void jButtonCollaboration_actionPerformed(ActionEvent e) {
    if(codlg == null)
    {
      codlg = new Collaboration_Dialog(this);
      codlg.setLocation(600, 600);
      codlg.show();
      codlg_open = true;
    }
    else if(!codlg_open)
    {
      codlg.show();
      codlg_open = true;
    }
  }

  /**
   * Öffnen des Dialogfensters für Kollaborationsdiagramme (über Menü)
   */
  void jMenuItemCollaboration_actionPerformed(ActionEvent e) {
    if(codlg == null)
    {
      codlg = new Collaboration_Dialog(this);
      codlg.setLocation(600, 600);
      codlg.show();
      codlg_open = true;
    }
    else if(!codlg_open)
    {
      codlg.show();
      codlg_open = true;
    }
  }


  /**
   * Öffnen des Dialogfensters für Zustandsdiagramme (über Schaltfläche)
   */
  void jButtonCondition_actionPerformed(ActionEvent e)
  {
    if(condlg == null)
    {
      condlg = new Condition_Dialog(this);
      condlg.setLocation(600, 450);
      condlg.show();
      condlg_open = true;
    }
    else if(!condlg_open)
    {
      condlg.show();
      condlg_open = true;
    }
  }



  /**
   * Öffnen des Dialogfensters für Zustandsdiagramme (über Menü)
   */
  void jMenuItemCondition_actionPerformed(ActionEvent e) {
    if(condlg == null)
    {
      condlg = new Condition_Dialog(this);
      condlg.setLocation(600, 450);
      condlg.show();
      condlg_open = true;
    }
    else if(!condlg_open)
    {
      condlg.show();
      condlg_open = true;
    }
  }

  /**
   * Aktivieren des Flags polyline der Klasse DiagramViewer zum
   * Zeichnen verzweigter Linien
   * (Abfrage in DiagramViewer)
   */
  void jButtonPoly_actionPerformed(ActionEvent e)
  {
    dviewer.polyline = true;
    dviewer.line = false;
    dviewer.scale = false;
  }

  /**
   * Öffnen der Hilfedatei in eigenem Dialogfenster (über Menü)
   */
  void jMenuItemDoku_actionPerformed(ActionEvent e)
  {
    if(!helpdlg_open){
      HelpDialog hDlg = new HelpDialog(this, "HILFE", false);
      hDlg.setSize(470, 300);
      hDlg.show();
      helpdlg_open = true;
    }
  }



  /**
   * Öffnen der Hilfedatei in eigenem Dialogfenster (über Schaltfläche)
   */
  void jButtonHelp_actionPerformed(ActionEvent e)
  {
    if(!helpdlg_open){
          HelpDialog hDlg = new HelpDialog(this, "Hilfe", false);
          hDlg.setSize(800, 600);
          hDlg.show();
          helpdlg_open = true;
    }
  }

  /**
   * Speichern eines Diagrammes. Wurde das Diagramm noch nicht gesichert,
   * öffnet sich das Dialogfenster "Speichern unter"
   */
  void jMenuItemSave_actionPerformed(ActionEvent e)
  {
    if(filename != null && !filename.equals("")
       && (filename.endsWith("png") || filename.endsWith("xml")))
    {
      SaveDialog sd = new SaveDialog(this, filename);
      //sd.hide();
    }
    else
    {
      jMenuItemSaveAs_actionPerformed(e);
    }
    shapes = dviewer.diagram.getShapes().size();
    links = dviewer.diagram.getLinks().size();
  }

  /**
   * Abfrage, ob das aktuelle Diagramm gespeichert werden soll.
   * Optionen: OK, Nein, Abbrechen
   */
  public void saveQuestion(ActionEvent e)
  {
    int option = JOptionPane.showConfirmDialog(this, "Soll das aktuelle Diagramm gespeichert werden?",
                                  "Diagramm sichern", JOptionPane.YES_NO_CANCEL_OPTION);
    if(option == JOptionPane.OK_OPTION)
    {
      this.jMenuItemSaveAs_actionPerformed(e);
    }
    else if(option == JOptionPane.CANCEL_OPTION)
    {
      this.cancel = true;
    }
  }


  /**
   * Das ganze Diagramm, also alle Elemente, markieren.
   */
  void jMenuItemAll_actionPerformed(ActionEvent e)
  {
    dviewer.diagram.selectAll();
    dviewer.repaint();
  }


  /**
   * Zeichnen eines UCL-Kommentars
   */
  void jButtonUCL_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(dviewer.diagram, "OCLComment");
    cp.execute(as);
    repaint();
    dviewer.requestFocus();
  }

  /**
   * Zeichnen eines Textfeldes
   */
  void jButtonText2_actionPerformed(ActionEvent e)
  {
    AddShape as = new AddShape(dviewer.diagram, "Text");
    cp.execute(as);
    repaint();
    dviewer.requestFocus();
  }
}
