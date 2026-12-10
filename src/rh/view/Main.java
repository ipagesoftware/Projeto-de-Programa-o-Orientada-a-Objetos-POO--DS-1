package rh.view;

import rh.exception.RhException;
import rh.model.*;
import rh.service.FuncionarioService;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** Menu de console do RH Fácil. */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final FuncionarioService service = new FuncionarioService();

    public static void main(String[] args) {
        carregarExemplos();
        int opcao;
        do {
            System.out.println("""

                    === RH FÁCIL - Gestão de Funcionários ===
                    1 - Cadastrar funcionário
                    2 - Listar todos
                    3 - Buscar por matrícula
                    4 - Calcular folha de pagamento
                    5 - Transferir de departamento
                    6 - Remover funcionário
                    7 - Relatório por departamento
                    0 - Sair""");
            opcao = lerInt("Opção: ");
            try {
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> System.out.println(service.buscar(lerTexto("Matrícula: ")));
                    case 4 -> System.out.printf("Folha total: R$ %.2f%n", service.calcularFolha());
                    case 5 -> {
                        service.transferir(lerTexto("Matrícula: "), lerTexto("Novo departamento: "));
                        System.out.println("Transferência concluída!");
                    }
                    case 6 -> {
                        service.remover(lerTexto("Matrícula: "));
                        System.out.println("Funcionário removido.");
                    }
                    case 7 -> relatorio();
                    case 0 -> System.out.println("Encerrando...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (RhException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrar() {
        System.out.println("Tipo: 1-Gerente 2-Desenvolvedor 3-Estagiário 4-Vendedor");
        int tipo = lerInt("Tipo: ");
        if (tipo < 1 || tipo > 4) {
            System.out.println("Tipo inválido.");
            return;
        }
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF (11 dígitos): ");
        String matricula = lerTexto("Matrícula: ");
        double salario = lerDouble("Salário base: ");
        String depto = lerTexto("Departamento: ");

        Funcionario f = switch (tipo) {
            case 1 -> new Gerente(nome, cpf, matricula, salario, depto, lerInt("Tamanho da equipe: "));
            case 2 -> new Desenvolvedor(nome, cpf, matricula, salario, depto, lerInt("Projetos concluídos: "));
            case 3 -> new Estagiario(nome, cpf, matricula, salario, depto, lerInt("Horas semanais: "));
            default -> new Vendedor(nome, cpf, matricula, salario, depto,
                    lerDouble("Total de vendas: "), lerDouble("Comissão (%): "));
        };
        service.cadastrar(f);
        System.out.println("Funcionário cadastrado!");
    }

    private static void listar() {
        List<Funcionario> lista = service.listar();
        if (lista.isEmpty()) System.out.println("Nenhum funcionário cadastrado.");
        else lista.forEach(System.out::println);
    }

    private static void relatorio() {
        for (Map.Entry<String, List<Funcionario>> e : service.porDepartamento().entrySet()) {
            double custo = e.getValue().stream().mapToDouble(Funcionario::calcularSalario).sum();
            System.out.printf("%n== %s (custo: R$ %.2f) ==%n", e.getKey(), custo);
            e.getValue().forEach(f -> System.out.println("  " + f));
        }
    }

    private static void carregarExemplos() {
        service.cadastrar(new Gerente("Ana Souza", "11111111111", "G001", 8000, "TI", 5));
        service.cadastrar(new Desenvolvedor("Bruno Lima", "22222222222", "D001", 5000, "TI", 3));
        service.cadastrar(new Estagiario("Carla Dias", "33333333333", "E001", 1500, "TI", 20));
        service.cadastrar(new Vendedor("Diego Rocha", "44444444444", "V001", 2500, "Vendas", 40000, 3));
    }

    private static String lerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private static int lerInt(String msg) {
        while (true) {
            try { return Integer.parseInt(lerTexto(msg)); }
            catch (NumberFormatException e) { System.out.println("Digite um número inteiro."); }
        }
    }

    private static double lerDouble(String msg) {
        while (true) {
            try { return Double.parseDouble(lerTexto(msg).replace(",", ".")); }
            catch (NumberFormatException e) { System.out.println("Digite um número válido."); }
        }
    }
}
