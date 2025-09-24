import java.util.ArrayList;

public class Equipe {
    private String nome;
    private String descricao;
    private ArrayList<Usuario> membros;

    public Equipe(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.membros = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ArrayList<Usuario> getMembros() {
        return membros;
    }

    public void adicionarMembro(Usuario usuario) {
        membros.add(usuario);
    }

    public void exibirEquipe() {
        System.out.println("Equipe: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Membros:");
        for (Usuario u : membros) {
            u.exibirInfo();
            System.out.println("---");
        }
    }

    @Override
    public String toString() {
        return nome + " [" + membros.size() + " membro(s)]";
    }
}