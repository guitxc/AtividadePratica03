package sistema.main;

import sistema.model.Administrador;
import sistema.model.Usuario;

public class TestaUsuarios {

	public static void main(String[] args) {

		usuarioValido();
		nomeVazio();
		emailInvalido();
		admValido();
		admInvalido();
		
	}
	
	static void usuarioValido() {
		System.out.println("\nCaso 1: Usuario valido");
		try {
			Usuario u = new Usuario("Guilherme", "gui@email.com");
			u.visualizar();
		} catch (Exception e) {
			System.err.println("Erro: " + e.getMessage());
		}
	}
	
	static void nomeVazio() {
		System.out.println("\nCaso 2: Nome vazio");
		try {
			Usuario u = new Usuario("    ", "gui@email.com");
			u.visualizar();
		} catch (Exception e) {
			System.err.println("Erro: " + e.getMessage());
		}
	}
	
	static void emailInvalido() {
		System.out.println("\nCaso 3: Email invalido");
		try {
			Usuario u = new Usuario("Joao", "joaoarrobaemail.com");
			u.visualizar();
		} catch (Exception e) {
			System.err.println("Erro: " + e.getMessage());
		}
	}
	
	static void admValido() {
		System.out.println("\nCaso 4: Administrador valido");
		try {
			Administrador a = new Administrador("Guilherme Adm", "guiadm@email.com.br", "Gerente");
			a.visualizar();
		} catch (Exception e) {
			System.err.println("Erro: " + e.getMessage());
		}
	}
	
	static void admInvalido() {
		System.out.println("\nCaso 5: Administrador invalido");
		try {
			Administrador a = new Administrador("     ", "guiadm%%%email.com.br.br", "Chefe");
			a.visualizar();
		} catch (Exception e) {
			System.err.println("Erro: " + e.getMessage());
		}
	}

}
