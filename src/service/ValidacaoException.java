package service;

// Regra de negócio não atendida; a mensagem é mostrada ao usuário.
public class ValidacaoException extends RuntimeException {

    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}
