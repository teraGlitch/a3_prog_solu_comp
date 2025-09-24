public class Gerente extends Usuario {
    public Gerente(String nomeCompleto, String cpf, String email, String cargo, String login, String senha) {
        super(nomeCompleto, cpf, email, cargo, login, senha, "Gerente");
    }

    @Override
    public void exibirInfo() {
        System.out.println("[GERENTE]");
        super.exibirInfo();
    }
}