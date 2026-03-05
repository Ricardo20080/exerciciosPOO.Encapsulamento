
package exercicio6encapsulamento;

public class Exercicio6Encapsulamento {

    public static void main(String[] args) {
      
        
  
       Usuario usuario1 = new Usuario();

        usuario1.setLogin("administrador");
        usuario1.setSenha("2247");

        boolean acesso = usuario1.autenticar("administrador", "2247");

        if (acesso) {
            System.out.println("Login realizado com sucesso");
        } else {
            System.out.println("Login ou senha incorretos");
        }
    }   
        
        
        
    }
    

