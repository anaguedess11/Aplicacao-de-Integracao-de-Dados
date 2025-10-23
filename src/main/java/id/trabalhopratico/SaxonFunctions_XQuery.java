/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package id.trabalhopratico;

import java.awt.Desktop;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.stream.StreamResult;
import net.sf.saxon.Configuration;
import net.sf.saxon.query.DynamicQueryContext;
import net.sf.saxon.query.StaticQueryContext;
import net.sf.saxon.query.XQueryExpression;
import net.sf.saxon.trans.XPathException;
import org.jdom2.Document;

/**
 *
 * @author abs
 */
public class SaxonFunctions_XQuery {

    public static void xQueryToText(String outputFile, String queryFile) throws XPathException, IOException{
        Configuration config = new Configuration();
        StaticQueryContext sqc = new StaticQueryContext(config);
        XQueryExpression exp = sqc.compileQuery(new FileReader(queryFile));
        DynamicQueryContext dynamicContext = new DynamicQueryContext(config);
        
        Properties props = new Properties();
        props.setProperty(OutputKeys.METHOD, "text");
        exp.run(dynamicContext, new StreamResult(new File(outputFile)), props);
    }
    
    public static void xQueryToHtml(String outputFile, String queryFile) throws XPathException, IOException{
        Configuration config = new Configuration();
        StaticQueryContext sqc = new StaticQueryContext(config);
        XQueryExpression exp = sqc.compileQuery(new FileReader(queryFile));
        DynamicQueryContext dynamicContext = new DynamicQueryContext(config);
       
        Properties props = new Properties();
        props.setProperty(OutputKeys.METHOD, "html");   
        exp.run(dynamicContext, new StreamResult(new File(outputFile)), props);
    }
    
    public static void xQueryToXml(String outputFile, String queryFile) throws XPathException, IOException{
        Configuration config = new Configuration();
        StaticQueryContext sqc = new StaticQueryContext(config);
        XQueryExpression exp = sqc.compileQuery(new FileReader(queryFile));
        DynamicQueryContext dynamicContext = new DynamicQueryContext(config);
       
        Properties props = new Properties();
        props.setProperty(OutputKeys.METHOD, "xml");
        exp.run(dynamicContext, new StreamResult(new File(outputFile)), props);
    }
    
    public static void escreverInputXML(String nomePais) {
        String conteudo = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                            "<entrada>\n" +
                            "  <nome>" + nomePais + "</nome>\n" +
                            "</entrada>";        
        try (FileWriter writer = new FileWriter("cidades.xml")) {
            writer.write(conteudo);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
    public static boolean listarCidades() {
        try {
            String ficheiroQuery = "cidades.xql"; // XQuery fixa que gera texto
            xQueryToText("cidadesListagem.txt", ficheiroQuery); // gera txt simples
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean listarFronteiras() {
        try {
            String ficheiroQuery = "HtmlFronteiras.xql"; // XQuery fixa que gera texto
            xQueryToHtml("Fronteiras.html", ficheiroQuery); 
            String url = "Fronteiras.html";
            File htmlFile = new File(url);
            try {
                Desktop.getDesktop().browse(htmlFile.toURI());
            } catch (IOException ex) {
                Logger.getLogger(Frame.class.getName()).log(Level.SEVERE, null, ex);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static Document top5Populosas() throws XPathException, IOException {
        SaxonFunctions_XQuery.xQueryToXml("top5Populosas.xml", "top5Populosas.xql");
        Document doc = XMLJDomFunctions.lerDocumentoXML("top5Populosas.xml");
        if(doc != null){
            return doc;
        }       
        return null;
    }
    
    public static Document continentes2Paises() throws XPathException, IOException {
        SaxonFunctions_XQuery.xQueryToXml("continentes2Paises.xml", "continentes2Paises.xql");
        Document doc = XMLJDomFunctions.lerDocumentoXML("continentes2Paises.xml");
        if(doc != null){
            return doc;
        }       
        return null;
    }

}
