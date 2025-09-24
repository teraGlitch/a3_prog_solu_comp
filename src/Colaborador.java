public class Colaborador extends Usuario {
    public Colaborador(String nomeCompleto, String cpf, String email, String cargo, String login, String senha) {
        super(nomeCompleto, cpf, email, cargo, login, senha, "Colaborador");
    }

    @Override
    public void exibirInfo() {
        System.out.println("[COLABORADOR]");
        super.exibirInfo();
    }
}