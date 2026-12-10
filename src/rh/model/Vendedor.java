package rh.model;

public class Vendedor extends Funcionario implements Bonificavel {
    private final double totalVendas;
    private final double comissaoPercentual;

    public Vendedor(String nome, String cpf, String matricula, double salarioBase,
                    String departamento, double totalVendas, double comissaoPercentual) {
        super(nome, cpf, matricula, salarioBase, departamento);
        this.totalVendas = totalVendas;
        this.comissaoPercentual = comissaoPercentual;
    }

    /** Comissão (%) sobre o total vendido. */
    @Override public double calcularBonus() { return totalVendas * comissaoPercentual / 100; }
    @Override public double calcularSalario() { return getSalarioBase() + calcularBonus(); }
}
