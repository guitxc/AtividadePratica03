package notificacao.model;

import notificacao.util.Validacao;

public class NotificacaoEmail extends Notificacao{

	public NotificacaoEmail(String destinatario) {
		Validacao.validarEmail(destinatario);
		super(destinatario);
	}
	
	@Override
	public void enviar(String mensagem) {
		Validacao.validarMensagem(mensagem);
		System.out.println("Enviando Email para " + getDestinatario());
		System.out.println("Mensagem: " + mensagem);
	}
}
