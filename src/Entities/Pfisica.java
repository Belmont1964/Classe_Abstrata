package Entities;



public class Pfisica extends Pessoa {
	
	private Double gastosComSaude;

	public Pfisica(String nome, Double rendaAnual, Double gastosComSaude) {
		super(nome, rendaAnual);
		this.gastosComSaude = gastosComSaude;
	}

	public Double getGastosComSaude() {
		return gastosComSaude;
	}

	public void setGastosComSaude(Double gastosComSaude) {
		this.gastosComSaude = gastosComSaude;
	}

	@Override
	public Double Imposto() {
		Double imposto = 0.0;
		if (rendaAnual <= 20000) {
			imposto = rendaAnual * 0.15 - gastosComSaude * 0.5;
		}
		else {
			imposto = rendaAnual * 0.25 - gastosComSaude * 0.5;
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
