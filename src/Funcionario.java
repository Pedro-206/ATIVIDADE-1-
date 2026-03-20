public class Funcionario {
protected String nome;
protected Double salarioBase; 

public Funcionario (String Nome,double SalarioBase)
{
    this.nome = Nome; 
    this.salarioBase = SalarioBase; 
}
public String getNome()
{
 return this.nome; 
}
public void setNome(String nome)
{
 this.nome = nome; 
}

public Double getSalario()
{
    return this.salarioBase; 
}

public void setSalario(Double salario)
{
    this.salarioBase = salario;
}


public Double calcularSalario ()
{
return this.salarioBase; 
}

}
