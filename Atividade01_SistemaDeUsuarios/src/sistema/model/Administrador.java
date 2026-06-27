package sistema.model;

public class Administrador extends Usuario{
	
	private String nivelDeAcesso;
	

	public Administrador(String nome, String email, String nivelDeAString) {
		super(nome, email);
		this.nivelDeAcesso = nivelDeAString;
	}


	public String getNivelDeAcesso() {
		return nivelDeAcesso;
	}


	public void setNivelDeAcesso(String nivelDeAcesso) {
		this.nivelDeAcesso = nivelDeAcesso;
	}
	
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Nivel de acesso: " + nivelDeAcesso);
	}

}
