/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.trabalhopratico;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jdom2.Attribute;
import org.jdom2.Document;
import org.jdom2.Element;

/**
 *
 * @author analu
 */
public class ModeloXML {
    
    public static Document adicionaPais(Pais elem, Document doc) {
        Element raiz;
        if (doc == null) {
            raiz = new Element("paises"); //cria <lista>...</lista>
            doc = new Document(raiz);
        } else {
            raiz = doc.getRootElement();
        }
        List<Element> paisesExistentes = raiz.getChildren("pais");
        for (Element p : paisesExistentes) {
            if (p.getAttributeValue("nome").equalsIgnoreCase(elem.getNome())) {
                System.out.println("O país '" + elem.getNome() + "' já existe no documento. Não foi adicionado.");
                return doc; // já existe, não adicionamos
            }
        }
        Element pai = new Element("pais");
        Attribute a = new Attribute("nome", elem.getNome());
        pai.setAttribute(a);

        Element x = new Element("capital").addContent(elem.getCapital());
        pai.addContent(x);

        x = new Element("continente").addContent(elem.getContinente());
        pai.addContent(x);

        x = new Element("linguas");
        pai.addContent(x);
        
        for (int i = 0; i < elem.getLinguas().size(); i++) {
            Element y = new Element("lingua").addContent(elem.getLinguas().get(i));
            x.addContent(y);
        }

        x = new Element("area").addContent(String.valueOf(elem.getArea()));
        pai.addContent(x);

        x = new Element("populacao").addContent(String.valueOf(elem.getPopulacao()));
        pai.addContent(x);
        
        x = new Element("link").addContent(String.valueOf(elem.getLinkBandeira()));
        pai.addContent(x);
        
        x = new Element("densidade").addContent(String.valueOf(elem.getDensidade()));
        pai.addContent(x);
        
        x = new Element("presidente").addContent(elem.getPresidenteEstado());
        pai.addContent(x);
        
        x = new Element("religioes");
        pai.addContent(x);

        for (int i = 0; i < elem.getReligioes().size(); i++) {
            Element y = new Element("religiao").addContent(elem.getReligioes().get(i));
            x.addContent(y);
        }

        x = new Element("cidadesimportantes");
        pai.addContent(x);

        for (int i = 0; i < elem.getCidadesImportantes().size(); i++) {
            Element y = new Element("cidade").addContent(elem.getCidadesImportantes().get(i));
            x.addContent(y);
        }
        
        x = new Element("paisesfronteira");
        pai.addContent(x);

        for (int i = 0; i < elem.getPaisesFronteira().size(); i++) {
            Element y = new Element("paisv").addContent(elem.getPaisesFronteira().get(i));
            x.addContent(y);
        }
        
        x = new Element("casoscovid").addContent(String.valueOf(elem.getCasosCovid()));
        pai.addContent(x);
        
        raiz.addContent(pai);
        return doc;
    }
    
    public static Document removePais(String procura, Document doc) {
        Element raiz;
        if (doc == null) {
            System.out.println("Ficheiro nao existe - nao dá para remover informação");
            return null;
        } else {
            raiz = doc.getRootElement();
        }
        List todos = raiz.getChildren("pais");
        boolean found = false;
        for (int i = 0; i < todos.size(); i++) {
            Element esc = (Element) todos.get(i); 
            if (esc.getAttributeValue("nome").contains(procura)) {
                esc.getParent().removeContent(esc);
                System.out.println("pais removido com sucesso!");
                found = true;
            }
        }
        if (!found) {
            System.out.println("pais " + procura + " não foi encontrado");
            return null;
        }
        return doc;
    }
    
    public static Map<String, String> verificaPais(String nomePais, Document doc) {
        Element raiz;
        Map<String, String> data = new HashMap<>();
        if (doc == null) {
            System.out.println("O ficheiro XML não existe.");
            return null;
        } else {
            raiz = doc.getRootElement();
        }

        List<Element> todosPaises = raiz.getChildren("pais");
        boolean found = false;

        for (int i = 0; i < todosPaises.size(); i++) {
            Element pais = todosPaises.get(i);
            if (pais.getAttributeValue("nome").equalsIgnoreCase(nomePais)) {
                // Atributo nome do país
                data.put("nome", pais.getAttributeValue("nome"));

                // Capital
                String capital = pais.getChildText("capital");
                if (capital != null) {
                    data.put("capital", capital);
                }

                // Continente
                String continente = pais.getChildText("continente");
                if (continente != null) {
                    data.put("continente", continente);
                }
                
                // Link
                String link = pais.getChildText("link");
                if (link != null) {
                    data.put("link", link);
                }
                
                // Área
                String area = pais.getChildText("area");
                if (area != null) {
                    data.put("area", area);
                }

                // População
                String populacao = pais.getChildText("populacao");
                if (populacao != null) {
                    data.put("populacao", populacao);
                }

                // Densidade
                String densidade = pais.getChildText("densidade");
                if (densidade != null) {
                    data.put("densidade", densidade);
                }

                // Presidente
                String presidente = pais.getChildText("presidente");
                if (presidente != null) {
                    data.put("presidente", presidente);
                }

                // Casos COVID
                String casosCovid = pais.getChildText("casoscovid");
                if (casosCovid != null) {
                    data.put("casoscovid", casosCovid);
                }

                // Línguas
                Element linguas = pais.getChild("linguas");
                if (linguas != null) {
                    List<Element> linguasElements = linguas.getChildren("lingua");
                    StringBuilder linguasValue = new StringBuilder();
                    for (Element lingua : linguasElements) {
                        String linguaValue = lingua.getText();
                        if (linguaValue != null) {
                            linguasValue.append(linguaValue).append(", ");
                        }
                    }
                    if (linguasValue.length() > 2) {
                        linguasValue.delete(linguasValue.length() - 2, linguasValue.length());
                        data.put("linguas", linguasValue.toString());
                    }
                }

                // Religiões
                Element religioes = pais.getChild("religioes");
                if (religioes != null) {
                    List<Element> religioesElements = religioes.getChildren("religiao");
                    StringBuilder religioesValue = new StringBuilder();
                    for (Element religiao : religioesElements) {
                        String religiaoValue = religiao.getText();
                        if (religiaoValue != null) {
                            religioesValue.append(religiaoValue).append(", ");
                        }
                    }
                    if (religioesValue.length() > 2) {
                        religioesValue.delete(religioesValue.length() - 2, religioesValue.length());
                        data.put("religioes", religioesValue.toString());
                    }
                }

                // Cidades importantes
                Element cidades = pais.getChild("cidadesimportantes");
                if (cidades != null) {
                    List<Element> cidadesElements = cidades.getChildren("cidade");
                    StringBuilder cidadesValue = new StringBuilder();
                    for (Element cidade : cidadesElements) {
                        String cidadeValue = cidade.getText();
                        if (cidadeValue != null) {
                            cidadesValue.append(cidadeValue).append(", ");
                        }
                    }
                    if (cidadesValue.length() > 2) {
                        cidadesValue.delete(cidadesValue.length() - 2, cidadesValue.length());
                        data.put("cidadesimportantes", cidadesValue.toString());
                    }
                }

                // Países fronteira
                Element fronteiras = pais.getChild("paisesfronteira");
                if (fronteiras != null) {
                    List<Element> fronteirasElements = fronteiras.getChildren("paisv");
                    StringBuilder fronteirasValue = new StringBuilder();
                    for (Element fronteira : fronteirasElements) {
                        String fronteiraValue = fronteira.getText();
                        if (fronteiraValue != null) {
                            fronteirasValue.append(fronteiraValue).append(", ");
                        }
                    }
                    if (fronteirasValue.length() > 2) {
                        fronteirasValue.delete(fronteirasValue.length() - 2, fronteirasValue.length());
                        data.put("paisesfronteira", fronteirasValue.toString());
                    }
                }

                found = true;
                // Imprime os dados encontrados
                for (Map.Entry<String, String> entry : data.entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }
                break;
            }
        }

        if (!found) {
            System.out.println("País '" + nomePais + "' não encontrado.");
            return null;
        }

        return data;
    }
    
    
    
    public static Document editaInformacaoPais(String nomePais, String atributo, String novoValor, Document doc) {
        Element raiz;
        if (doc == null) {
            System.out.println("O ficheiro XML não existe.");
            return null;
        } else {
            raiz = doc.getRootElement();
        }

        List<Element> todosPaises = raiz.getChildren("pais");
        boolean found = false;

        for (int i = 0; i < todosPaises.size(); i++) {
            Element paisElement = todosPaises.get(i);
            if (paisElement.getAttributeValue("nome").equalsIgnoreCase(nomePais)) {
                // Caso especial para o nome do país (é um atributo, não um elemento filho)
                if (atributo.equalsIgnoreCase("nome")) {
                    paisElement.setAttribute("nome", novoValor);
                    System.out.println("Nome do país atualizado para: " + novoValor);
                    found = true;
                    break;
                }

                // Para outros atributos, que são elementos filhos
                Element atributoElement = paisElement.getChild(atributo.toLowerCase());
                if (atributoElement != null) {
                    // Para atributos numéricos, verificamos se o valor é válido
                    if (atributo.equalsIgnoreCase("area") || atributo.equalsIgnoreCase("populacao") || 
                        atributo.equalsIgnoreCase("densidade") || atributo.equalsIgnoreCase("casoscovid")) {
                        try {
                            Double.parseDouble(novoValor); // Tenta converter para número
                        } catch (NumberFormatException e) {
                            System.out.println("Erro: O valor para " + atributo + " deve ser um número.");
                            return doc; // Retorna o documento sem alterações
                        }
                    }

                    atributoElement.setText(novoValor);
                    System.out.println("Atributo '" + atributo + "' do país '" + nomePais + "' atualizado para: " + novoValor);

                    // Se alterarmos a população ou a área, recalculamos a densidade
                    if (atributo.equalsIgnoreCase("populacao") || atributo.equalsIgnoreCase("area")) {
                        Element populacaoElement = paisElement.getChild("populacao");
                        Element areaElement = paisElement.getChild("area");
                        Element densidadeElement = paisElement.getChild("densidade");

                        if (populacaoElement != null && areaElement != null && densidadeElement != null) {
                            try {
                                double populacao = Double.parseDouble(populacaoElement.getText());
                                double area = Double.parseDouble(areaElement.getText());
                                double densidade = populacao / area;

                                densidadeElement.setText(String.valueOf(densidade));
                                System.out.println("Densidade recalculada para: " + densidade);
                            } catch (NumberFormatException e) {
                                System.out.println("Não foi possível recalcular a densidade.");
                            }
                        }
                    }

                    found = true;
                    break;
                } else {
                    System.out.println("O atributo '" + atributo + "' não existe para o país '" + nomePais + "'.");
                    return doc;
                }
            }
        }

        if (!found) {
            System.out.println("País '" + nomePais + "' não encontrado.");
            return null;
        }

        return doc;
    }
    
    
    public static Document removeElementoLista(String nomePais, String tipoLista, String elementoRemover, Document doc) {
        Element raiz;
        if (doc == null) {
            System.out.println("O ficheiro XML não existe.");
            return null;
        } else {
            raiz = doc.getRootElement();
        }

        List<Element> todosPaises = raiz.getChildren("pais");
        boolean found = false;
        boolean elementoRemovido = false;

        // Determinar o nome do elemento filho baseado no tipo de lista
        String elementoFilho;
        switch (tipoLista.toLowerCase()) {
            case "linguas":
                elementoFilho = "lingua";
                break;
            case "religioes":
                elementoFilho = "religiao";
                break;
            case "cidadesimportantes":
                elementoFilho = "cidade";
                break;
            case "paisesfronteira":
                elementoFilho = "paisv";
                break;
            default:
                System.out.println("Tipo de lista inválido. Use: linguas, religioes, cidadesimportantes ou paisesfronteira.");
                return doc;
        }

        for (Element pais : todosPaises) {
            if (pais.getAttributeValue("nome").equalsIgnoreCase(nomePais)) {
                found = true;
                Element listaElement = pais.getChild(tipoLista.toLowerCase());

                if (listaElement != null) {
                    List<Element> elementos = listaElement.getChildren(elementoFilho);

                    for (Element elemento : elementos) {
                        if (elemento.getText().equalsIgnoreCase(elementoRemover)) {
                            elemento.detach();
                            elementoRemovido = true;
                            System.out.println("Elemento '" + elementoRemover + "' removido da lista '" + tipoLista + "' do país '" + nomePais + "'");

                            // Se a lista ficou vazia, podemos remover o elemento pai também
                            if (listaElement.getChildren().isEmpty()) {
                                listaElement.detach();
                                System.out.println("Lista '" + tipoLista + "' removida pois ficou vazia.");
                            }
                            break;
                        }
                    }

                    if (!elementoRemovido) {
                        System.out.println("Elemento '" + elementoRemover + "' não encontrado na lista '" + tipoLista + "' do país '" + nomePais + "'");
                    }
                } else {
                    System.out.println("Lista '" + tipoLista + "' não encontrada para o país '" + nomePais + "'");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("País '" + nomePais + "' não encontrado.");
            return null;
        }

        return doc;
    }
    
    
    public static Document adicionaElementoLista(String nomePais, String tipoLista, String elementoAdicionar, Document doc) {
        Element raiz;
        if (doc == null) {
            System.out.println("O ficheiro XML não existe.");
            return null;
        } else {
            raiz = doc.getRootElement();
        }

        List<Element> todosPaises = raiz.getChildren("pais");
        boolean found = false;

        // Determinar o nome do elemento filho baseado no tipo de lista
        String elementoFilho;
        switch (tipoLista.toLowerCase()) {
            case "linguas":
                elementoFilho = "lingua";
                break;
            case "religioes":
                elementoFilho = "religiao";
                break;
            case "cidadesimportantes":
                elementoFilho = "cidade";
                break;
            case "paisesfronteira":
                elementoFilho = "paisv";
                break;
            default:
                System.out.println("Tipo de lista inválido. Use: linguas, religioes, cidadesimportantes ou paisesfronteira.");
                return doc;
        }

        for (Element pais : todosPaises) {
            if (pais.getAttributeValue("nome").equalsIgnoreCase(nomePais)) {
                found = true;
                Element listaElement = pais.getChild(tipoLista.toLowerCase());

                // Se a lista não existe, criamos
                if (listaElement == null) {
                    listaElement = new Element(tipoLista.toLowerCase());
                    pais.addContent(listaElement);
                    System.out.println("Lista '" + tipoLista + "' criada para o país '" + nomePais + "'");
                }

                // Verificar se o elemento já existe para evitar duplicados
                boolean elementoExiste = false;
                List<Element> elementos = listaElement.getChildren(elementoFilho);

                for (Element elemento : elementos) {
                    if (elemento.getText().equalsIgnoreCase(elementoAdicionar)) {
                        elementoExiste = true;
                        System.out.println("Elemento '" + elementoAdicionar + "' já existe na lista '" + tipoLista + "' do país '" + nomePais + "'");
                        break;
                    }
                }

                if (!elementoExiste) {
                    Element novoElemento = new Element(elementoFilho);
                    novoElemento.setText(elementoAdicionar);
                    listaElement.addContent(novoElemento);
                    System.out.println("Elemento '" + elementoAdicionar + "' adicionado à lista '" + tipoLista + "' do país '" + nomePais + "'");
                }

                break;
            }
        }

        if (!found) {
            System.out.println("País '" + nomePais + "' não encontrado.");
            return null;
        }

        return doc;
    }
    
}
