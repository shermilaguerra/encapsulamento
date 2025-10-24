/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Protegidos;

// Subclasse

import Protegidos.Relatorio;

public class RelatorioVendas extends Relatorio {
    public RelatorioVendas() {
        super("Relatório de Vendas");
    }
    
    @Override
    protected void coletarDados() {
        // Acessa dados protected da classe pai
        adicionarDado("Venda 1: R$ 1000");
        adicionarDado("Venda 2: R$ 2500");
        adicionarDado("Total: R$ 3500");
    }
    
    @Override
    protected void formatarSaida() {
        // Processa os dados protected
        System.out.println("=== " + titulo + " ===");
        for(String dado : dados) {
            System.out.println("- " + dado);
        }
    }
}
