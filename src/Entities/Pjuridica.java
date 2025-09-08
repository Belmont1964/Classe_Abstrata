package Entities;

public class Pjuridica extends Pessoa{

	private int funcionarios;
	
	
	public Pjuridica(String nome, Double rendaAnual, int funcionarios) {
		super(nome, rendaAnual);
		this.funcionarios = funcionarios;
	}


	
	public int getFuncionarios() {
		return funcionarios;
	}


	public void setFuncionarios(int funcionarios) {
		this.funcionarios = funcionarios;
	}



	@Override
	public Double Imposto() {
		Double imposto;
		if (funcionarios > 10) {
			imposto = rendaAnual * 0.14;
		}
		else {
			imposto = rendaAnual * 0.16;
		}
		return imposto;
	}



	@Override
	public String toString() {
		
		return getNome() 
			   + ": $ " 
			   + String.format("%.2f", Imposto());
	}



	
	


	
}
