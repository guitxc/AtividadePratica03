package notificacao.util;

public class Validacao {
	private static final String REGEX_EMAIL = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
    private static final String REGEX_TELEFONE = "^[1-9]{2}9[0-9]{8}$"; 

    
        // Validação da Mensagem
        public static void validarMensagem(String mensagem) {
            if (mensagem == null || mensagem.trim().isEmpty()) {
                throw new IllegalArgumentException("Erro de Validação: A mensagem não pode ser nula ou vazia.");
            }
        }
    
        // Validação Específica para E-mail
        public static void validarEmail(String email) {
            if (email == null || !email.matches(REGEX_EMAIL)) {
                throw new IllegalArgumentException("Erro de Validação: Formato de e-mail inválido.");
            }
        }
    
        // Validação Telefone
        public static void validarTelefone(String telefone) {
            if (telefone == null) {
                throw new IllegalArgumentException("Erro de Validação: O telefone não pode ser nulo.");
            }
            
            String apenasNumeros = telefone.replaceAll("[\\s-]", "");
            
            if (!apenasNumeros.matches(REGEX_TELEFONE)) {
                throw new IllegalArgumentException("Erro de Validação: O telefone deve conter DDD + 9 dígitos (Ex: 11999999999).");
            }
        }
    
        // Validação Destinatário
        public static void validarDestinatario(String destinatario) {
            if (destinatario == null || destinatario.trim().isEmpty()) {
                throw new IllegalArgumentException("Erro de Validação: O destinatário não pode ser nulo ou vazio.");
            }
            if (destinatario.contains("@")) {
                validarEmail(destinatario);
            } else {
                validarTelefone(destinatario);
            }
        }
    }
