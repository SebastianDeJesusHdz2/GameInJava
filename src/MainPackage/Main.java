package MainPackage;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Hikari Rebellion");
            GamePanel game = new GamePanel();
            Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
            double scale = Math.min(1, Math.min((screen.width - 32.0) / GamePanel.WIDTH,
                    (screen.height - 64.0) / GamePanel.HEIGHT));
            game.setPreferredSize(new Dimension((int) (GamePanel.WIDTH * scale), (int) (GamePanel.HEIGHT * scale)));
            window.setContentPane(game);
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
            game.requestFocusInWindow();
        });
    }
}
