import model.User;
import service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();
        Scanner scanner = new Scanner(System.in);

        int opcao;
        do {
            System.out.println("\n=== MENU USUÁRIOS ===");
            System.out.println("1 - Listar");
            System.out.println("2 - Adicionar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Remover");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    service.listarUsuarios().forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();
                    int id = service.gerarNovoId();
                    User novo = new User(id, nome, email, idade);
                    service.adicionarUsuario(novo);
                    System.out.println("Usuário adicionado!");
                    service.salvarNoArquivo();
                    break;
                case 3:
                    System.out.print("ID do usuário a atualizar: ");
                    int idAtualiza = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Novo nome: ");
                    String novoNome = scanner.nextLine();
                    System.out.print("Novo email: ");
                    String novoEmail = scanner.nextLine();
                    System.out.print("Nova idade: ");
                    int novaIdade = scanner.nextInt();
                    scanner.nextLine();
                    if (service.atualizarUsuario(idAtualiza, novoNome, novoEmail, novaIdade)) {
                        System.out.println("Atualizado com sucesso.");
                    } else {
                        System.out.println("Usuário não encontrado.");
                    }
                    break;
                case 4:
                    System.out.print("ID do usuário a remover: ");
                    int idRemove = scanner.nextInt();
                    scanner.nextLine();
                    if (service.removerUsuario(idRemove)) {
                        System.out.println("Removido com sucesso.");
                    } else {
                        System.out.println("Usuário não encontrado.");
                    }
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
