/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Privados;

public class user {
    private String senha;
    protected String email;
    
    public user(String email, String senha) {
        this.email = email;
        setSenha(senha);
    }    
    // Setter privado controlado para senha
    private void setSenha(String senha) {
        if(senha.length() >= 8) {
            this.senha = senha;
        } else {
            throw new IllegalArgumentException("Senha deve ter pelo menos 8 caracteres");
        }
    }    
    
    public boolean verificarSenha(String senhaTentativa) {
        return this.senha.equals(senhaTentativa);
    }    
    // Método para alterar senha
    public void alterarSenha(String senhaAntiga, String novaSenha) {
        if(verificarSenha(senhaAntiga)) {
            setSenha(novaSenha);
        }
    }
    
}