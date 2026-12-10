package rh.model;

public class Desenvolvedor extends Funcionario implements Bonificavel {
    private final int projetosConcluidos;

    public Desenvolvedor(String nome, String cpf, String matricula, double salarioBase,
                         String departamento, int projetosConcluidos) {
        super(nome, cpf, matricula, salarioBase, departamento);
        this.projetosConcluidos = projetosConcluidos;
    }

    /** R$ 300 por projeto concluído. */
    @Override public double calcularBonus() { return 300 * projetosConcluidos; }
    @Override public double calcularSalario() { return getSalarioBase() + calcularBonus(); }
}
