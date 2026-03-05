
package exercicio3encapsulamento;

public class Exercicio3Encapsulamento {

    public static void main(String[] args) {
       
        
         ContaBancaria conta = new ContaBancaria();

        conta.titular = "ricardo";

        conta.depositar(1000);
        
        conta.sacar(300); //sobre 700
        
        conta.sacar(800); //falta 100, da saldo insficuente

        System.out.println("Titular: " + conta.titular);
        System.out.println("Saldo final: " + conta.getSaldo());
    }

}



