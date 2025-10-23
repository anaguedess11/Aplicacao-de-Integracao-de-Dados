/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.trabalhopratico;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author analu
 */
public class Wrappers {
    
    /*static String obtem_nome(String pesquisa) throws FileNotFoundException, IOException{
        String link = "https://pt.wikipedia.org/wiki/";
        HttpRequestFunctions.httpRequest1(link, pesquisa, "escritor.html");
        Scanner ler = new Scanner(new FileInputStream("escritor.html"));
        String linha;
        String er1 = "Nome completo"; // marcador Nome completo
        String er2 = "left;\">([a-zA-Z\\sóíéçãõ]+)"; //nome completo
        Pattern p1 = Pattern.compile(er1);
        Pattern p2 = Pattern.compile(er2);
        Matcher m1, m2;
        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                linha = ler.nextLine(); // <td> lixo
                linha = ler.nextLine(); // procurar ER2
                m2 = p2.matcher(linha);
                if (m2.find()) {
                    ler.close();
                    return m2.group(1);
                }
            }
        }
        ler.close();
        return null;
   }*/
    
    static String obtem_capital(String nome) throws FileNotFoundException, IOException {
        String link = "https://pt.wikipedia.org/wiki/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"), "UTF-8");

        boolean encontrouCapital = false;
        String linha;
        String erCapital = "<a href=\"/wiki/[^\"]+\" title=\"[^\"]+\">([^<]+)</a>";
        Pattern pCapital = Pattern.compile(erCapital);

        while (ler.hasNextLine()) {
            linha = ler.nextLine();

            // Encontrar a linha onde está <b>Capital</b>
            if (!encontrouCapital && linha.contains("<b>Capital</b>")) {
                encontrouCapital = true;
            } else if (encontrouCapital) {
                // Ignorar linhas com "de jure"
                if (linha.contains("de jure")) {
                    continue;
                }

                // Procurar primeira cidade válida
                Matcher m = pCapital.matcher(linha);
                if (m.find()) {
                    String capital = m.group(1).trim();
                    ler.close();
                    return capital;
                }
            }
        }

        ler.close();
        return null;
    }


    
   static String obtem_continente(String nome) throws FileNotFoundException, IOException{
        String link = "https://pt.db-city.com/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;
        String er1 = "Continente</th><td><a href=\"[^\"]+\" title=\"Continente[^\"]+\">([^<]+)</a>"; // Continente
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;
        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                ler.close();
                return m1.group(1);
            }
        }
        ler.close();
        return null;
   }
   static String obtem_linkBandeira(String nome) throws FileNotFoundException, IOException{
        String link = "https://pt.wikipedia.org/wiki/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;
        String er1 = "<img alt=\"Bandeira d[aeiou] [^\"]+\" src=\"([^\"]+)\""; 
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;
        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                ler.close();
                return m1.group(1);
            }
        }
        ler.close();
        return null;
   }
    public static ArrayList<String> obtem_linguas(String nome) throws FileNotFoundException, IOException {
         String link = "https://pt.db-city.com/";
         HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
         Scanner ler = new Scanner(new FileInputStream("pais.html"), "UTF-8");
         //Scanner ler = new Scanner(new FileInputStream("sources/" + nome + "_dbcity.html"), "UTF-8");
         StringBuilder html = new StringBuilder();
         while (ler.hasNextLine()) {
             html.append(ler.nextLine());
         }
         ler.close();

         ArrayList<String> lista = new ArrayList<>();

         // Regex sem aspas extra
         String er1 = "<th>Língua oficial</th><td>(.*?)</td>";
         Pattern p1 = Pattern.compile(er1);
         Matcher m1 = p1.matcher(html.toString());

         if (m1.find()) {
             String raw = m1.group(1); // texto entre <td> e </td>
            String[] partes = raw.split("<br\\s*/?>");
            for (String lingua : partes) {
                lista.add(lingua.trim());
            }
             
         }

         return lista;      
     }

    static String obtem_presidenteEstado(String nome) throws FileNotFoundException, IOException {
        String link = "https://pt.wikipedia.org/wiki/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;

        String er1 = "<a[^>]*title=\"[^\"]*\">(Grão-duque|Conselho Federal|Presidente|Rei|Rainha|Primeiro-ministro|Chanceler)</a>";
        String er2 = "title=\"[^\"]+\">([^<]+)";

        Pattern p1 = Pattern.compile(er1);
        Pattern p2 = Pattern.compile(er2);
        Matcher m1, m2;

        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                for (int i = 0; i < 5 && ler.hasNextLine(); i++) {  // procurar até 5 linhas a seguir
                    linha = ler.nextLine();
                    m2 = p2.matcher(linha);
                    if (m2.find()) {
                        ler.close();
                        return m2.group(1).replace("&#160;", " ");  
                    }
                }
            }
        }

        ler.close();
        return null;
    }

    
    public static ArrayList<String> obtem_religioes(String nome) throws FileNotFoundException, IOException {
        HttpRequestFunctions.httpRequest1("https://pt.db-city.com/", nome, "pais.html");
        ArrayList<String> lista = new ArrayList<>();
        String er1 = "(?:<em>)?<strong>([^<]+)</strong>(?:</em>)?\\s*<span class=\"floatr mr10\">(\\d+)\\s?%</span>";
        Pattern p1 = Pattern.compile(er1);

        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        while (ler.hasNextLine()) {
            String linha = ler.nextLine();
            Matcher m1 = p1.matcher(linha);
            while (m1.find()) {
                String religiao = m1.group(1).trim();
                if (!religiao.equalsIgnoreCase("Outros")) {
                    lista.add(religiao);
                }
            }
        }
        ler.close();
        return lista;
    }
    
    static ArrayList<String> obtem_cidadesImportantes(String nome) throws FileNotFoundException, IOException {
        ArrayList<String> cidades = new ArrayList<>();
        String link = "https://pt.db-city.com/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;
        String er1 = "Cidades importantes : ([^\\.]+)\\."; // cidades importantes
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;
        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                String resultado = m1.group(1);
                String[] listaCidades = resultado.split(",| e ");
                for (String cidade : listaCidades) {
                    cidades.add(cidade.trim()); 
                }
                ler.close();
                return cidades;
            }
        }
        ler.close();
        return cidades; 
    }
    
    
    static ArrayList<String> obtem_paisesFronteira(String nome) throws FileNotFoundException, IOException {
        String link = "https://pt.db-city.com/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"), "UTF-8");
        ArrayList<String> fronteiras = new ArrayList<>();

        String er1 = "class=\"img_drp\"\\s*/>\\s*([^<]+)";
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;

        while (ler.hasNextLine()) {
            String linha = ler.nextLine();
            m1 = p1.matcher(linha);
            while (m1.find()) {
                fronteiras.add(m1.group(1).trim());
            }
        }

        ler.close();
        return fronteiras;
    }
    
    static int obtem_casosCovid(String nome) throws FileNotFoundException, IOException {
        String link = "https://pt.db-city.com/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;

        String er1 = "<th>Confirmado</th><td>([0-9\\.]+)</td>";
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;

        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                ler.close();
                return Integer.parseInt(m1.group(1).replace(".", ""));
            }
        }

        ler.close();
        return -1; 
    }
    
    static long obtem_obtemArea(String nome) throws FileNotFoundException, IOException {
        // ---------- DB-CITY ----------
        String link = "https://pt.db-city.com/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;
        double dbcity = 0;
        String er1 = ">Superfície</a></th><td>([0-9\\.\\,]+)";
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;
        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                String valor = m1.group(1).replace(".", "").replace(",", "."); 
                dbcity = Double.parseDouble(valor);
                break;
            }
        }
        ler.close();

        // ---------- WIKIPÉDIA ----------
        String link2 = "https://pt.wikipedia.org/wiki/";
        HttpRequestFunctions.httpRequest1(link2, nome, "pais.html");
        Scanner ler2 = new Scanner(new FileInputStream("pais.html"));
        String linha2;
        double wiki = 0;

        String er2 = ";Total";
        String er3 = ">([0-9&#\\s;\\.,]+)<";
        Pattern p2 = Pattern.compile(er2);
        Pattern p3 = Pattern.compile(er3);
        Matcher m2, m3;

        while (ler2.hasNextLine()) {
            linha2 = ler2.nextLine();
            m2 = p2.matcher(linha2);
            if (m2.find()) {
                for (int i = 0; i < 5 && ler2.hasNextLine(); i++) {
                    linha2 = ler2.nextLine();
                    m3 = p3.matcher(linha2);
                    if (m3.find()) {
                        String valor = m3.group(1)
                            .replace("&#160;", "")
                            .replace(" ", "")
                            .replace(".", "")
                            .replace(",", ".");
                        wiki = Double.parseDouble(valor);
                        break;
                    }
                }
                break;
            }
        }
        ler2.close();

        System.out.println("wiki da área: " + wiki + " | dbcity da área: " + dbcity);

        // ---------- MÉDIA ----------
        if (dbcity > 0 && wiki > 0) {
            double media = (dbcity + wiki) / 2.0;
            return (long) Math.round(media);
        } else if (dbcity > 0) {
            return (long) Math.round(dbcity);
        } else if (wiki > 0) {
            return (long) Math.round(wiki);
        }

        return -1; 
    }

    
    
    static long obtem_obtemPopulacao(String nome) throws FileNotFoundException, IOException {
        // ---------- DB-CITY ----------
        String link = "https://pt.db-city.com/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;
        long dbcity = 0;
        String er1 = "\">População</a></th><td>([0-9\\.]+) habitantes";
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;
        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                dbcity = Long.parseLong(m1.group(1).replace(".", ""));
                break;
            }
        }
        ler.close();

        // ---------- WIKIPÉDIA ----------
        String link2 = "https://pt.wikipedia.org/wiki/";
        HttpRequestFunctions.httpRequest1(link2, nome, "pais.html");
        Scanner ler2 = new Scanner(new FileInputStream("pais.html"));
        String linha2;
        long wiki = 0;

        String er2 = ";(Estimativa|Censo)";
        String er3 = ">([0-9&#\\s;]+)<?";
        Pattern p2 = Pattern.compile(er2);
        Pattern p3 = Pattern.compile(er3);
        Matcher m2, m3;

        while (ler2.hasNextLine()) {
            linha2 = ler2.nextLine();
            m2 = p2.matcher(linha2);
            if (m2.find()) {
                for (int i = 0; i < 5 && ler2.hasNextLine(); i++) {
                    linha2 = ler2.nextLine();
                    m3 = p3.matcher(linha2);
                    if (m3.find()) {
                        String valor = m3.group(1);
                        valor = valor.replace("&#160;", ""); // Remove &#160;
                        valor = valor.replace(" ", "");      // Remove espaços normais
                        valor = valor.replace(".", "");      // Remove "."
                        wiki = Long.parseLong(valor);
                        break;
                    }
                }
                break;
            }
        }
        ler2.close();

        System.out.println("wiki da pop: " + wiki + "  dbcity da pop: " + dbcity);

        // ---------- MÉDIA ----------
        if (dbcity > 0 && wiki > 0) {
            return (dbcity + wiki) / 2;
        } else if (dbcity > 0) {
            return dbcity;
        } else if (wiki > 0) {
            return wiki;
        }

        return -1;
    }
    static double obtem_obtemDensidade(String nome) throws FileNotFoundException, IOException {
        // ---------- DB-CITY ----------
        String link = "https://pt.db-city.com/";
        HttpRequestFunctions.httpRequest1(link, nome, "pais.html");
        Scanner ler = new Scanner(new FileInputStream("pais.html"));
        String linha;
        double dbcity = 0;
        String er1 = ">Densidade[^0-9]+([0-9\\,]+)";
        Pattern p1 = Pattern.compile(er1);
        Matcher m1;
        while (ler.hasNextLine()) {
            linha = ler.nextLine();
            m1 = p1.matcher(linha);
            if (m1.find()) {
                dbcity = Double.parseDouble(m1.group(1).replace(",", "."));
                break;
            }
        }
        ler.close();

        // ---------- WIKIPÉDIA ----------
        String link2 = "https://pt.wikipedia.org/wiki/";
        HttpRequestFunctions.httpRequest1(link2, nome, "pais.html");
        Scanner ler2 = new Scanner(new FileInputStream("pais.html"));
        String linha2;
        double wiki = 0;

        String er2 = ">Densidade";
        String er3 = ">([0-9\\,]+) hab";
        Pattern p2 = Pattern.compile(er2);
        Pattern p3 = Pattern.compile(er3);
        Matcher m2, m3;

        while (ler2.hasNextLine()) {
            linha2 = ler2.nextLine();
            m2 = p2.matcher(linha2);
            if (m2.find()) {
                for (int i = 0; i < 5 && ler2.hasNextLine(); i++) {
                    linha2 = ler2.nextLine();
                    m3 = p3.matcher(linha2);
                    if (m3.find()) {
                        String valor = m3.group(1);
                        valor = valor.replace("&#160;", "");
                        valor = valor.replace(" ", "");
                        valor = valor.replace(",", ".");
                        wiki = Double.parseDouble(valor);
                        break;
                    }
                }
                break;
            }
        }
        ler2.close();

        System.out.println("wiki da densidade: " + wiki + "  dbcity da densidade: " + dbcity);

        // ---------- MÉDIA ----------
        if (dbcity > 0 && wiki > 0) {
            double media = (dbcity + wiki) / 2.0;
            return Math.round(media * 100.0) / 100.0;        
        } else if (dbcity > 0) {
            return dbcity;
        } else if (wiki > 0) {
            return wiki;
        }

        return -1.0; 
    }

}
