import javax.swing.JFrame;

public class TreeFrame extends JFrame {

    public TreeFrame(BinarySearchTree tree) {
        setTitle("Visualização da Árvore Binária de Busca");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new TreePanel(tree));
        setVisible(true);
    }
}