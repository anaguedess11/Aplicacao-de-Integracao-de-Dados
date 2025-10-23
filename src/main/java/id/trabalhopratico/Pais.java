/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.trabalhopratico;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author analu
 */
public class Pais {
    int casosCovid;
    String nome, capital, continente, linkBandeira, presidenteEstado;
    ArrayList<String> linguas, religioes, cidadesImportantes, paisesFronteira;
    long area, populacao;
    double densidade;

    public Pais(String nome, String capital, String continente, String linkBandeira, ArrayList<String> linguas,
                long area, long populacao, double densidade, String presidenteEstado, ArrayList<String> religioes,
                ArrayList<String> cidadesImportantes, ArrayList<String> paisesFronteira, int casosCovid) {
        this.nome = nome;
        this.capital = capital;
        this.continente = continente;
        this.linkBandeira = linkBandeira;
        this.linguas = linguas;
        this.area = area;
        this.populacao = populacao;
        this.densidade = densidade;
        this.presidenteEstado = presidenteEstado;
        this.religioes = religioes;
        this.cidadesImportantes = cidadesImportantes;
        this.paisesFronteira = paisesFronteira;
        this.casosCovid = casosCovid;
    }
    
    // Getters
    public String getNome() {
        return nome;
    }

    public String getCapital() {
        return capital;
    }

    public String getContinente() {
        return continente;
    }

    public String getLinkBandeira() {
        return linkBandeira;
    }

    public ArrayList<String> getLinguas() {
        return linguas;
    }

    public long getArea() {
        return area;
    }

    public long getPopulacao() {
        return populacao;
    }

    public double getDensidade() {
        return densidade;
    }

    public String getPresidenteEstado() {
        return presidenteEstado;
    }

    public ArrayList<String> getReligioes() {
        return religioes;
    }

    public ArrayList<String> getCidadesImportantes() {
        return cidadesImportantes;
    }

    public ArrayList<String> getPaisesFronteira() {
        return paisesFronteira;
    }

    public int getCasosCovid() {
        return casosCovid;
    }
    
    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public void setContinente(String continente) {
        this.continente = continente;
    }

    public void setBandeiraUrl(String linkBandeira) {
        this.linkBandeira = linkBandeira;
    }

    public void setLinguas(ArrayList<String> linguas) {
        this.linguas = linguas;
    }

    public void setArea(long area) {
        this.area = area;
    }

    public void setPopulacao(long populacao) {
        this.populacao = populacao;
    }

    public void setDensidade(double densidade) {
        this.densidade = densidade;
    }

    public void setChefeEstado(String presidenteEstado) {
        this.presidenteEstado = presidenteEstado;
    }

    public void setReligioes(ArrayList<String> religioes) {
        this.religioes = religioes;
    }

    public void setCidadesImportantes(ArrayList<String> cidadesImportantes) {
        this.cidadesImportantes = cidadesImportantes;
    }

    public void setPaisesFronteira(ArrayList<String> paisesFronteira) {
        this.paisesFronteira = paisesFronteira;
    }

    public void setCasosCovid(int casosCovid) {
        this.casosCovid = casosCovid;
    }
}
