package dgrams;

/**
 * <p>Überschrift: Dgrams - Editor zur eER-/UML-Modellierung</p>
 * <p>Beschreibung: Modellierungswerkzeuge für eER- und UML-Diagramme</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Organisation: </p>
 * @author Anika Otten
 * @version 1.0
 */

import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.geom.*;
import javax.xml.parsers.*;
import org.xml.sax.*;
import org.w3c.dom.*;

/**
 * Mittels dieser Klasse kann eine von "Dgrams" erstelle xml-Datei geparst
 * werden und in den Editor geladen werden. Das geladene Diagramm kann dann
 * beliebig weiter bearbeitet werden.
 */

public class XMLLoader {


  private static final String SHAPE_TAG = "shape";
  private static final String TYPE_TAG = "type";
  private static final String DTYPE_TAG = "dtype";
  private static final String TITLE_TAG = "title";
  private static final String LOCATION_TAG = "location";
  private static final String SIZE_TAG = "size";
  private static final String PRIMARY_TAG = "primary";
  private static final String LINK_TAG = "link";
  private static final String BEGIN_TAG = "begin";
  private static final String END_TAG = "end";
  private static final String ARROW_TAG = "arrow";
  private static final String DASHED_TAG = "dashed";
  private static final String XVALUE_TAG = "xvalue";
  private static final String YVALUE_TAG = "yvalue";
  private static final String TEXTBOUNDS_TAG = "textbounds";
  private static final String WIDTH_TAG = "width";
  private static final String HEIGHT_TAG = "height";
  private static final String IMAGE_TAG = "image";
  private static final String ATTRIBUTELIST_TAG = "attributelist";
  private static final String METHODLIST_TAG = "methodlist";
  private static final String METHOD_TAG = "method";
  private static final String ATTRIBUTE_TAG = "attribute";
  private static final String STEREOTYPE_TAG = "stereotype";
  private static final String FEATURE_TAG = "feature";
  private static final String POINTS_TAG = "points";
  private static final String MULTIPLICITY_TAG = "multiplicity";
  private static final String MBEGIN_TAG = "mbegin";
  private static final String MEND_TAG = "mend";
  private static final String SET_TAG = "set";
  private static final String OPTIONAL_TAG = "optional";
  private static final String VERTICAL_TAG = "vertical";
  private static final String MULTI_TAG = "multi";
  private static final String OBJECT_TAG = "object";
  private static final String QUALI_TAG = "quali";
  private static final String LEFT_TAG = "left";
  private static final String RIGHT_TAG = "right";
  private static final String LIFE_TAG = "life";
  private static final String ROLES_TAG = "roles";
  private static final String ROLEBEGIN_TAG = "rolebegin";
  private static final String ROLEEND_TAG = "roleend";
  String dtype;

  private Document document;
  Diagram diagram;

  public XMLLoader()
  {
  }

  public XMLLoader(File f, Diagram diagram)
  {
    document = getDocument(f);
    this.diagram = diagram;
  }

  /**
   * Parsen eines XML-Dokumentes und Rückgabe als Baumstruktur
   * @param f zu parsende Datei
   * @return XML-Baum der Datei
   */
  public Document getDocument(File f)
  {
    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
    Document document = null;
    try {
      DocumentBuilder builder = factory.newDocumentBuilder();
      document = builder.parse(f);
    }catch(Exception e)
    {
      e.printStackTrace();
    }
    return document;
  }

  /**
   * liefert den Wert eines Tags als String
   */
  private String getTagValue(Element root, String tagName)
  {
    String returnString = "";
    NodeList list = root.getElementsByTagName(tagName);
    for (int loop = 0; loop < list.getLength(); loop++) {
      Node node = list.item(0);
      if (node != null) {
        Node child = node.getFirstChild();
        if ((child != null) && child.getNodeValue() != null) {
          return child.getNodeValue();
        }
      }
    }
    return returnString;
  }

  /**
   * Laden einer PNG-Grafik
   * @return URL der Grafik
   * @throws Exception
   */
  public String loadImage() throws Exception
  {
    Element root = document.getDocumentElement();
    String image = getTagValue(root, IMAGE_TAG);
    return image;
  }

  /**
   * String, in dem Vector-Elemente zusammengefaßt sind,
   * wird wieder in Vector-Objekt konvertiert
   * @param temp
   * @return
   */
  public Vector convertString(String temp)
  {
    String old = temp.substring(1, temp.length()-1);
    Vector converted = new Vector();
    StringTokenizer st = new StringTokenizer(old, ",");
    int index = 0;
    while(st.hasMoreTokens())
    {
      if(index < 4)
        converted.add(st.nextToken());
      else
        converted.add((Boolean.valueOf(st.nextToken().trim())));
      index++;
    }
    return converted;
  }

  /**
   * laden aller Shape-Objekte, die abgespeichert wurden
   * @return Vector-Objekt mit allen Shape-Objekten
   * @throws Exception
   */
  public Vector loadShapes() throws Exception
  {
    Vector shapes = new Vector();
    Element root = document.getDocumentElement();
    dtype = getTagValue(root, DTYPE_TAG);
    NodeList list = root.getElementsByTagName(SHAPE_TAG);
    for(int listcount = 0; listcount < list.getLength(); listcount++)
    {
      Element shapeElement = (Element) list.item(listcount);
      String type = getTagValue(shapeElement, TYPE_TAG);  // Typ: welche Unterklasse von Shape
      String title = checkChars(getTagValue(shapeElement, TITLE_TAG)); // Titel
      String primary = getTagValue(shapeElement, PRIMARY_TAG); // Primärschlüssel
      Point location = null;
      Point size = null;
      Rectangle rec = null;
      Shape shape = (Shape)Class.forName(type).newInstance(); // Erzeugen des Shape-Objekts

      NodeList location_list = shapeElement.getElementsByTagName(LOCATION_TAG);
      for(int location_count = 0; location_count < location_list.getLength(); location_count++)
      {
        Element locationElement = (Element) location_list.item(location_count);
        int x = (int)Double.parseDouble(getTagValue(locationElement, XVALUE_TAG)); // location.x
        int y = (int)Double.parseDouble(getTagValue(locationElement, YVALUE_TAG)); // location.y
        location = new Point(x, y);
      }
      NodeList size_list = shapeElement.getElementsByTagName(SIZE_TAG);
      for(int size_count = 0; size_count < size_list.getLength(); size_count++)
      {
        Element sizeElement = (Element) size_list.item(size_count);
        int x = (int)Double.parseDouble(getTagValue(sizeElement, XVALUE_TAG)); // size.x
        int y = (int)Double.parseDouble(getTagValue(sizeElement, YVALUE_TAG)); // size.y
        size = new Point(x, y);
      }

      if(type.equals("dgrams.ClassObject"))
         //bei vorliegendem Objekt handelt es sich um eine Klasse,
         //deswegen müssen Methoden und Attribute mit beachtet werden
      {
        NodeList attr_list = shapeElement.getElementsByTagName(ATTRIBUTELIST_TAG);
        Vector attrlist = new Vector();
        for(int attr_count = 0; attr_count < attr_list.getLength(); attr_count++)
        {
          Element attrElement = (Element) attr_list.item(attr_count);
          NodeList attrs = attrElement.getElementsByTagName(ATTRIBUTE_TAG);
          for(int i = 0; i < attrs.getLength(); i++)
          {
            String temp = attrs.item(i).getFirstChild().getNodeValue();
            Vector converted = checkChars(convertString(temp));
            attrlist.add(converted);
          }
        }
        ((ClassObject)shape).attributes = attrlist;

        NodeList method_list = shapeElement.getElementsByTagName(METHODLIST_TAG);
        Vector methodlist = new Vector();
        for(int method_count = 0; method_count < method_list.getLength(); method_count++)
        {
          Element methodElement = (Element) method_list.item(method_count);
          NodeList methods = methodElement.getElementsByTagName(METHOD_TAG);
          for(int i = 0; i < methods.getLength(); i++)
          {
            String temp = methods.item(i).getFirstChild().getNodeValue();
            Vector converted = checkChars(convertString(temp));
            methodlist.add(converted);
          }
        }
        ((ClassObject)shape).methods = methodlist;
        String st = checkChars(getTagValue(shapeElement, STEREOTYPE_TAG)); // Stereotyp
        String ft = checkChars(getTagValue(shapeElement, FEATURE_TAG)); // Merkmal
        ((ClassObject)shape).stereotype = st;
        ((ClassObject)shape).feature = ft;
        String object = getTagValue(shapeElement, OBJECT_TAG); // Objekt
        ((ClassObject)shape).setObject(Boolean.valueOf(object).booleanValue());
        String multi = getTagValue(shapeElement, MULTI_TAG); // Multiobjekt
        ((ClassObject)shape).setMulti(Boolean.valueOf(multi).booleanValue());
        String quali = checkChars(getTagValue(shapeElement, QUALI_TAG)); // Qualifizierer
        ((ClassObject)shape).setQuali(quali);
      }
      if(type.equals("dgrams.Package"))
      //bei vorliegendem Objekt handelt es sich um ein Paket,
      //deswegen müssen Attribute mit beachtet werden
      {
        NodeList attr_list = shapeElement.getElementsByTagName(
            ATTRIBUTELIST_TAG);
        Vector attrlist = new Vector();
        for (int attr_count = 0; attr_count < attr_list.getLength(); attr_count++) {
          Element attrElement = (Element) attr_list.item(attr_count);
          NodeList attrs = attrElement.getElementsByTagName(ATTRIBUTE_TAG);
          for (int i = 0; i < attrs.getLength(); i++) {
            String temp = attrs.item(i).getFirstChild().getNodeValue();
            Vector converted = checkChars(convertString(temp));
            attrlist.add(converted);
          }
        }
        ((Package)shape).attributes = attrlist;
      }
      if(type.equals("dgrams.Condition"))
      //bei vorliegendem Objekt handelt es sich um einen Zustand,
      //deswegen müssen Methoden und Attribute mit beachtet werden
      {
        NodeList attr_list = shapeElement.getElementsByTagName(
            ATTRIBUTELIST_TAG);
        Vector attrlist = new Vector();
        for (int attr_count = 0; attr_count < attr_list.getLength(); attr_count++) {
          Element attrElement = (Element) attr_list.item(attr_count);
          NodeList attrs = attrElement.getElementsByTagName(ATTRIBUTE_TAG);
          for (int i = 0; i < attrs.getLength(); i++) {
            String temp = attrs.item(i).getFirstChild().getNodeValue();
            Vector converted = checkChars(convertString(temp));
            attrlist.add(converted);
          }
        }
        ( (Condition) shape).attributes = attrlist;

        NodeList method_list = shapeElement.getElementsByTagName(METHODLIST_TAG);
        Vector methodlist = new Vector();
        for (int method_count = 0; method_count < method_list.getLength();
             method_count++) {
          Element methodElement = (Element) method_list.item(method_count);
          NodeList methods = methodElement.getElementsByTagName(METHOD_TAG);
          for (int i = 0; i < methods.getLength(); i++) {
            String temp = methods.item(i).getFirstChild().getNodeValue();
            Vector converted = checkChars(convertString(temp));
            methodlist.add(converted);
          }
        }
        ( (Condition) shape).methods = methodlist;
      }
      if(type.equals("dgrams.ControlFocus"))
      {
       String end = getTagValue(shapeElement, END_TAG); // Ende des Lebenszyklus
       ((ControlFocus)shape).setEnd(Boolean.valueOf(end).booleanValue());
       String vertical = getTagValue(shapeElement, VERTICAL_TAG); // vertikale Ausrichtung
       ((ControlFocus)shape).setVertical(Boolean.valueOf(vertical).booleanValue());
      }
      if(type.equals("dgrams.SeqObject"))
      {
        String feature = checkChars(getTagValue(shapeElement, FEATURE_TAG)); // Merkmal
        ((SeqObject)shape).setFeatures(feature);
      }
      if(type.equals("dgrams.Attribute"))
      {
        String set = getTagValue(shapeElement, SET_TAG); // mehrwertiges Attribut
        ((Attribute)shape).set = Boolean.valueOf(set).booleanValue();
      }
      shape.setTitle(title);
      shape.setLocation(location);
      shape.setSize(size.x, size.y);
      shape.setPrimary(Boolean.valueOf(primary).booleanValue());
      shapes.add(shape);
    }
    return shapes;
  }

  /**
   * laden aller Link-Objekte, die abgespeichert wurden
   * @return Vector-Objekt mit allen Link-Objekten
   * @throws Exception
   */
  public Vector loadLinks() throws Exception
  {
    Vector links = new Vector();
    Element root = document.getDocumentElement();
    NodeList list = root.getElementsByTagName(LINK_TAG);
    for(int listcount = 0; listcount < list.getLength(); listcount++)
    {
      Element linkElement = (Element) list.item(listcount);
      String type = getTagValue(linkElement, TYPE_TAG); // Link oder PolyLink
      String title = checkChars(getTagValue(linkElement, TITLE_TAG)); // Titel
      String dashed = getTagValue(linkElement, DASHED_TAG); // gestrichelt
      String primary = getTagValue(linkElement, PRIMARY_TAG); // Primärschlüssel
      String optional = getTagValue(linkElement, OPTIONAL_TAG); // optionales Attribut
      String left = getTagValue(linkElement, LEFT_TAG); // Leserichtung nach links
      String right = getTagValue(linkElement, RIGHT_TAG); // Leserichtung nach rechts
      String life = getTagValue(linkElement, LIFE_TAG); // Ende des Lebenszyklus
      int arrow = Integer.parseInt(getTagValue(linkElement, ARROW_TAG)); // Pfeiltyp
      Point begin = null;
      Point end = null;
      Rectangle rec = null;

      Link link = (Link)Class.forName(type).newInstance(); // neues Link-Objekt erzeugen


      NodeList begin_list = linkElement.getElementsByTagName(BEGIN_TAG);
      for(int begin_count = 0; begin_count < begin_list.getLength(); begin_count++)
      {
        Element beginElement = (Element) begin_list.item(begin_count);
        int x = (int)Double.parseDouble(getTagValue(beginElement, XVALUE_TAG)); // Anfangspunkt: x
        int y = (int)Double.parseDouble(getTagValue(beginElement, YVALUE_TAG)); // Anfangspunkt: y
        begin = new Point(x, y);
      }
      NodeList end_list = linkElement.getElementsByTagName(END_TAG);
      for(int end_count = 0; end_count < end_list.getLength(); end_count++)
      {

        Element endElement = (Element) end_list.item(end_count);
        int x = (int)Double.parseDouble(getTagValue(endElement, XVALUE_TAG)); // Endpunkt: x
        int y = (int)Double.parseDouble(getTagValue(endElement, YVALUE_TAG)); // Endpunkt: y
        end = new Point(x, y);
      }

      NodeList multiplicity_list = linkElement.getElementsByTagName(MULTIPLICITY_TAG);
      for(int multiplicity_count = 0; multiplicity_count < multiplicity_list.getLength(); multiplicity_count++)
      {
        Element multiplicityElement = (Element) multiplicity_list.item(multiplicity_count);
        String mbegin = checkChars(getTagValue(multiplicityElement, MBEGIN_TAG)); // Kardinalität Linienanfang
        String mend = checkChars(getTagValue(multiplicityElement, MEND_TAG)); // Kardinalität Linienende
        link.setMultiplicityBegin(mbegin);
        link.setMultiplicityEnd(mend);
      }

      NodeList roles_list = linkElement.getElementsByTagName(ROLES_TAG);
      for(int roles_count = 0; roles_count < roles_list.getLength(); roles_count++)
      {
        Element roleElement = (Element) roles_list.item(roles_count);
        String rbegin = checkChars(getTagValue(roleElement, ROLEBEGIN_TAG)); // Rolle Linienanfang
        String rend = checkChars(getTagValue(roleElement, ROLEEND_TAG)); // Rolle Linienende
        link.setRoleBegin(rbegin);
        link.setRoleEnd(rend);
      }


      link.diagram = this.diagram;
      link.setBegin(begin);
      link.setEnd(end);
      link.setTitle(title);
      link.setDashed(Boolean.valueOf(dashed).booleanValue());
      link.setPrimary(Boolean.valueOf(primary).booleanValue());
      link.setOptionality(Boolean.valueOf(optional).booleanValue());
      link.setLeft(Boolean.valueOf(left).booleanValue());
      link.setRight(Boolean.valueOf(right).booleanValue());
      link.setLife(Boolean.valueOf(life).booleanValue());
      link.setArrow(arrow);


      if(type.equals("dgrams.PolyLink"))
      {
        NodeList points_list = linkElement.getElementsByTagName(POINTS_TAG);
        Vector pointslist = new Vector();
        for (int points_count = 0; points_count < points_list.getLength();
             points_count++)
        {
          Element pointsElement = (Element) points_list.item(points_count);
          NodeList ptsx = pointsElement.getElementsByTagName(XVALUE_TAG);
          NodeList ptsy = pointsElement.getElementsByTagName(YVALUE_TAG);
          int counter = 0;
          while(counter < ptsx.getLength())
          {
            int x = Integer.parseInt(ptsx.item(counter).getFirstChild().getNodeValue()); // Eckpunkt: x
            int y = Integer.parseInt(ptsy.item(counter).getFirstChild().getNodeValue()); // Eckpunkt: y
            pointslist.add(new Point(x, y));
            counter++;
          }
        }
        ((PolyLink)link).setPoints(pointslist);
      }
      links.add(link);
    }
    return links;

  }


  /**
   * Ersetzen von ";" durch "," in Vector-Objekt:
   * z.B. Parameterliste einer Methode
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
          if(c == ';')
          {
            new_s += ",";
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
   * Ersetzen von "°" durch "<" und
   * "§" durch ">". Vorgehensweise notwendig, um die Wohlgeformtheit
   * des XML-Dokumentes zu gewährleisten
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
        if(temp == '°')
        {
          newString = newString + "<";
        }
        else if(temp == '§')
        {
          newString = newString + ">";
        }
        else
        {
          newString = newString + Character.toString(temp);
        }
      }
      return newString;
  }

}