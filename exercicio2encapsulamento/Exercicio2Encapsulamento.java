
package exercicio2encapsulamento;

public class Exercicio2Encapsulamento {

    public static void main(String[] args) {
          
        Produto produto1 = new Produto();

        produto1.setNome("Play Station 5");
        produto1.setPreco(-3999.99);

        System.out.println("Nome: " + produto1.getNome());
        System.out.println("Preço: R$ " + produto1.getPreco());
    }
    
}
