import java.util.Scanner;

public class Main {
    // A referência foi alterada de 'Agenda' para 'principalAgenda'
    private static principalAgenda agenda = new principalAgenda(); 
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        exibirMenuPrincipal();
    }

    private static void exibirMenuPrincipal() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== Agenda de Contatos =====");
            System.out.println("1. Incluir Novo contato");
            System.out.println("2. Listar Todos os Contatos");
            System.out.println("3. Excluir contato");
            System.out.println("4. Gerenciar (Add E-mail/telefone) contato Existente");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        incluirNovoContato();
                        break;
                    case 2:
                        agenda.listarContatos();
                        break;
                    case 3:
                        excluirContato();
                        break;
                    case 4:
                        gerenciarContato();
                        break;
                    case 0:
                        System.out.println("Saindo da Agenda. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
            }
        }
    }

    private static void incluirNovoContato() {
        System.out.println("\n--- INCLUIR NOVO CONTATO ---");
        System.out.print("Digite o nome do contato: ");
        String nome = scanner.nextLine();

        if (agenda.buscarContato(nome) != null) {
            System.out.println("Erro: contato com este nome já existe.");
            return;
        }

        contato novoContato = new contato(nome);
        
        adicionarEmailsETelefones(novoContato);
        
        agenda.incluirContato(novoContato);
    }
    
    private static void excluirContato() {
        System.out.println("\n--- EXCLUIR CONTATO ---");
        System.out.print("Digite o nome do contato a ser excluído: ");
        String nome = scanner.nextLine();

        if (agenda.excluirContato(nome)) {
            System.out.println("contato '" + nome + "' excluído com sucesso.");
        } else {
            System.out.println("Erro: contato '" + nome + "' não encontrado.");
        }
    }

    private static void gerenciarContato() {
        System.out.println("\n--- GERENCIAR CONTATO ---");
        System.out.print("Digite o nome do contato que deseja gerenciar: ");
        String nome = scanner.nextLine();

        contato contato = agenda.buscarContato(nome);

        if (contato == null) {
            System.out.println("Erro: contato '" + nome + "' não encontrado.");
            return;
        }

        System.out.println("Gerenciando: " + contato.getNome());
        adicionarEmailsETelefones(contato);
        System.out.println("Dados adicionados ao contato " + contato.getNome() + ".");
    }

    private static void adicionarEmailsETelefones(contato contato) {
        String resposta;

        do {
            System.out.print("Deseja adicionar um E-MAIL? (s/n): ");
            resposta = scanner.nextLine().toLowerCase();
            if (resposta.equals("s")) {
                System.out.print("  Endereço de E-mail: ");
                String endereco = scanner.nextLine();
                System.out.print("  Rótulo (ex: trabalho, pessoal): ");
                String rotulo = scanner.nextLine();
                contato.adicionarEmail(new email(endereco, rotulo));
                System.out.println("  E-mail adicionado.");
            }
        } while (resposta.equals("s"));

        do {
            System.out.print("Deseja adicionar um TELEFONE? (s/n): ");
            resposta = scanner.nextLine().toLowerCase();
            if (resposta.equals("s")) {
                System.out.print("  Número de telefone: ");
                String numero = scanner.nextLine();
                System.out.print("  Rótulo (ex: celular, casa): ");
                String rotulo = scanner.nextLine();
                contato.adicionarTelefone(new telefone(numero, rotulo));
                System.out.println("  telefone adicionado.");
            }
        } while (resposta.equals("s"));
    }
}