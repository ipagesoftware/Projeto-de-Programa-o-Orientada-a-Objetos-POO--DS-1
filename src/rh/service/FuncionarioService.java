package rh.service;

import rh.exception.FuncionarioNaoEncontradoException;
import rh.exception.ValidacaoException;
import rh.model.Funcionario;
import rh.repository.FuncionarioRepository;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Regras do sistema. */
public class FuncionarioService {
    private final FuncionarioRepository repository = new FuncionarioRepository();

    public void cadastrar(Funcionario f) {
        if (repository.buscarPorMatricula(f.getMatricula()).isPresent())
            throw new ValidacaoException("Matrícula já cadastrada: " + f.getMatricula());
        repository.salvar(f);
    }

    public Funcionario buscar(String matricula) {
        return repository.buscarPorMatricula(matricula)
                .orElseThrow(() -> new FuncionarioNaoEncontradoException(matricula));
    }

    public List<Funcionario> listar() { return repository.listar(); }

    public void remover(String matricula) { repository.remover(buscar(matricula)); }

    public void transferir(String matricula, String novoDepartamento) {
        if (novoDepartamento == null || novoDepartamento.isBlank())
            throw new ValidacaoException("Departamento não pode ser vazio.");
        buscar(matricula).setDepartamento(novoDepartamento.trim());
    }

    public double calcularFolha() {
        double total = 0;
        for (Funcionario f : repository.listar()) total += f.calcularSalario(); // polimorfismo
        return total;
    }

    /** Departamento -> funcionários (ordenado por nome do departamento). */
    public Map<String, List<Funcionario>> porDepartamento() {
        return repository.listar().stream().collect(
                Collectors.groupingBy(Funcionario::getDepartamento, TreeMap::new, Collectors.toList()));
    }
}
