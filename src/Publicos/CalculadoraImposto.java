/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Publicos;

public class CalculadoraImposto {
    // Método público - interface da API
    public double calcularImposto(double salario, String tipoImposto) {
        double taxa = obterTaxaImposto(tipoImposto);
        return salario * taxa;
    }
    
    public double calcularImpostoRenda(double salario) {
        return calcularImposto(salario, "IRPF");
    }
    
    public double calcularINSS(double salario) {
        return calcularImposto(salario, "INSS");
    }
    
    // Método privado - implementação interna
    private double obterTaxaImposto(String tipoImposto) {
        switch(tipoImposto.toUpperCase()) {
            case "IRPF":
                return 0.15; // 15%
            case "INSS":
                return 0.11; // 11%
            default:
                return 0.10; // 10% padrão
        }
    }
}
