/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package id.trabalhopratico;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import net.sf.saxon.s9api.SaxonApiException;
import net.sf.saxon.s9api.XdmValue;
import org.jdom2.Document;

/**
 *
 * @author analu
 */
public class TrabalhoPratico {

    public static void main(String[] args) throws IOException, SaxonApiException {
        /*String pais = "Suécia";
        System.out.println("Capital: " + Wrappers.obtem_capital(pais));
        System.out.println("Continente: " + Wrappers.obtem_continente(pais));
        System.out.println("Bandeira: "+ Wrappers.obtem_linkBandeira(pais));
        System.out.println("Linguas: " + Wrappers.obtem_linguas(pais));
        System.out.println("Chefe: " + Wrappers.obtem_presidenteEstado(pais));
        System.out.println("Religioes: " + Wrappers.obtem_religioes(pais));
        System.out.println("Cidades Importantes: " + Wrappers.obtem_cidadesImportantes(pais));
        System.out.println("Paises Fronteira: " + Wrappers.obtem_paisesFronteira(pais));
        System.out.println("Covid: " + Wrappers.obtem_casosCovid(pais));
        System.out.println("Area: " + Wrappers.obtem_obtemArea(pais));
        System.out.println("Populacao: " + Wrappers.obtem_obtemPopulacao(pais));
        System.out.println("Densidade: " + Wrappers.obtem_obtemDensidade(pais));
        
        Document doc = XMLJDomFunctions.lerDocumentoXML("pais.xml");
        Pais x = criaPais(pais);
        //doc = ModeloXML.adicionaPais(x, doc);
        doc = ModeloXML.removePais(pais, doc);
        
        XMLJDomFunctions.escreverDocumentoParaFicheiro(doc, "pais.xml");    */
        
        Frame x = new Frame();
        x.setVisible(true);
        //ValidarXML.validarDocumentoDTD("C:\\Users\\analu\\Documents\\Isec\\2ºANO\\2semestre\\ID\\trabalho prático\\TrabalhoPratico\\pais.xml", "C:/Users/analu/Documents/Isec/2ºANO/2semestre/ID/trabalho prático/TrabalhoPratico/paises.dtd");
          //  File ficheiro = new File("pais.xml");
        //System.out.println("Caminho absoluto: " + ficheiro.getAbsolutePath());

        //ValidarXML.validarDocumentoXSD("pais.xml", "pais.xsd");
    }
    
    
    public static Pais criaPais(String pais) throws IOException, SaxonApiException {
        String xp = "//pais[@nome='" + pais + "']";
        XdmValue res = XPathFunctions.executaXpath(xp, "pais.xml");
        if (res != null && res.size() > 0) {
            System.out.println("O país '" + pais + "' já existe no ficheiro. Não foi criado novamente.");
            return null; // Já existe, não criamos
        }
        String capital = Wrappers.obtem_capital(pais);
        String continente = Wrappers.obtem_continente(pais);
        String linkBandeira = Wrappers.obtem_linkBandeira(pais);
        ArrayList<String> linguas = Wrappers.obtem_linguas(pais);
        Long area = Wrappers.obtem_obtemArea(pais);
        Long populacao = Wrappers.obtem_obtemPopulacao(pais);
        Double densidade = Wrappers.obtem_obtemDensidade(pais);
        String presidenteEstado = Wrappers.obtem_presidenteEstado(pais);
        ArrayList<String> religioes = Wrappers.obtem_religioes(pais);
        ArrayList<String> cidadesImportantes = Wrappers.obtem_cidadesImportantes(pais);
        ArrayList<String> paisesFronteira = Wrappers.obtem_paisesFronteira(pais);
        int casosCovid = Wrappers.obtem_casosCovid(pais);

        Pais a = new Pais(pais, capital, continente, linkBandeira, linguas, area, populacao, densidade, presidenteEstado, religioes, cidadesImportantes, paisesFronteira, casosCovid);
        return a;
    }
    
    static String ler_ficheiro(String nomeF) throws FileNotFoundException{
        if (!nomeF.endsWith(".xml")) {
            return null;
        }
        String linha;
        StringBuilder texto = new StringBuilder(); //permite concatenar várias String
        Scanner input = new Scanner(new FileInputStream(nomeF));
        while ((input.hasNextLine())) {
            linha = input.nextLine();
            texto.append(linha).append("\n");
        }
        input.close();
        return texto.toString(); //converter StringBuilder para String
    }
}
    