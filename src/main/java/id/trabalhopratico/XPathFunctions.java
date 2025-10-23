/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package id.trabalhopratico;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.sf.saxon.s9api.DocumentBuilder;
import net.sf.saxon.s9api.Processor;
import net.sf.saxon.s9api.SaxonApiException;
import net.sf.saxon.s9api.XPathCompiler;
import net.sf.saxon.s9api.XPathSelector;
import net.sf.saxon.s9api.XdmItem;
import net.sf.saxon.s9api.XdmNode;
import net.sf.saxon.s9api.XdmValue;

/**
 *
 * @author abs
 */
public class XPathFunctions {

    static XdmValue executaXpath(String xp, String xmlFile) throws SaxonApiException {
        XdmValue resultado = null;
        File f = new File(xmlFile);
        if (f.exists()) {
            Processor proc = new Processor(false);
            XPathCompiler xpath = proc.newXPathCompiler();

            DocumentBuilder builder = proc.newDocumentBuilder();

            XdmNode xml = builder.build(new File(xmlFile));
            XPathSelector selector = xpath.compile(xp).load();

            selector.setContextItem(xml);
            resultado = selector.evaluate();
        }
        return resultado;
    }

    static ArrayList<String> listaResultado(XdmValue lista) {
        if (lista != null) {
            ArrayList<String> resultList = new ArrayList<>();
            System.out.println("RESULTADO DA PESQUISA XPATH:");
            for (XdmItem item : lista) {
                resultList.add(item.getStringValue());
            }
            return resultList;
        }
        else
            return null;
    }
    private static String getSingleValue(String xpathExpr) throws SaxonApiException {
        XdmValue result = XPathFunctions.executaXpath(xpathExpr, "pais.xml");
        return (result.size() > 0) ? result.itemAt(0).getStringValue() : "N/A";
    }

    private static String getMultipleValues(String xpathExpr) throws SaxonApiException {
        XdmValue result = XPathFunctions.executaXpath(xpathExpr, "pais.xml");
        if (result.size() == 0) return "N/A";

        StringBuilder sb = new StringBuilder();
        for (XdmItem item : result) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(item.getStringValue());
        }
        return sb.toString();
    }

    static ArrayList<String> pesquisa_nome_pais(String nome) throws SaxonApiException {
        ArrayList<String> resultados = new ArrayList<>();

        String base = "//pais[contains(@nome, '" + nome + "')]";

        resultados.add("Nome: " + getSingleValue(base + "/@nome"));
        resultados.add("Capital: " + getSingleValue(base + "/capital/text()"));
        resultados.add("Continente: " + getSingleValue(base + "/continente/text()"));
        resultados.add("Área: " + getSingleValue(base + "/area/text()"));
        resultados.add("População: " + getSingleValue(base + "/populacao/text()"));
        resultados.add("Densidade: " + getSingleValue(base + "/densidade/text()"));
        resultados.add("Presidente: " + getSingleValue(base + "/presidente/text()"));
        resultados.add("Link: " + getSingleValue(base + "/link/text()"));
        resultados.add("Casos COVID: " + getSingleValue(base + "/casoscovid/text()"));

        resultados.add("Línguas: " + getMultipleValues(base + "/linguas/lingua/text()"));
        resultados.add("Religiões: " + getMultipleValues(base + "/religioes/religiao/text()"));
        resultados.add("Cidades Importantes: " + getMultipleValues(base + "/cidadesimportantes/cidade/text()"));
        resultados.add("Países Fronteira: " + getMultipleValues(base + "/paisesfronteira/pais/text()"));

        return resultados;
    }
    
    static String pesquisa_cidades(String nome) throws SaxonApiException {

        String resultados;

        String base = "//pais[contains(@nome, '" + nome + "')]";
        resultados="Cidades Importantes: " + getMultipleValues(base + "/cidadesimportantes/cidade/text()");
        return resultados;
    }
    
    static String pesquisa_paises_habitantes(int valor) throws SaxonApiException {
        String resultados;

        String base = "//pais[populacao > " + valor +"]";
        resultados="Paises: " + getMultipleValues(base + "/@nome");
        return resultados;
    }
    
    static String pesquisa_paises_religiao(String nome) throws SaxonApiException {
        String resultados;

        String base = "//pais[religioes/religiao[contains(text(), '" + nome + "')]]";
        resultados = "Países: " + getMultipleValues(base + "/@nome");
        return resultados;
    }
    
    static String pesquisa_capitais() throws SaxonApiException{
        String resultados;
        String base = "//pais";
        resultados = "Capitais: " + getMultipleValues(base + "/capital/text()");
        return resultados;
    }
    
    static String pesquisa_covid(int min, int max) throws SaxonApiException{
        String resultados;
        String base = "//pais[casoscovid < " + max + " and casoscovid > " + min + "]";
        resultados = "Países: " + getMultipleValues(base + "/@nome");
        return resultados;
    }
    
    static String pesquisa_continente(String nome) throws SaxonApiException{
        String resultados;
        String base = "//pais[contains(continente, '" + nome + "')]";
        resultados = "Países: " + getMultipleValues(base + "/@nome");
        return resultados;
    }
    

}
