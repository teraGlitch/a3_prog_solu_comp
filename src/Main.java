import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Locale;

public class Main {
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Projeto> projetos = new ArrayList<>();
    private static ArrayList<Equipe> equipes = new ArrayList<>();

    public static void main(String[] args) {
        // Garante que só é possível operar após cadastrar ao menos 1 administrador
        while (usuarios.stream().noneMatch(u -> "Administrador".equals(u.getPerfil()))) {
            JOptionPane.showMessageDialog(null, "Cadastre pelo menos um usuário com perfil Administrador para iniciar o sistema.", "Atenção", JOptionPane.WARNING_MESSAGE);
            cadastrarUsuarioSwing();
        }
        SwingUtilities.invokeLater(() -> criarJanelaPrincipal());
    }

    private static void criarJanelaPrincipal() {
        JFrame frame = new JFrame("Sistema de Gerenciamento de Projetos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(0, 1, 10, 10));

        JButton btnUsuario = new JButton("Cadastrar Usuário");
        JButton btnListarUsuario = new JButton("Listar Usuários");
        JButton btnProjeto = new JButton("Cadastrar Projeto");
        JButton btnListarProjeto = new JButton("Listar Projetos");
        JButton btnEquipe = new JButton("Cadastrar Equipe");
        JButton btnListarEquipe = new JButton("Listar Equipes");
        JButton btnSair = new JButton("Sair");
        JButton btnEditarProjeto = new JButton("Editar Projeto");

        btnUsuario.addActionListener(e -> cadastrarUsuarioSwing());
        btnListarUsuario.addActionListener(e -> listarUsuariosSwing());
        btnProjeto.addActionListener(e -> cadastrarProjetoSwing());
        btnListarProjeto.addActionListener(e -> listarProjetosSwing());
        btnEquipe.addActionListener(e -> cadastrarEquipeSwing());
        btnListarEquipe.addActionListener(e -> listarEquipesSwing());
        btnSair.addActionListener(e -> frame.dispose());
        btnEditarProjeto.addActionListener(e -> editarProjetoSwing());

        frame.add(btnUsuario);
        frame.add(btnListarUsuario);
        frame.add(btnEquipe);
        frame.add(btnListarEquipe);
        frame.add(btnProjeto);
        frame.add(btnListarProjeto);
        frame.add(btnEditarProjeto);
        frame.add(btnSair);

        frame.setVisible(true);
    }

    private static void cadastrarUsuarioSwing() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        JTextField nomeField = new JTextField();
        JTextField cpfField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField cargoField = new JTextField();
        JTextField loginField = new JTextField();
        JPasswordField senhaField = new JPasswordField();
        String[] perfis = {"Administrador", "Gerente", "Colaborador"};
        JComboBox<String> perfilBox = new JComboBox<>(perfis);

        panel.add(new JLabel("Nome completo:"));
        panel.add(nomeField);
        panel.add(new JLabel("CPF:"));
        panel.add(cpfField);
        panel.add(new JLabel("E-mail:"));
        panel.add(emailField);
        panel.add(new JLabel("Cargo:"));
        panel.add(cargoField);
        panel.add(new JLabel("Login:"));
        panel.add(loginField);
        panel.add(new JLabel("Senha:"));
        panel.add(senhaField);
        panel.add(new JLabel("Perfil:"));
        panel.add(perfilBox);

        int result = JOptionPane.showConfirmDialog(null, panel, "Cadastro de Usuário", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String nome = nomeField.getText();
                String cpf = cpfField.getText();
                String email = emailField.getText();
                String cargo = cargoField.getText();
                String login = loginField.getText();
                String senha = new String(senhaField.getPassword());
                int perfil = perfilBox.getSelectedIndex() + 1;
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
                        throw new Exception("Perfil inválido.");
                }

                usuarios.add(u);
                if (usuarios.stream().noneMatch(x -> "Administrador".equals(x.getPerfil()))) {
                    JOptionPane.showMessageDialog(null, "Atenção: Cadastre pelo menos um usuário com perfil Administrador para iniciar o sistema.", "Atenção", JOptionPane.WARNING_MESSAGE);
                    throw new Exception("Sem administradores para cadastro");
                }

                JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao cadastrar usuário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void listarUsuariosSwing() {
        StringBuilder sb = new StringBuilder();
        if (usuarios.isEmpty()) {
            sb.append("Nenhum usuário cadastrado.\n");
        } else {
            for (Usuario u : usuarios) {
                sb.append(u.getNomeCompleto()).append(" - ").append(u.getPerfil()).append("\n");
            }
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(350, 200));
        JOptionPane.showMessageDialog(null, scroll, "Lista de Usuários", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void cadastrarProjetoSwing() {
        if (usuarios.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cadastre pelo menos um usuário antes de criar um projeto.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Filtra apenas gerentes
        ArrayList<Usuario> gerentes = new ArrayList<>();
        for (Usuario u : usuarios) {
            if ("Gerente".equals(u.getPerfil())) {
                gerentes.add(u);
            }
        }
        if (gerentes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cadastre pelo menos um usuário com perfil Gerente para ser responsável pelo projeto.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Filtra equipes não alocadas
        ArrayList<Equipe> equipesDisponiveis = new ArrayList<>();
        for (Equipe eq : equipes) {
            boolean alocada = false;
            for (Projeto p : projetos) {
                if (p.getEquipe() != null && p.getEquipe().equals(eq)) {
                    alocada = true;
                    break;
                }
            }
            if (!alocada) {
                equipesDisponiveis.add(eq);
            }
        }
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        JTextField nomeField = new JTextField();
        JTextField descricaoField = new JTextField();
        JTextField dataInicioField = new JTextField();
        JTextField dataFimField = new JTextField();
        String[] statusArr = {"em andamento", "concluído", "cancelado"};
        JComboBox<String> statusBox = new JComboBox<>(statusArr);
        JComboBox<Usuario> responsavelBox = new JComboBox<>(gerentes.toArray(new Usuario[0]));
        JComboBox<Equipe> equipeBox = new JComboBox<>(equipesDisponiveis.toArray(new Equipe[0]));
        equipeBox.insertItemAt(null, 0); // Permite seleção de nenhuma equipe
        equipeBox.setSelectedIndex(0);

        panel.add(new JLabel("Nome do projeto:"));
        panel.add(nomeField);
        panel.add(new JLabel("Descrição:"));
        panel.add(descricaoField);
        panel.add(new JLabel("Data de início (formato local):"));
        panel.add(dataInicioField);
        panel.add(new JLabel("Data de término prevista (formato local):"));
        panel.add(dataFimField);
        panel.add(new JLabel("Status:"));
        panel.add(statusBox);
        panel.add(new JLabel("Responsável:"));
        panel.add(responsavelBox);
        panel.add(new JLabel("Equipe (opcional):"));
        panel.add(equipeBox);

        int result = JOptionPane.showConfirmDialog(null, panel, "Cadastro de Projeto", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String nome = nomeField.getText();
                String descricao = descricaoField.getText();
                String dataInicioStr = dataInicioField.getText();
                String dataFimStr = dataFimField.getText();
                String status = (String) statusBox.getSelectedItem();
                Usuario responsavel = (Usuario) responsavelBox.getSelectedItem();
                Equipe equipe = (Equipe) equipeBox.getSelectedItem();
                DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(Locale.getDefault());
                LocalDate dataInicio = LocalDate.parse(dataInicioStr, formatter);
                LocalDate dataFim = LocalDate.parse(dataFimStr, formatter);
                Projeto p = new Projeto(nome, descricao, dataInicio, dataFim, status, responsavel, equipe);
                projetos.add(p);
                JOptionPane.showMessageDialog(null, "Projeto cadastrado com sucesso!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao cadastrar projeto: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void listarProjetosSwing() {
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(Locale.getDefault());
        StringBuilder sb = new StringBuilder();
        if (projetos.isEmpty()) {
            sb.append("Nenhum projeto cadastrado.\n");
        } else {
            for (Projeto p : projetos) {
                sb.append(p.getNome()).append(" - ").append(p.getStatus()).append(" (Início: ").append(p.getDataInicio().format(formatter)).append(", Fim: ").append(p.getDataTerminoPrevista().format(formatter)).append(", Resp: ").append(p.getResponsavel().getNomeCompleto());
                if (p.getEquipe() != null) {
                    sb.append(", Equipe: ").append(p.getEquipe().getNome());
                } else {
                    sb.append(", Equipe: Nenhuma");
                }
                sb.append(")\n");
            }
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(350, 200));
        JOptionPane.showMessageDialog(null, scroll, "Lista de Projetos", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void cadastrarEquipeSwing() {
        if (usuarios.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cadastre pelo menos um usuário antes de criar uma equipe.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Filtra apenas usuários que não são administradores
        ArrayList<Usuario> membrosPossiveis = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (!"Administrador".equals(u.getPerfil())) {
                membrosPossiveis.add(u);
            }
        }
        if (membrosPossiveis.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cadastre pelo menos um gerente ou colaborador para criar uma equipe.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        JTextField nomeField = new JTextField();
        JTextField descricaoField = new JTextField();
        JList<Usuario> membrosList = new JList<>(membrosPossiveis.toArray(new Usuario[0]));
        membrosList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane membrosScroll = new JScrollPane(membrosList);
        membrosScroll.setPreferredSize(new Dimension(150, 80));

        panel.add(new JLabel("Nome da equipe:"));
        panel.add(nomeField);
        panel.add(new JLabel("Descrição:"));
        panel.add(descricaoField);
        panel.add(new JLabel("Membros (Ctrl+Clique para múltiplos):"));
        panel.add(membrosScroll);

        int result = JOptionPane.showConfirmDialog(null, panel, "Cadastro de Equipe", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String nome = nomeField.getText();
                String descricao = descricaoField.getText();
                Equipe equipe = new Equipe(nome, descricao);
                for (Usuario u : membrosList.getSelectedValuesList()) {
                    equipe.adicionarMembro(u);
                }
                equipes.add(equipe);
                JOptionPane.showMessageDialog(null, "Equipe cadastrada com sucesso!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao cadastrar equipe: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void listarEquipesSwing() {
        StringBuilder sb = new StringBuilder();
        if (equipes.isEmpty()) {
            sb.append("Nenhuma equipe cadastrada.\n");
        } else {
            for (Equipe e : equipes) {
                sb.append(e.getNome()).append(" - Membros: ");
                for (Usuario u : e.getMembros()) {
                    sb.append(u.getNomeCompleto()).append(", ");
                }
                if (!e.getMembros().isEmpty()) sb.setLength(sb.length() - 2);
                sb.append("\n");
            }
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(350, 200));
        JOptionPane.showMessageDialog(null, scroll, "Lista de Equipes", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void editarProjetoSwing() {
        if (projetos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum projeto cadastrado para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Projeto[] projetosArr = projetos.toArray(new Projeto[0]);
        Projeto projetoSelecionado = (Projeto) JOptionPane.showInputDialog(null, "Selecione o projeto para editar:", "Editar Projeto", JOptionPane.PLAIN_MESSAGE, null, projetosArr, projetosArr[0]);
        if (projetoSelecionado == null) return;

        // Filtra gerentes
        ArrayList<Usuario> gerentes = new ArrayList<>();
        for (Usuario u : usuarios) {
            if ("Gerente".equals(u.getPerfil())) {
                gerentes.add(u);
            }
        }
        // Filtra equipes disponíveis (não alocadas ou a já alocada neste projeto)
        ArrayList<Equipe> equipesDisponiveis = new ArrayList<>();
        for (Equipe eq : equipes) {
            boolean alocada = false;
            for (Projeto p : projetos) {
                if (p != projetoSelecionado && p.getEquipe() != null && p.getEquipe().equals(eq)) {
                    alocada = true;
                    break;
                }
            }
            if (!alocada || (projetoSelecionado.getEquipe() != null && projetoSelecionado.getEquipe().equals(eq))) {
                equipesDisponiveis.add(eq);
            }
        }
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        JTextField nomeField = new JTextField(projetoSelecionado.getNome());
        nomeField.setEditable(false);
        JTextField descricaoField = new JTextField(projetoSelecionado.getDescricao());
        descricaoField.setEditable(false);
        JTextField dataInicioField = new JTextField(projetoSelecionado.getDataInicio().format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(Locale.getDefault())));
        dataInicioField.setEditable(false);
        JTextField dataFimField = new JTextField(projetoSelecionado.getDataTerminoPrevista().format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(Locale.getDefault())));
        String[] statusArr = {"em andamento", "concluído", "cancelado"};
        JComboBox<String> statusBox = new JComboBox<>(statusArr);
        statusBox.setSelectedItem(projetoSelecionado.getStatus());
        JComboBox<Usuario> responsavelBox = new JComboBox<>(gerentes.toArray(new Usuario[0]));
        responsavelBox.setSelectedItem(projetoSelecionado.getResponsavel());
        JComboBox<Equipe> equipeBox = new JComboBox<>(equipesDisponiveis.toArray(new Equipe[0]));
        equipeBox.insertItemAt(null, 0);
        equipeBox.setSelectedItem(projetoSelecionado.getEquipe());

        panel.add(new JLabel("Nome do projeto:"));
        panel.add(nomeField);
        panel.add(new JLabel("Descrição:"));
        panel.add(descricaoField);
        panel.add(new JLabel("Data de início:"));
        panel.add(dataInicioField);
        panel.add(new JLabel("Data de término prevista:"));
        panel.add(dataFimField);
        panel.add(new JLabel("Status:"));
        panel.add(statusBox);
        panel.add(new JLabel("Responsável:"));
        panel.add(responsavelBox);
        panel.add(new JLabel("Equipe (opcional):"));
        panel.add(equipeBox);

        int result = JOptionPane.showConfirmDialog(null, panel, "Editar Projeto", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String dataFimStr = dataFimField.getText();
                String novoStatus = (String) statusBox.getSelectedItem();
                Usuario novoResponsavel = (Usuario) responsavelBox.getSelectedItem();
                Equipe novaEquipe = (Equipe) equipeBox.getSelectedItem();
                DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(Locale.getDefault());
                LocalDate novaDataFim = LocalDate.parse(dataFimStr, formatter);
                projetoSelecionado.setResponsavel(novoResponsavel);
                projetoSelecionado.setEquipe(novaEquipe);
                projetoSelecionado.setDataTerminoPrevista(novaDataFim);
                projetoSelecionado.setStatus(novoStatus);
                JOptionPane.showMessageDialog(null, "Projeto editado com sucesso!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao editar projeto: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}