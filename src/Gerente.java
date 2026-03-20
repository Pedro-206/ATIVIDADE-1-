 
 public class  Gerente extends Funcionario {
 protected double bonus; 
 
public Gerente (String Nome,double SalarioBase, double Bonus)
{
    super(Nome, SalarioBase);  
    this.bonus = Bonus;
}

public double buscarBonus()
{
    return this.bonus;
}
public void setBonus(Double Bonus)
{
this.bonus = Bonus; 
}

@Override
public Double calcularSalario()
{
    this.setSalario( this.bonus + this.getSalario());    
    return this.getSalario(); 
}
}
