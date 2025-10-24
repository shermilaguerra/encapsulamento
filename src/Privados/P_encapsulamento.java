
package Privados;

public class P_encapsulamento {

    /**
     *  que você vai aprender neste aula sobre modificadores de acesso na praticaJava:
*private: Como proteger atributos e métodos sensíveis e garantir o encapsulamento.
*public: Quando e como expor métodos para que sejam acessados por toda a aplicação.
*protected: A importância desse modificador em hierarquias de herança.
*Sem modificador: O que significa deixar um atributo ou método com o modificador padrão (pacote) e em que situações isso é útil.
*Exemplos práticos abordados no vídeo:
*Criando uma classe User com segurança no armazenamento de senhas.
*Construindo uma API pública para calcular impostos.
*Utilizando herança em sistemas de relatórios com protected.

*Por que esta aula é indispensável?
*Os modificadores de acesso são essenciais para organizar seu código, melhorar a segurança e criar projetos escaláveis. Dominar esses conceitos 
* é uma habilidade fundamental para quem deseja crescer como programador Java. Não importa se você está apenas começando ou já tem experiência, este vídeo vai agregar muito valor à sua carreira.
*https://www.youtube.com/watch?v=Qyr82QQx6-A
     */
    public static void main(String[] args) {
         user usuario = new user("joao@email.com", "minhaSenha123");
        boolean senhaCorreta = usuario.verificarSenha("minhaSenha123");
        usuario.email = "joa@email.com"; // permite porque não tem tipo
        //usuario.senha = "minhaSenh"; // não permite porque é privado
        usuario.alterarSenha("minhaSenha123", "novaSenha123");
        System.out.println(usuario.email);
        

    }
    
}
