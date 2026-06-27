package veiculos.util;

public class Validacao {
	public static void validarAceleracao(int valor) {
		if (valor < 0) {
			throw new IllegalArgumentException("A aceleração deve ser um número inteiro e positivo!");
		}
	}
	
	public static void validarBateria(int nivel) {
		if (nivel <= 0 || nivel > 100) {
			throw new IllegalArgumentException("O nivel de bateria deve ser entre 0 e 100!");
		}
	}
	
	public static void validarBateriaInsuficiente(int consumo, int nivel) {
		if (consumo > nivel) {
			throw new IllegalArgumentException("Bateria insuficiente para realizar esta aceleração!");
		}
	}
	
	
}
