public class Desenvolvedor extends Funcionario {
protected int horasExtras; 
protected double valorHoraExtra; 

public Desenvolvedor(String Nome,double SalarioBase, int H_EXTRA, double V_EXTRA)
{
super(Nome, SalarioBase);
this.horasExtras = H_EXTRA; 
this.valorHoraExtra = V_EXTRA; 
}

public int gethorasExtras()
{
    return this.horasExtras;
}
public void setHorasExtras(int a)
{
this.horasExtras = a; 
}

public double getValorHora()
{
    return this.valorHoraExtra;
}
public void setValorHora(double valor)
{
    this.valorHoraExtra = valor;
}

@Override
public Double calcularSalario()
{
    this.setSalario (this.getSalario() + (this.horasExtras * this.valorHoraExtra));    
    return this.getSalario(); 
}
}
