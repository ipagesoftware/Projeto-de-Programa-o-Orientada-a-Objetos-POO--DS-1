package rh.model;

import rh.exception.ValidacaoException;

/** Classe base: dados comuns a todo funcionário. */
public abstract class Funcionario {
    private final String nome;
    private final String cpf;
    private final String matricula;
    private final double salarioBase;
    private String departamento;

    protected Funcionario(String nome, String cpf, String matricula,
                          double salarioBase, String departamento) {
        if (nome == null || nome.isBlank())
            throw new ValidacaoException("Nome não pode ser vazio.");
        if (cpf == null || !cpf.replaceAll("\\D", "").matches("\\d{11}"))
            throw new ValidacaoException("CPF deve ter 11 dígitos.");
        if (matricula == null || matricula.isBlank())
            throw new ValidacaoException("Matrícula não pode ser vazia.");
        if (salarioBase <= 0)
            throw new ValidacaoException("Salário deve ser maior que zero.");
        if (departamento == null || departamento.isBlank())
            throw new ValidacaoException("Departamento não pode ser vazio.");
        this.nome = nome.trim();
        this.cpf = cpf.trim();
        this.matricula = matricula.trim();
        this.salarioBase = salarioBase;
        this.departamento = departamento.trim();
    }

    /** Cada tipo de funcionário calcula o salário do seu jeito (polimorfismo). */
    public abstract double calcularSalario();

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    protected double getSalarioBase() { return salarioBase; }

    public String getTipo() { return getClass().getSimpleName(); }

    @Override
    public String toString() {
        return String.format("[%s] %s | CPF: %s | Matrícula: %s | Depto: %s | Salário: R$ %.2f",
                getTipo(), nome, cpf, matricula, departamento, calcularSalario());
    }
}
