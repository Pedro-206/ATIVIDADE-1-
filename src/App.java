import java.io.Console;

public class App {
    public static void main(String[] args) throws Exception {
       
      System.out.println("Segue lista de funcionario:");
      Funcionario F1 = new Funcionario("Joao",2000);

      System.out.println("Nome:"+F1.getNome());
      System.out.println("Salario:"+F1.getSalario());

      System.out.println("Segue lista de gerente:");
      Gerente G1 = new Gerente("Maria", 4000.0, 1500.0);
      G1.calcularSalario();
      System.out.println("Nome:"+G1.getNome());
      System.out.println("Salario:"+G1.getSalario());
      
      System.out.println("Segue lista de Desenvolvedor:");
      Desenvolvedor D1 = new Desenvolvedor("Carlos", 3000.0, 10, 50);
      System.out.println("Nome:"+ D1.getNome());
      D1.calcularSalario();
      System.out.println("Salario:"+D1.getSalario());

    }
}
