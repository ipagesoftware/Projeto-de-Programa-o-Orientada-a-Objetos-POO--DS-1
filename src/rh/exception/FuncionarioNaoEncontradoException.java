package rh.exception;

public class FuncionarioNaoEncontradoException extends RhException {
    public FuncionarioNaoEncontradoException(String matricula) {
        super("Funcionário não encontrado: matrícula " + matricula);
    }
}
