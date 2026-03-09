import com.portalrh.entity.Funcionarios;
import com.portalrh.entity.estagiario;

import java.time.Duration;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Scanner;

public class PortalRH {
    static HashSet<Funcionarios> Listafuncionarios = new HashSet<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int escolha;
        do {
            System.out.println("\n--- PORTAL RH ---");
            System.out.println("Boas vindas! Veja abaixo as opções:");
            System.out.println("1 - Criar Funcionario");
            System.out.println("2 - Remover Funcionario");
            System.out.println("3 - Registrar horarios");
            System.out.println("4 - Listar Funcionarios");
            System.out.println("5 - Sair");
            escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha) {
                case 1 -> CriarFuncionarios();
                case 2 -> RemoverFuncionario();
                case 3 -> RegistrarHorarios();
                case 4 -> Listarfuncionarios();
                case 5 -> System.out.println("Saindo do portal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (escolha != 5);
    }

    private static void Listarfuncionarios() {
        System.out.println("\n--- LISTA DE TODOS OS FUNCIONARIOS ---");
        if (Listafuncionarios.isEmpty()) {
            System.out.println("Nenhum funcionario foi encontrado.");
        } else {
            for (Funcionarios f : Listafuncionarios) {
                if (f.getHorastrabalhadas() == null) {
                    System.out.println("Nome: " + f.getNome() + " | Cargo: " + f.getCargo() + " | ID: " + f.getId() + " | HorasTrabalhadas: Sem registro");
                } else {
                    long horas = f.getHorastrabalhadas().toHours();
                    long minutos = f.getHorastrabalhadas().toMinutesPart();
                    System.out.println("Nome: " + f.getNome() + " | Cargo: " + f.getCargo() + " | ID: " + f.getId() + " | HorasTrabalhadas: " + horas + "h e " + minutos + "m");
                }
            }
        }
    }

    private static void RemoverFuncionario() {
        System.out.println("Digite o ID do funcionario que deseja remover: ");
        int id = scanner.nextInt();
        boolean removido = Listafuncionarios.removeIf(f -> f.getId() == id);
        if (removido) {
            System.out.println("Funcionário removido com sucesso!");
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    private static void CriarFuncionarios() {
        System.out.println("Digite o nome do funcionario: ");
        String nome = scanner.nextLine();

        System.out.println("Escolha o cargo do funcionário:");
        System.out.println("1 - Gerente");
        System.out.println("2 - Analista");
        System.out.println("3 - Coordenador");
        System.out.println("4 - Assistente");
        System.out.println("5 - Estagiário");
        int opcaoCargo = scanner.nextInt();
        scanner.nextLine();

        Funcionarios funcionarioNovo;

        switch (opcaoCargo) {
            case 1 -> funcionarioNovo = new com.portalrh.entity.gerente(nome);
            case 2 -> funcionarioNovo = new com.portalrh.entity.analista(nome);
            case 3 -> funcionarioNovo = new com.portalrh.entity.coordenador(nome);
            case 4 -> funcionarioNovo = new com.portalrh.entity.assistente(nome);
            case 5 -> funcionarioNovo = new estagiario(nome);
            default -> {
                System.out.println("Opção inválida! Criando como funcionário genérico.");
                funcionarioNovo = new Funcionarios(nome);
            }
        }

        Listafuncionarios.add(funcionarioNovo);
        System.out.println("Funcionário " + nome + " criado com sucesso! (ID: " + funcionarioNovo.getId() + ")");
    }

    private static void RegistrarHorarios() {
        if (Listafuncionarios.isEmpty()) {
            System.out.println("Lista de funcionarios vazia. Crie um funcionário primeiro.");
            return;
        }

        System.out.println("Digite o ID do funcionario: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Funcionarios funcionarioEncontrado = null;
        for (Funcionarios f : Listafuncionarios) {
            if (f.getId() == id) {
                funcionarioEncontrado = f;
                break;
            }
        }

        if (funcionarioEncontrado == null) {
            System.out.println("Erro: Funcionário não encontrado.");
            return;
        }

        if (!funcionarioEncontrado.PodeRegistrar) {
            System.out.println("Erro: O cargo de " + funcionarioEncontrado.getCargo() + " não precisa bater ponto!");
            return;
        }

        System.out.println("Funcionario encontrado: " + funcionarioEncontrado.getNome());

        try {
            System.out.println("Digite a data do registro (ex: 25/10/2023): ");
            String dataRegistro = scanner.nextLine();

            System.out.println("Digite o horario de entrada (ex: 08:00): ");
            LocalTime horarioEntrada = LocalTime.parse(scanner.nextLine());

            System.out.println("Digite o horario de saida (ex: 18:00): ");
            LocalTime horarioSaida = LocalTime.parse(scanner.nextLine());

            if (horarioEntrada.isBefore(LocalTime.of(6, 0)) || horarioSaida.isAfter(LocalTime.of(22, 0))) {
                System.out.println("Erro: O expediente deve ser realizado apenas entre 06:00 e 22:00.");
                return;
            }

            if (!horarioSaida.isAfter(horarioEntrada)) {
                System.out.println("Erro: O horário de saída deve ser maior que o horário de entrada.");
                return;
            }

            Duration horasTotal = Duration.between(horarioEntrada, horarioSaida).minusHours(1);

            long horasTrabalhadas = horasTotal.toHours();
            long horasExtras = horasTrabalhadas - 8;

            if (horasExtras > funcionarioEncontrado.horaExtraMax) {
                System.out.println("Erro: Limite excedido! " + funcionarioEncontrado.getCargo() + " pode fazer no máximo " + funcionarioEncontrado.horaExtraMax + " horas extras.");
                return;
            }

            funcionarioEncontrado.setHorastrabalhadas(horasTotal);
            System.out.println("Sucesso! Horas registradas para o dia " + dataRegistro + ".");

        } catch (Exception e) {
            System.out.println("Erro: Formato de horário inválido! Certifique-se de usar HH:mm (ex: 08:00).");
        }
    }
}