package MainPackage;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

public class GamePanel extends JPanel {
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;

    private final GameStateManager states = new GameStateManager();
    private final Set<Integer> heldKeys = new HashSet<>();
    private final Timer clock = new Timer(1000 / 60, event -> {
        states.update();
        repaint();
    });

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                int key = event.getKeyCode();
                if (heldKeys.add(key)) states.keyPressed(key);
            }

            @Override
            public void keyReleased(KeyEvent event) {
                int key = event.getKeyCode();
                if (heldKeys.remove(key)) states.keyReleased(key);
            }
        });
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent event) {
                heldKeys.forEach(states::keyReleased);
                heldKeys.clear();
            }
        });
    }

    @Override
    public void addNotify() {
        super.addNotify();
        clock.start();
    }

    @Override
    public void removeNotify() {
        clock.stop();
        super.removeNotify();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        double scale = Math.min((double) getWidth() / WIDTH, (double) getHeight() / HEIGHT);
        Graphics2D game = (Graphics2D) graphics.create();
        try {
            game.translate((getWidth() - WIDTH * scale) / 2, (getHeight() - HEIGHT * scale) / 2);
            game.scale(scale, scale);
            game.clipRect(0, 0, WIDTH, HEIGHT);
            game.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            game.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            states.draw(game);
        } finally {
            game.dispose();
        }
    }
}
