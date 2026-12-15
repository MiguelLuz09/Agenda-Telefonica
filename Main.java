import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Agenda agenda = new Agenda();
        agenda.carregarContatos();
        int opcao = 0;

        while (opcao != 5) {

            System.out.println("Agenda Telefonica");

            System.out.println("1 - Cadastrar contato");
            System.out.println("2 - Editar contato");
            System.out.println("3 - Listar contatos");
            System.out.println("4 - Apagar contato");
            System.out.println("5 - Sair");

            System.out.println("Escolha uma opcao:");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:
                    System.out.println("Digite o nome:");
                    String nome = entrada.nextLine();

                    System.out.println("Digite o telefone:");
                    String telefone = entrada.nextLine();

                    System.out.println("Digite o endereco:");
                    String endereco = entrada.nextLine();

                    agenda.cadastrarContato(nome, telefone, endereco);
                    break;

                case 2:
                    System.out.println("Digite o nome do contato que deseja editar:");
                    String nomeEditar = entrada.nextLine();

                    agenda.editarContato(nomeEditar);
                    break;

                case 3:
                    agenda.listarContatos();
                    break;

                case 4:
                    System.out.println("Digite o nome do contato que deseja apagar:");
                    String nomeApagar = entrada.nextLine();

                    agenda.apagarContato(nomeApagar);
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opcao invalida");

            }
        }

        entrada.close();

    }
}