package notificacao.main;

import notificacao.model.Notificacao;
import notificacao.model.NotificacaoEmail;
import notificacao.model.NotificacaoSMS;

public class TestaNotificacao {

    public static void criarNotificacao(String tipo, String destinatario, String mensagem) {
        if (tipo == null) {
            throw new IllegalArgumentException("Erro: O tipo de notificação não pode ser nulo.");
        }

        Notificacao notificacao;

        if (tipo.equalsIgnoreCase("Email")) {
            notificacao = new NotificacaoEmail(destinatario);
        } else if (tipo.equalsIgnoreCase("SMS")) {
            notificacao = new NotificacaoSMS(destinatario);
        } else {
            throw new IllegalArgumentException("Erro: Tipo de notificação '" + tipo + "' é inexistente.");
        }

        notificacao.enviar(mensagem);
    }

    public static void testarEmailValido() {
        try {
            System.out.println("[Teste 1] Enviando Email Válido:");
            criarNotificacao("Email", "aluno@faculdade.edu.br", "Sua nota da Atividade 03 foi lançada!");
        } catch (Exception e) {
            System.out.println("Falha inesperada: " + e.getMessage());
        }
    }

    public static void testarSmsValido() {
        try {
            System.out.println("[Teste 2] Enviando SMS Válido:");
            criarNotificacao("SMS", "11912345678", "Seu token de segurança é: 9876");
        } catch (Exception e) {
            System.out.println("Falha inesperada: " + e.getMessage());
        }
    }

    public static void testarMensagemVazia() {
        try {
            System.out.println("[Teste 3] Validando Mensagem Vazia:");
            criarNotificacao("Email", "suporte@empresa.com", "   "); // Apenas espaços vazios
        } catch (Exception e) {
            System.out.println("Capturado com sucesso -> " + e.getMessage());
        }
    }

    public static void testarDestinatarioInvalido() {
        try {
            System.out.println("[Teste 4] Validando Destinatário Inválido:");
            criarNotificacao("SMS", "999-numero-errado", "Testando erro de telefone");
        } catch (Exception e) {
            System.out.println("Capturado com sucesso -> " + e.getMessage());
        }
    }

    public static void testarTipoInexistente() {
        try {
            System.out.println("[Teste 5] Validando Tipo Inexistente:");
            criarNotificacao("WhatsApp", "11955554444", "Esta mensagem deve falhar no tipo.");
        } catch (Exception e) {
            System.out.println("Capturado com sucesso -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("  INICIANDO BATERIA DE TESTES - ATIVIDADE 03     ");
        System.out.println("=================================================\n");

        testarEmailValido();
        System.out.println("-------------------------------------------------");

        testarSmsValido();
        System.out.println("-------------------------------------------------");

        testarMensagemVazia();
        System.out.println("-------------------------------------------------");

        testarDestinatarioInvalido();
        System.out.println("-------------------------------------------------");

        testarTipoInexistente();

        System.out.println("\n=================================================");
        System.out.println("  FIM DOS TESTES - TODAS AS EXCEÇÕES TRATADAS    ");
        System.out.println("=================================================");
    }
}
