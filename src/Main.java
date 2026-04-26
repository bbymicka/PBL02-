import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BinarySearchTree tree = new BinarySearchTree();

        MinhaArrayList<Player> jogadores = CsvReader.carregarJogadores("players.csv");

        for (int i = 0; i < jogadores.size(); i++) {
            tree.insert(jogadores.get(i));
        }

        System.out.println("CSV carregado com sucesso!");

        int opcao;

        do {
            System.out.println("\n===== MENU ABB RANKING =====");
            System.out.println("1 - Inserir jogador");
            System.out.println("2 - Buscar jogador por nickname");
            System.out.println("3 - Remover jogador por nickname");
            System.out.println("4 - Mostrar árvore no terminal");
            System.out.println("5 - Mostrar jogadores em ordem de ranking");
            System.out.println("6 - Abrir visualização gráfica");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o nickname: ");
                    String nickname = scanner.nextLine();

                    System.out.print("Digite o ranking: ");
                    int ranking = scanner.nextInt();
                    scanner.nextLine();

                    Player novoPlayer = new Player(nickname, ranking);
                    tree.insert(novoPlayer);

                    System.out.println("Jogador inserido com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite o nickname para buscar: ");
                    String nomeBusca = scanner.nextLine();

                    Player encontrado = tree.searchPlayer(nomeBusca);

                    if (encontrado != null) {
                        System.out.println("Jogador encontrado: " + encontrado);
                    } else {
                        System.out.println("Jogador não encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o nickname para remover: ");
                    String nomeRemover = scanner.nextLine();

                    Player removido = tree.remove(nomeRemover);

                    if (removido != null) {
                        System.out.println("Jogador removido: " + removido);
                    } else {
                        System.out.println("Jogador não encontrado.");
                    }
                    break;

                case 4:
                    tree.printTree();
                    break;

                case 5:
                    tree.inOrder();
                    break;

                case 6:
                    new TreeFrame(tree);
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}