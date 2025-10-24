/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Protegidos;

// Classe base

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Relatorio {
    protected String titulo;
    protected Date dataGeracao;
    protected List<String> dados;
    
    public Relatorio(String titulo) {
        this.titulo = titulo;
        this.dataGeracao = new Date();
        this.dados = new ArrayList<>();
    }
    
    // Método protected - acessível para subclasses
    protected void adicionarDado(String dado) {
        dados.add(dado);
    }
    
    // Método público
    public final void gerarRelatorio() {
        coletarDados();
        formatarSaida();
        imprimir();
    }
    
    // Método abstrato - deve ser implementado pelas subclasses
    protected abstract void coletarDados();
    protected abstract void formatarSaida();
    private void imprimir() {
        System.out.println("Relatório: " + titulo);
    }
}
