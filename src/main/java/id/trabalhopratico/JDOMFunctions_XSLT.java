/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package id.trabalhopratico;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.jdom2.DocType;
import org.jdom2.Document;
import org.jdom2.transform.XSLTransformException;
import org.jdom2.transform.XSLTransformer;

/**
 *
 * @author abs
 */
public class JDOMFunctions_XSLT {
    
      /* Não permitte Transformações para TXT method="text"*/
  public static Document transformaDocumento(Document XMLdoc, String xmlFile, String xslFile){
        
      try{    
           DocType d = XMLdoc.getDocType();
           if(d!=null){
               XMLdoc.setDocType(null);
               XMLJDomFunctions.escreverDocumentoParaFicheiro(XMLdoc, xmlFile);
               XMLdoc=XMLJDomFunctions.lerDocumentoXML(xmlFile);
           }
           XSLTransformer transformer = new XSLTransformer(xslFile);
           Document doc2 = transformer.transform(XMLdoc);
           if(doc2 == null) System.out.println("Null");
           return doc2;
        }
        catch  (XSLTransformException ex) {
            Logger.getLogger(JDOMFunctions_XSLT.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
  }
  
  
    /* Também perimte Transformações para TXT method="text"
       Não cria objeto DOM Document
       Cria diretamente em disco o ficheiro da transformação*/
    public static void transformaDocumento2(String xmlFile,String xslFile, String sOutFile)
    {
        try{
            BufferedReader br = new BufferedReader(new FileReader(xmlFile));
            String         sLine;
            StringBuilder   sBuffer = new StringBuilder();
            while ( (sLine = br.readLine()) != null ) 
                sBuffer.append(sLine).append("\n");
            String sXML = sBuffer.toString();
            TransformerFactory tFactory = TransformerFactory.newInstance();
            Transformer transformer = tFactory.newTransformer(new StreamSource(xslFile));
            transformer.transform(new StreamSource(new StringReader(sXML)),
                                  new StreamResult(new FileOutputStream(sOutFile)));
        }
        catch(IOException | TransformerException ex){
            Logger.getLogger(JDOMFunctions_XSLT.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }    
    
    public static boolean BandeirasFotosTabela() throws IOException {
            Document doc = XMLJDomFunctions.lerDocumentoXML("pais.xml");
                if (doc != null) {
                    Document novo = JDOMFunctions_XSLT.transformaDocumento(doc, "pais.xml", "HtmlBandeirasFotos.xsl");
                    XMLJDomFunctions.escreverDocumentoParaFicheiro(novo, "BandeirasFotos.html");
                    String url = "BandeirasFotos.html";
                    File htmlFile = new File(url);
                    try {
                        Desktop.getDesktop().browse(htmlFile.toURI());
                    } catch (IOException ex) {
                        Logger.getLogger(Frame.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    return true;
                }

                return false;
        }
    
    public static boolean presidentesHtml(){
            Document doc = XMLJDomFunctions.lerDocumentoXML("pais.xml");
                if (doc != null) {
                    Document novo = JDOMFunctions_XSLT.transformaDocumento(doc, "pais.xml", "HtmlPresidentes.xsl");
                    XMLJDomFunctions.escreverDocumentoParaFicheiro(novo, "Presidentes.html");
                    String url = "Presidentes.html";
                    File htmlFile = new File(url);
                    try {
                        Desktop.getDesktop().browse(htmlFile.toURI());
                    } catch (IOException ex) {  
                        Logger.getLogger(Frame.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    return true;
                }

                return false;
        }
    
        public static boolean areasTxt() {
            try {
                transformaDocumento2("pais.xml", "areas.xsl", "areas.txt");
                return true;
            } catch (Exception ex) {
                Logger.getLogger(JDOMFunctions_XSLT.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }

        public static boolean estatisticasHtml() {
            Document doc = XMLJDomFunctions.lerDocumentoXML("pais.xml");
                if (doc != null) {
                    Document novo = JDOMFunctions_XSLT.transformaDocumento(doc, "pais.xml", "estatisticas.xsl");
                    XMLJDomFunctions.escreverDocumentoParaFicheiro(novo, "Estatisticas.html");
                    String url = "Estatisticas.html";
                    File htmlFile = new File(url);
                    try {
                        Desktop.getDesktop().browse(htmlFile.toURI());
                    } catch (IOException ex) {  
                        Logger.getLogger(Frame.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    return true;
                }

                return false;
        }
}
