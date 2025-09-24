public class Administrador extends Usuario {
    public Administrador(String nomeCompleto, String cpf, String email, String cargo, String login, String senha) {
        super(nomeCompleto, cpf, email, cargo, login, senha, "Administrador");
    }

    @Override
    public void exibirInfo() {
        System.out.println("[ADMINISTRADOR]");
        super.exibirInfo();
    }
}