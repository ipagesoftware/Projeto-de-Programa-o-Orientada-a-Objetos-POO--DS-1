package rh.model;

public class Gerente extends Funcionario implements Bonificavel {
    private final int tamanhoEquipe;

    public Gerente(String nome, String cpf, String matricula, double salarioBase,
                   String departamento, int tamanhoEquipe) {
        super(nome, cpf, matricula, salarioBase, departamento);
        this.tamanhoEquipe = tamanhoEquipe;
    }

    /** 10% do salário base + R$ 100 por pessoa da equipe. */
    @Override public double calcularBonus() { return getSalarioBase() * 0.10 + 100 * tamanhoEquipe; }
    @Override public double calcularSalario() { return getSalarioBase() + calcularBonus(); }
}
