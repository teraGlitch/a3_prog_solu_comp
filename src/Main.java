import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Projeto> projetos = new ArrayList<>();
    private static ArrayList<Equipe> equipes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Cadastrar Usuário");
            System.out.println("2. Listar Usuários");
            System.out.println("3. Cadastrar Projeto");
            System.out.println("4. Listar Projetos");
            System.out.println("5. Cadastrar Equipe");
            System.out.println("6. Listar Equipes");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida. Tente novamente.");
                opcao = -1;
            }
            switch (opcao) {
                case 1:
                    cadastrarUsuario();
                    break;
                case 2:
                    listarUsuarios();
                    break;
                case 3:
                    cadastrarProjeto();
                    break;
                case 4:
                    listarProjetos();
                    break;
                case 5:
                    cadastrarEquipe();
                    break;
                case 6:
                    listarEquipes();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarUsuario() {
        System.out.println("\n--- Cadastro de Usuário ---");
        try {
            System.out.print("Nome completo: ");
            String nome = scanner.nextLine();
            System.out.print("CPF: ");
            String cpf = scanner.nextLine();
            System.out.print("E-mail: ");
            String email = scanner.nextLine();
            System.out.print("Cargo: ");
            String cargo = scanner.nextLine();
            System.out.print("Login: ");
            String login = scanner.nextLine();
            System.out.print("Senha: ");
            String senha = scanner.nextLine();
            System.out.print("Perfil (1-Administrador, 2-Gerente, 3-Colaborador): ");
            int perfil = Integer.parseInt(scanner.nextLine());
            Usuario u;
            switch (perfil) {
                case 1:
                    u = new Administrador(nome, cpf, email, cargo, login, senha);
                    break;
                case 2:
                    u = new Gerente(nome, cpf, email, cargo, login, senha);
                    break;
                case 3:
                    u = new Colaborador(nome, cpf, email, cargo, login, senha);
                    break;
                default:
                    System.out.println("Perfil inválido.");
                    return;
            }
            usuarios.add(u);
            System.out.println("Usuário cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar usuário: " + e.getMessage());
        }
    }

    private static void listarUsuarios() {
        System.out.println("\n--- Lista de Usuários ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            for (Usuario u : usuarios) {
                u.exibirInfo();
                System.out.println("---");
            }
        }
    }

    private static void cadastrarProjeto() {
        System.out.println("\n--- Cadastro de Projeto ---");
        try {
            System.out.print("Nome do projeto: ");
            String nome = scanner.nextLine();
            System.out.print("Descrição: ");
            String descricao = scanner.nextLine();
            System.out.print("Data de início (dd/MM/yyyy): ");
            String dataInicioStr = scanner.nextLine();
            System.out.print("Data de término prevista (dd/MM/yyyy): ");
            String dataFimStr = scanner.nextLine();
            System.out.print("Status (em andamento, concluído, cancelado): ");
            String status = scanner.nextLine();
            if (usuarios.isEmpty()) {
                System.out.println("Cadastre pelo menos um usuário antes de criar um projeto.");
                return;
            }
            System.out.println("Escolha o responsável pelo projeto:");
            for (int i = 0; i < usuarios.size(); i++) {
                System.out.println(i + ": " + usuarios.get(i).getNomeCompleto() + " (" + usuarios.get(i).getPerfil() + ")");
            }
            int idx = Integer.parseInt(scanner.nextLine());
            Usuario responsavel = usuarios.get(idx);
            Date dataInicio = new java.text.SimpleDateFormat("dd/MM/yyyy").parse(dataInicioStr);
            Date dataFim = new java.text.SimpleDateFormat("dd/MM/yyyy").parse(dataFimStr);
            Projeto p = new Projeto(nome, descricao, dataInicio, dataFim, status, responsavel);
            projetos.add(p);
            System.out.println("Projeto cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar projeto: " + e.getMessage());
        }
    }

    private static void listarProjetos() {
        System.out.println("\n--- Lista de Projetos ---");
        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.");
        } else {
            for (Projeto p : projetos) {
                p.exibirProjeto();
                System.out.println("---");
            }
        }
    }

    private static void cadastrarEquipe() {
        System.out.println("\n--- Cadastro de Equipe ---");
        try {
            System.out.print("Nome da equipe: ");
            String nome = scanner.nextLine();
            System.out.print("Descrição: ");
            String descricao = scanner.nextLine();
            Equipe equipe = new Equipe(nome, descricao);
            if (usuarios.isEmpty()) {
                System.out.println("Cadastre pelo menos um usuário antes de criar uma equipe.");
                return;
            }
            System.out.println("Adicione membros à equipe (digite os índices separados por vírgula):");
            for (int i = 0; i < usuarios.size(); i++) {
                System.out.println(i + ": " + usuarios.get(i).getNomeCompleto() + " (" + usuarios.get(i).getPerfil() + ")");
            }
            String[] indices = scanner.nextLine().split(",");
            for (String idxStr : indices) {
                int idx = Integer.parseInt(idxStr.trim());
                if (idx >= 0 && idx < usuarios.size()) {
                    equipe.adicionarMembro(usuarios.get(idx));
                }
            }
            equipes.add(equipe);
            System.out.println("Equipe cadastrada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar equipe: " + e.getMessage());
        }
    }

    private static void listarEquipes() {
        System.out.println("\n--- Lista de Equipes ---");
        if (equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
        } else {
            for (Equipe e : equipes) {
                e.exibirEquipe();
                System.out.println("---");
            }
        }
    }
}