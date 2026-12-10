package rh.exception;

/** Dado inválido (nome vazio, CPF errado, salário <= 0...). */
public class ValidacaoException extends RhException {
    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}
