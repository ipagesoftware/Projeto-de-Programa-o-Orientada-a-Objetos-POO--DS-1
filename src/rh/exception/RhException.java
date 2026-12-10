package rh.exception;

/** Erro base do sistema. */
public class RhException extends RuntimeException {
    public RhException(String mensagem) {
        super(mensagem);
    }
}
