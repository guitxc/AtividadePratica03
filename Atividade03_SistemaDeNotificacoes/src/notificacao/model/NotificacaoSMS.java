package notificacao.model;

import notificacao.util.Validacao;

public class NotificacaoSMS extends Notificacao{

	public NotificacaoSMS(String destinatario) {
		Validacao.validarTelefone(destinatario);
		super(destinatario);
	}
	
	@Override
	public void enviar(String mensagem) {
		Validacao.validarMensagem(mensagem);
		System.out.println("Enviando SMS para " + getDestinatario());
		System.out.println("Mensagem: " + mensagem);
	}

}
