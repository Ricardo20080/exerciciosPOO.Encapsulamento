
package exercicio10encapsulamento;

public class Exercicio10Encapsulamento {

    public static void main(String[] args) {
       
          Carro carro1 = new Carro();

        carro1.setMarca("porshe");
        carro1.setModelo("959 biturbo");
        carro1.setAno(1986);

        System.out.println("Marca: " + carro1.getMarca());
        System.out.println("Modelo: " + carro1.getModelo());
        System.out.println("Ano: " + carro1.ano);

        carro1.setAno(1986);
        
    }
    
}
