package dgrams;

import javax.swing.JFileChooser;
import java.io.*;
import java.awt.Graphics;
import java.util.*;
import com.sun.media.jai.codec.*;
import com.sun.media.*;
import java.awt.*;
import java.awt.image.*;


import java.util.logging.*;

/**
 * Die Klasse SaveDialog erzeugt ein Dialog-Fenster zum Speichern des
 * aktuellen Diagramms als PNG-Grafik oder als XML-File
 */

public class SaveDialog extends JFileChooser

{
  View view;
  String name = "";

  public SaveDialog(View view) {
    super();
    this.view = view;
    this.setFileSelectionMode(this.FILES_ONLY);
    this.setMultiSelectionEnabled(false);
    if(view.filename != null && !view.filename.equals(""))
    {
      String filename = view.filename;
      this.setCurrentDirectory(new File(filename));
      String temp = null;
      String ct = "\\";
      for (int i = filename.length() - 1; i > 0; i--) {
        String c = filename.substring(i, i + 1);
        if (c.equals(ct)) {
          temp = filename.substring(0, i+1);
          this.setCurrentDirectory(new File(temp));
          i = 0;
        }
      }
    }
    else
    {
      this.setCurrentDirectory(new File("."));
      //view.filename = (this.getCurrentDirectory()).getPath();
    }
    ExampleFileFilter filter = new ExampleFileFilter();
    ExampleFileFilter filter2 = new ExampleFileFilter();
    filter.addExtension("xml");
    filter2.addExtension("png");
    this.setAcceptAllFileFilterUsed(false);
    this.setFileFilter(filter2);
    this.setFileFilter(filter);
    int returnVal = this.showSaveDialog(this.view);

    if(returnVal == JFileChooser.APPROVE_OPTION)
    {
       view.logger.log(Level.INFO, "Diagram is saved in: " +
            this.getSelectedFile().getName());
      this.name = this.getSelectedFile().getName();
      if(!this.name.endsWith("xml") && !this.name.endsWith("png"))
      {
        String selectedFilter = this.getFileFilter().getDescription();
        this.name = this.name + selectedFilter.substring(1, selectedFilter.length()-1);
      }
      if(view.filename == null || view.filename.equals(""))
        view.filename = this.getCurrentDirectory() + "\\" + this.name;
      else if(!view.filename.endsWith("png") && !view.filename.endsWith("xml"))
      {
        view.filename = view.filename + this.name;
      }
      view.setTitle(view.title +  view.filename);
      try
      {
        if(this.name.endsWith("xml"))
        {
          createFile(this.getCurrentDirectory());
        }
        else if(this.name.endsWith("png"))
        {
          createPNG(this.getCurrentDirectory());
        }
      }catch(IOException ioe)
      {
        view.logger.log(Level.SEVERE, "Error while creating file!", ioe);
      }
    }
    else
      view.cancel = false;
  }

  public SaveDialog(View view, String filename) {
     super();

     this.view = view;
     //this.setCurrentDirectory(new File(filename));
     try
     {
       if(filename.endsWith("xml"))
       {
         createFile(new File(filename));
       }
       else if(filename.endsWith("png"))
       {
         //name = "";
         createPNG(new File(filename));
       }
       else
         view.showMsg("Falsches Dateiformat", "Das Diagramm muss entweder als .xml oder als .png abgespeichert werden!");
       return;
     }catch(IOException ioe)
     {
       view.logger.log(Level.SEVERE, "Error while creating file!", ioe);
     }
   }



   /**
    * Erzeugen und Beschreiben eines neuen XML-Files zum Speichern
    * des aktuellen Diagrammes
    * @param file Datei zum Speichern
    * @throws IOException
    */
  public void createFile(File file) throws IOException
  {
    File f = null;
    if(!name.equals(""))
      f = new File(file.getPath() + "/" + name);
    else
      f = new File(file.getPath());
    FileWriter fw = new FileWriter(f);
    Vector shapes = view.dviewer.diagram.getShapes();
    Vector links = view.dviewer.diagram.getLinks();
    fw.write("<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>");
    fw.write("\n\n");
    fw.write("<diagram>\n");
    fw.write("<dtype>"+checkChars(view.type)+"</dtype>\n");
    if(view.dviewer.diagram.getImage() != null)
    {
      fw.write("<image>"+view.dviewer.diagram.getImage()+"</image>\n");
    }
    for(int shapecount = 0; shapecount < shapes.size(); shapecount++)
    // Erfassen aller Shape-Objekte, die im Diagramm enthalten sind
    {
      Shape shape = (Shape)shapes.elementAt(shapecount);
      fw.write("<shape>\n");
      fw.write("\t<type>"+checkChars(shape.getClass().getName())+"</type>\n");
      fw.write("\t<title>"+checkChars(shape.getTitle())+"</title>\n");
      fw.write("\t<location>\n");
      fw.write("\t\t<xvalue>"+shape.getLocation().getX()+"</xvalue>\n");
      fw.write("\t\t<yvalue>"+shape.getLocation().getY()+"</yvalue>\n");
      fw.write("\t</location>\n");
      fw.write("\t<size>\n");
      fw.write("\t\t<xvalue>"+shape.getSize().getX()+"</xvalue>\n");
      fw.write("\t\t<yvalue>"+shape.getSize().getY()+"</yvalue>\n");
      fw.write("\t</size>\n");
      if(shape.getClass().getName().equals("dgrams.ClassObject"))
      {
        fw.write("\t<attributelist>\n");
        for(int i = 0; i < ((ClassObject)shape).attributes.size(); i++)
        {
          fw.write("\t\t<attribute>"+checkChars((Vector)((ClassObject)shape).attributes.elementAt(i))+"</attribute>\n");
        }
        fw.write("\t</attributelist>\n");
        fw.write("\t<methodlist>\n");
        for(int i = 0; i < ((ClassObject)shape).methods.size(); i++)
        {
          fw.write("\t\t<method>"+checkChars((Vector)((ClassObject)shape).methods.elementAt(i))+"</method>\n");
        }
        fw.write("\t</methodlist>\n");
        fw.write("\t<stereotype>"+checkChars(((ClassObject)shape).stereotype)+"</stereotype>\n");
        fw.write("\t<feature>"+checkChars(((ClassObject)shape).feature)+"</feature>\n");
        fw.write("\t<multi>"+((ClassObject)shape).getMulti()+"</multi>\n");
        fw.write("\t<object>"+((ClassObject)shape).getObject()+"</object>\n");
        fw.write("\t<quali>"+checkChars(((ClassObject)shape).getQuali())+"</quali>\n");
      }
      if(shape.getClass().getName().equals("dgrams.Condition"))
      {
        fw.write("\t<attributelist>\n");
        for(int i = 0; i < ((Condition)shape).attributes.size(); i++)
        {
          fw.write("\t\t<attribute>"+checkChars((Vector)((Condition)shape).attributes.elementAt(i))+"</attribute>\n");
        }
        fw.write("\t</attributelist>\n");
        fw.write("\t<methodlist>\n");
        for(int i = 0; i < ((Condition)shape).methods.size(); i++)
        {
          fw.write("\t\t<method>"+checkChars((Vector)((Condition)shape).methods.elementAt(i))+"</method>\n");
        }
        fw.write("\t</methodlist>\n");
      }
      if(shape.getClass().getName().equals("dgrams.Package"))
      {
        fw.write("\t<attributelist>\n");
        for(int i = 0; i < ((Package)shape).attributes.size(); i++)
        {
          fw.write("\t\t<attribute>"+checkChars((Vector)((Package)shape).attributes.elementAt(i))+"</attribute>\n");
        }
        fw.write("\t</attributelist>\n");
      }
      if(shape.getClass().getName().equals("dgrams.ControlFocus"))
      {
        fw.write("\t<end>"+((ControlFocus)shape).getEnd()+"</end>\n");
        fw.write("\t<vertical>"+((ControlFocus)shape).getVertical()+"</vertical>\n");
      }
      if(shape.getClass().getName().equals("dgrams.SeqObject"))
      {
        fw.write("\t<feature>"+checkChars(((SeqObject)shape).getFeatures())+"</feature>\n");
      }
      if(shape.getClass().getName().equals("dgrams.Attribute"))
      {
        fw.write("\t<set>"+((Attribute)shape).set+"</set>\n");
      }
      fw.write("\t<primary>"+shape.getPrimary()+"</primary>\n");
      fw.write("</shape>\n\n");
    }
    for(int linkcount = 0; linkcount < links.size(); linkcount++)
      // Erfassen aller Link-Objekte, die im Diagramm enthalten sind
    {
      Link link = (Link)links.elementAt(linkcount);
      fw.write("<link>\n");
      fw.write("\t<type>"+checkChars(link.getClass().getName())+"</type>\n");
      String title = link.getTitle();
      fw.write("\t<title>"+checkChars(title)+"</title>\n");
      fw.write("\t<begin>\n");
      fw.write("\t\t<xvalue>"+link.getBegin().x+"</xvalue>\n");
      fw.write("\t\t<yvalue>"+link.getBegin().y+"</yvalue>\n");
      fw.write("\t</begin>\n");
      fw.write("\t<end>\n");
      fw.write("\t\t<xvalue>"+link.getEnd().x+"</xvalue>\n");
      fw.write("\t\t<yvalue>"+link.getEnd().y+"</yvalue>\n");
      fw.write("\t</end>\n");
      fw.write("\t<points>\n");
      if(link.getClass().getName().equals("dgrams.PolyLink"))
      {
        Vector points = ((PolyLink)link).getPoints();
        for(int i=0; i<points.size(); i++)
        {
          fw.write("\t\t<xvalue>"+((Point)((PolyLink)link).getPoints().elementAt(i)).x+
                   "</xvalue>\n");
          fw.write("\t\t<yvalue>"+((Point)((PolyLink)link).getPoints().elementAt(i)).y+
                   "</yvalue>\n");
        }
      }
      fw.write("\t</points>\n");
      fw.write("\t<multiplicity>\n");
      fw.write("\t\t<mbegin>"+checkChars(link.getMultiplicityBegin())+"</mbegin>\n");
      fw.write("\t\t<mend>"+checkChars(link.getMultiplicityEnd())+"</mend>\n");
      fw.write("\t</multiplicity>\n");
      fw.write("\t<roles>\n");
      fw.write("\t\t<rolebegin>"+checkChars(link.getRoleBegin())+"</rolebegin>\n");
      fw.write("\t\t<roleend>"+checkChars(link.getRoleEnd())+"</roleend>\n");
      fw.write("\t</roles>\n");
      fw.write("\t<arrow>"+link.getArrow()+"</arrow>\n");
      fw.write("\t<dashed>"+link.getDashed()+"</dashed>\n");
      fw.write("\t<primary>"+link.getPrimary()+"</primary>\n");
      fw.write("\t<optional>"+link.getOptionality()+"</optional>\n");
      fw.write("\t<left>"+link.getLeft()+"</left>\n");
      fw.write("\t<right>"+link.getRight()+"</right>\n");
      fw.write("\t<life>"+link.getLife()+"</life>\n");
      fw.write("</link>\n\n");
    }
    fw.write("</diagram>");
    fw.close();
    view.filename = f.getPath();
    view.setTitle(view.title + view.filename);
  }


 /**
  * Erzeugen einer PNG-Grafik aus dem Inhalt der Zeichenfläche
  */

  public void createPNG(File file) throws FileNotFoundException, IOException
  {
    // alle vorhandenen Markierungen vor dem Abspeichern entfernen
    view.dviewer.diagram.deselectAll();
    view.dviewer.diagram.repaint();
    calcSize(view.dviewer);
    File f = null;
    if(!name.equals(""))
      f = new File(file.getPath() + "/" + name);
    else
      f = new File(file.getPath());
    // erzeugen eines BufferedImage aus der Zeichenfläche
    Dimension dim = view.dviewer.getSize();
    BufferedImage image = new BufferedImage(dim.width, dim.height, BufferedImage.TYPE_4BYTE_ABGR);
    Graphics g = image.getGraphics();
    // Hintergrund ausfüllen
    g.setColor(new Color(0, 0, 0, 0));
    g.setFont(view.dviewer.getFont());
    g.fillRect(0, 0, dim.width, dim.height);
    view.dviewer.diagram.paint(g);
    g.dispose();
    // PNG-Codierung
    ImageEncodeParam encodeParam = null;
    String type = "PNG";
    encodeParam = new PNGEncodeParam.Palette();
    ((PNGEncodeParam.Palette)encodeParam).setBitDepth(2);
    ImageEncoder enc = ImageCodec.createImageEncoder(type, new FileOutputStream(f),
    encodeParam);
    enc.encode(image.getData(), image.getColorModel());
    enc.getOutputStream().close();
  }

  /**
   * Anpassen der Zeichenfläche, wenn die Zeichnung über den rechten oder
   * unteren Rand hinausgeht -> Einblenden von Scrollbars;
   * Nur so kann das komplette Diagramm erfaßt werden, wenn es größer als
   * die dargestellte Zeichenfläche ist
   * @param dviewer Zeichenfläche
   */
  public void calcSize(DiagramViewer dviewer)
  {
    Diagram diagram = dviewer.diagram;
    Dimension origin_size = dviewer.getSize();
    Point old = new Point(-1, -1);
    if(diagram.getImage() != null && !diagram.getImage().equals(""))
    {
      Image image = Toolkit.getDefaultToolkit().getImage(diagram.getImage());
      int w = image.getWidth(null);
      int h = image.getHeight(null);
      old.x = w;
      old.y = h;
    }
    for(int i = 0; i < diagram.getShapes().size(); i++)
    {
      Shape s = (Shape)diagram.getShapes().elementAt(i);
      Point temp = new Point(s.location.x + s.getSize().x,
                             s.location.y + s.getSize().y);
      if(temp.x > old.x)
        old.x = temp.x;
      if(temp.y > old.y)
        old.y = temp.y;
    }
    for(int i = 0; i < diagram.getLinks().size(); i++)
     {
       Link l = (Link)diagram.getLinks().elementAt(i);
       Vector brole = l.prepareRole(dviewer.getGraphics(), l.getRoleBegin());
       Vector erole = l.prepareRole(dviewer.getGraphics(), l.getRoleEnd());

       if(l.begin.x > old.x)
       {
         old.x = l.begin.x;
         if (brole.size() > 0) {
           old.x += brole.size() * dviewer.getGraphics().getFont().getSize();
         }
       }
       if(l.end.x > old.x)
       {
         old.x = l.end.x;
         if (erole.size() > 0) {
           old.x += erole.size() * dviewer.getGraphics().getFont().getSize();
         }
       }

       if(l.begin.y > old.y)
       {
         old.y = l.begin.y;
         if (brole.size() > 1) {
           old.y += brole.size() * dviewer.getGraphics().getFont().getSize();
         }
       }
       if(l.end.y > old.y)
       {
         old.y = l.end.y;
         if (erole.size() > 1) {
           old.y += erole.size() * dviewer.getGraphics().getFont().getSize();
         }
       }
       try{
         if(l.getClass().equals(Class.forName("dgrams.PolyLink")))
         {
           for(int j=0; j<((PolyLink)l).points.size(); j++)
           {
             Vector temp = ((PolyLink)l).points;
             Point actual = (Point)temp.elementAt(j);
             if(actual.x > old.x)
               old.x = actual.x;
             if(actual.y > old.y)
               old.y = actual.y;
           }
         }
       }catch(Exception e)
       {
         e.printStackTrace();
       }
     }
     dviewer.setSize(new Dimension(old.x+5, old.y+5));
  }



  /**
   * Ersetzen von "," durch ";", da die Vector-Elemente beim
   * Speichern als String mit Kommata abgetrennt werden. Alle anderen
   * Kommata würden das Vector-Objekt in weitere Elemente unterteilen.
   * Beim Parsen des Dokumentes müssen die Sonderzeichen wieder zurück
   * ersetzt werden.
   * @param vec
   * @return
   */
  public Vector checkChars(Vector vec)
  {
    Vector temp = new Vector();
    for(int i=0; i < vec.size(); i++)
    {
      if(!vec.elementAt(i).getClass().getName().equals("java.lang.Boolean"))
      {
         String s = (String)vec.elementAt(i);
         String new_s = "";
         for(int j=0; j < s.length(); j++)
         {
           char c = s.charAt(j);
           if(c == ',')
           {
             new_s += ";";
           }
           else
             new_s += Character.toString(c);
         }
         s = checkChars(new_s);
         temp.add(s);
      }
      else
        temp.add(vec.elementAt(i));
    }
    return temp;
  }


  /**
   * Ersetzen von "<" und ">" durch "°" und "§" zur
   * Sicherung der Wohlgeformtheit des XML-Dokuments.
   * Die Sonderzeichen müssen beim Parsen des Dokuments wieder
   * zurück ersetzt werden.
   * @param text
   * @return
   */
  public String checkChars(String text)
  {
    String oldString = text;
    String newString = "";
    for(int i=0; i < oldString.length(); i++)
    {
      char temp = oldString.charAt(i);
      if(temp == '<')
      {
        newString = newString + "°";
      }
      else if(temp == '>')
      {
        newString = newString + "§";
      }
      else
      {
        newString = newString + Character.toString(temp);
      }
    }
    return newString;
  }

}