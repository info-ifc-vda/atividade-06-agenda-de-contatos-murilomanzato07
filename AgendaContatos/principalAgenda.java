import java.util.ArrayList;
import java.util.List;

public class principalAgenda{
private List<contato> contatos;

    public principalAgenda() {
        this.contatos = new ArrayList<>();
    }

    public void incluirContato(contato contato) {
        this.contatos.add(contato);
        System.out.println("Contato " + contato.getNome() + " incluído com sucesso.");
    }

    public boolean excluirContato(String nome) {
        return contatos.removeIf(contato -> contato.getNome().equalsIgnoreCase(nome));
    }

    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("A agenda está vazia.");
            return;
        }

        System.out.println("\n--- Lista de Contatos na Agenda ---");
        for (contato contato : contatos) {
            System.out.println("---------------------------------");
            System.out.print(contato.toString());
        }
        System.out.println("---------------------------------");
    }
    
    public contato buscarContato(String nome) {
        for (contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome)) {
                return contato;
            }
        }
        return null;
    }
}