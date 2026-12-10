package rh.repository;

import rh.model.Funcionario;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Guarda os funcionários em memória (ArrayList). */
public class FuncionarioRepository {
    private final List<Funcionario> funcionarios = new ArrayList<>();

    public void salvar(Funcionario f) { funcionarios.add(f); }

    public Optional<Funcionario> buscarPorMatricula(String matricula) {
        return funcionarios.stream().filter(f -> f.getMatricula().equals(matricula)).findFirst();
    }

    public List<Funcionario> listar() { return new ArrayList<>(funcionarios); }

    public void remover(Funcionario f) { funcionarios.remove(f); }
}
