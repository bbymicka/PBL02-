import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class TreePanel extends JPanel {

    private BinarySearchTree tree;

    public TreePanel(BinarySearchTree tree) {
        this.tree = tree;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (tree.getRoot() != null) {
            drawNode(g, tree.getRoot(), getWidth() / 2, 50, getWidth() / 4);
        }
    }

    private void drawNode(Graphics g, Node node, int x, int y, int espaco) {
        if (node == null) {
            return;
        }

        g.setFont(new Font("Arial", Font.BOLD, 12));

        if (node.left != null) {
            g.setColor(Color.BLACK);
            g.drawLine(x, y, x - espaco, y + 70);
            drawNode(g, node.left, x - espaco, y + 70, espaco / 2);
        }

        if (node.right != null) {
            g.setColor(Color.BLACK);
            g.drawLine(x, y, x + espaco, y + 70);
            drawNode(g, node.right, x + espaco, y + 70, espaco / 2);
        }

        g.setColor(new Color(52, 152, 219));
        g.fillOval(x - 30, y - 20, 60, 40);

        g.setColor(Color.BLACK);
        g.drawOval(x - 30, y - 20, 60, 40);

        g.setColor(Color.WHITE);
        String texto = node.player.getNickname();
        int larguraTexto = g.getFontMetrics().stringWidth(texto);
        g.drawString(texto, x - larguraTexto / 2, y + 5);
    }
}