
import java.util.ArrayList;
import java.util.Iterator;

public class Agenda {
    ArrayList<Contato> contatos = new ArrayList<>();

    Arquivo arquivo = new Arquivo();
    
    public void carregarContatos() {
        contatos.addAll(arquivo.carregar());
    }

    public void cadastrarContato(String nome, String telefone, String endereco) {

        Contato novoContato = new Contato(nome, telefone, endereco);
        contatos.add(novoContato);
        arquivo.salvar(contatos);
        System.out.println("Contato cadastrado com sucesso!");
    }


    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado!");
            return;
        }

        for (Contato contato : contatos) {
            System.out.println("Nome: " + contato.nome);
            System.out.println("Telefone: " + contato.telefone);
            System.out.println("Endereco: " + contato.endereco);
            System.out.println("--------------------");
        }
    }

    public void editarContato(String nome) {
        for (Contato contato : contatos) {
            if (contato.nome.equalsIgnoreCase(nome)) {
                java.util.Scanner entrada = new java.util.Scanner(System.in);

                System.out.println("Novo telefone:");
                String telefone = entrada.nextLine();

                System.out.println("Novo endereco:");
                String endereco = entrada.nextLine();

                contato.atualizarDados(telefone, endereco);
                arquivo.salvar(contatos);
                System.out.println("Contato atualizado com sucesso!");
                return;
            }
        }

        System.out.println("Contato nao encontrado!");
    }


    public void apagarContato(String nome) {
        Iterator<Contato> iterator = contatos.iterator();
        while (iterator.hasNext()) {
            Contato contato = iterator.next();

            if (contato.nome.equalsIgnoreCase(nome)) {
                iterator.remove();
                arquivo.salvar(contatos);
                System.out.println("Contato apagado com sucesso!");
                return;
            }
        }

        System.out.println("Contato nao encontrado!");
    }
}
