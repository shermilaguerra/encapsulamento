/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Publicos;

/**
 *
 * @author usuario
 */
public class NewMain {

    public static void main(String[] args) {
        // Uso da API pública
        CalculadoraImposto calculadora = new CalculadoraImposto();
        double impostoRenda = calculadora.calcularImpostoRenda(5000.0);
        double inss = calculadora.calcularINSS(5000.0);
        System.out.println(impostoRenda);
        System.out.println(inss);
    }
    
}
