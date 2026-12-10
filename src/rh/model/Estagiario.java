package rh.model;

import rh.exception.ValidacaoException;

/** Salário fixo, sem bônus (não implementa Bonificavel). */
public class Estagiario extends Funcionario {

    public Estagiario(String nome, String cpf, String matricula, double salarioBase,
                      String departamento, int horasSemanais) {
        super(nome, cpf, matricula, salarioBase, departamento);
        if (horasSemanais > 30)
            throw new ValidacaoException("Estagiário não pode ter mais de 30h semanais.");
    }

    @Override public double calcularSalario() { return getSalarioBase(); }
}
