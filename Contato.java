public class Contato {

    String nome;
    String telefone;
    String endereco;

    public Contato(String nome, String telefone, String endereco) {

        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;

    }

    public void atualizarDados(String telefone, String endereco) {
        this.telefone = telefone;
        this.endereco = endereco;
    }
}
