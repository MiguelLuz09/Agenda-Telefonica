import java.io.*;
import java.util.ArrayList;

public class Arquivo {
    public void salvar(ArrayList<Contato> contatos) {

        try (PrintWriter escritor = new PrintWriter(new FileWriter("contatos.txt"))) {
            for (Contato contato : contatos) {
                escritor.println(contato.nome + ";" + contato.telefone + ";" + contato.endereco);
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar os contatos!");
        }

    }

    public ArrayList<Contato> carregar() {
        ArrayList<Contato> lista = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(new FileReader("contatos.txt"))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {
                String[] dados = linha.split(";", 3);

                Contato contato = new Contato(
                        dados[0],
                        dados[1],
                        dados[2]);
                lista.add(contato);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo ainda nao existe. Criando nova agenda...");
        } catch (IOException e) {
            System.out.println("Erro ao carregar os contatos!");
        }

        return lista;
    }

}
