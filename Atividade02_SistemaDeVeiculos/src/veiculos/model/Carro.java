package veiculos.model;

import veiculos.util.Validacao;

public class Carro {
		private String modelo;
		private int velocidade;
	
	public Carro(String modelo, int velocidade) {
		
		Validacao.validarAceleracao(velocidade);
		
		this.modelo = modelo;
		this.velocidade = velocidade;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(int velocidade) {
		Validacao.validarAceleracao(velocidade);
		this.velocidade = velocidade;
	}
	
	public void acelerar(int valor) {
		Validacao.validarAceleracao((int)valor);
		this.velocidade += valor;
	}
	
	public void visualizar() {
		System.out.println("Modelo:" + modelo);
		System.out.println("Velocidade Atual: (km/h): " + velocidade);
	}
	
}
