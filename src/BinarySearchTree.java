public class BinarySearchTree {

    Node root;

    public BinarySearchTree() {
        this.root = null;
    }

    public Node getRoot() {
        return root;
    }

    public void insert(Player player) {
        root = insert(root, player);
    }

    private Node insert(Node current, Player player) {
        if (current == null) {
            return new Node(player);
        }

        if (player.getRanking() < current.player.getRanking()) {
            current.left = insert(current.left, player);

        } else if (player.getRanking() > current.player.getRanking()) {
            current.right = insert(current.right, player);

        } else {
            System.out.println("Ranking já existe na árvore: " + player.getRanking());
        }

        return current;
    }

    public boolean search(String name) {
        return search(root, name) != null;
    }

    public Player searchPlayer(String name) {
        return search(root, name);
    }

    private Player search(Node current, String name) {
        if (current == null) {
            return null;
        }

        if (current.player.getNickname().equalsIgnoreCase(name)) {
            return current.player;
        }

        Player leftResult = search(current.left, name);

        if (leftResult != null) {
            return leftResult;
        }

        return search(current.right, name);
    }

    public Player remove(String name) {
        Player player = searchPlayer(name);

        if (player == null) {
            return null;
        }

        root = remove(root, player.getRanking());
        return player;
    }

    private Node remove(Node current, int ranking) {
        if (current == null) {
            return null;
        }

        if (ranking < current.player.getRanking()) {
            current.left = remove(current.left, ranking);
        } else if (ranking > current.player.getRanking()) {
            current.right = remove(current.right, ranking);
        } else {

            if (current.left == null && current.right == null) {
                return null;
            }

            if (current.left == null) {
                return current.right;
            }

            if (current.right == null) {
                return current.left;
            }

            Node menorDaDireita = findMin(current.right);
            current.player = menorDaDireita.player;
            current.right = remove(current.right, menorDaDireita.player.getRanking());
        }

        return current;
    }

    private Node findMin(Node node) {
        if (node.left == null) {
            return node;
        }

        return findMin(node.left);
    }

    public void inOrder() {
        System.out.println("Jogadores em ordem de ranking:");
        inOrder(root);
    }

    private void inOrder(Node current) {
        if (current != null) {
            inOrder(current.left);
            System.out.println(current.player);
            inOrder(current.right);
        }
    }

    public void printTree() {
        System.out.println("Visualização da árvore:");
        printTree(root, "");
    }

    private void printTree(Node current, String prefix) {
        if (current != null) {
            System.out.println(prefix + current.player.getNickname() + " (" + current.player.getRanking() + ")");
            printTree(current.left, prefix + "L- ");
            printTree(current.right, prefix + "R- ");
        }
    }
}