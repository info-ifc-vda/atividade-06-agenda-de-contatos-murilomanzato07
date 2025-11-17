
import java.util.ArrayList;
import java.util.List;

public class contato {
    private String nome;
    private List<telefone> telefones;
    private List<email> emails;
        
    public contato(String nome){
        this.nome = nome;
        this.telefones = new ArrayList<>();
        this.emails = new ArrayList<>();
    }
    public void adicionarEmail(email email) {
        this.emails.add(email);
    }

    public void adicionarTelefone(telefone telefone) {
        this.telefones.add(telefone);
    }

    public String getNome() {
        return nome;
    }

    public List<email> getEmails() {
        return emails;
    }

    public List<telefone> getTelefones() {
        return telefones;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + 
               "\n  Emails: " + emails + 
               "\n  Telefones: " + telefones;
    }
}
