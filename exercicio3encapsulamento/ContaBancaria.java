
package exercicio3encapsulamento;

public class ContaBancaria {
    
    
    public String titular;   
    private double saldo;    

   
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso!");
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

   
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    // Método para ver o saldo
    public double getSaldo() {
        return saldo;
    }
    
    
    
    
}
    
    
    

