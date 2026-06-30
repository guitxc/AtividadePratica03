package veiculos.main;

import veiculos.model.CarroEletrico;

public class TestaCarros {

	public static void main(String[] args) {
		carroEletricoValido();
		aceleracaoInvalida();
		bateriaInsuficiente();
		nivelBateriaNegativo();
		
	}
	
	static void carroEletricoValido() {
		System.out.println("\nCaso 1: Carro eletrico valido: ");
		try {
			CarroEletrico ce = new CarroEletrico("Tesla Model 3", 0, 20);
			
			ce.acelerar(30);
			
			ce.visualizar();
			
		} catch (Exception e) {
			System.err.println("Erro: "+ e.getMessage());
		}
	}
	
	static void aceleracaoInvalida() {
		System.out.println("\nCaso 2: Aceleração invalida: ");
		try {
			CarroEletrico ce = new CarroEletrico("Tesla Model 2", 0, 100);
			
			ce.acelerar(-1);
			
			ce.visualizar();
			
		} catch (Exception e) {
			System.err.println("Erro: "+ e.getMessage());
		}
	}
	
	static void bateriaInsuficiente() {
		System.out.println("\nCaso 3: bateria insuficiente: ");
		try {
			CarroEletrico ce = new CarroEletrico("Tesla Model 1", 0, 10);
			
			ce.acelerar(50);
			
			ce.visualizar();
			
		} catch (Exception e) {
			System.err.println("Erro: "+ e.getMessage());
		}
	}
	
	static void nivelBateriaNegativo() {
		System.out.println("\nCaso 4: bateria negativa: ");
		try {
			CarroEletrico ce = new CarroEletrico("Tesla Model 1", 0, -10);
			
			ce.acelerar(50);
			
			ce.visualizar();
			
		} catch (Exception e) {
			System.err.println("Erro: "+ e.getMessage());
		}
	}
	
	static void bateriaAcima100() {
		System.out.println("\nCaso 1: bateria insuficiente: ");
		try {
			CarroEletrico ce = new CarroEletrico("Tesla Model 1", 0, 10);
			
			ce.acelerar(50);
			
			ce.visualizar();
			
		} catch (Exception e) {
			System.err.println("Erro: "+ e.getMessage());
		}
	}


}
