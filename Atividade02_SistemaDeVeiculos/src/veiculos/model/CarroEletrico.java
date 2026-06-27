package veiculos.model;

import veiculos.util.Validacao;

public class CarroEletrico extends Carro{
	public final int CONSUMO_POR_ACELERACAO = 2;
	private int nivelBateria;

	public CarroEletrico(String modelo, int velocidade, int nivelBateria) {
		super(modelo, velocidade);
		
		Validacao.validarBateria(nivelBateria);
		
		this.nivelBateria = nivelBateria;

	}

	public int getNivelBateria() {
		return nivelBateria;
	}

	public void setNivelBateria(int nivelBateria) {
		Validacao.validarBateria(nivelBateria);
		this.nivelBateria = nivelBateria;
	}
	
	public void acelerar(int valor) {
		int consumo = valor / CONSUMO_POR_ACELERACAO;
		
		Validacao.validarBateriaInsuficiente(consumo, this.nivelBateria);
		
		this.nivelBateria -= consumo;
		
		super.acelerar(valor);
	}
	
	public void visualizar() {
		super.visualizar();
		System.out.println("Bateria restante: " + nivelBateria +"%");
	}

}
