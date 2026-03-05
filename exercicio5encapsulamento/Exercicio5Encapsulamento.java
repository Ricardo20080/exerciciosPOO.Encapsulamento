
package exercicio5encapsulamento;
class Exercicio5Encapsulamento {

    public static void main(String[] args) {
      
        
        
 Funcionario funcionario = new Funcionario();

     funcionario.setNome("ricardo");
        funcionario.setSalario(2500.00);

        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Salário: R$ " + funcionario.getSalario());
        
        
 
    }
    
}
