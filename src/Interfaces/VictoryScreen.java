package Interfaces;

import Graficos.Background;
import MainPackage.GamePanel;
import MainPackage.GameState;
import MainPackage.GameStateManager;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.InputStream;

public class VictoryScreen extends GameState {
    private Background bg;
    private boolean exitSelected;
    private GameStateManager gsm;

    public VictoryScreen(GameStateManager gsm) {
        this.gsm = gsm;
        bg = new Background("/Backgrounds/Win.png", 0);
        exitSelected = false;
    }

    @Override
    public void init() {
        exitSelected = false;
    }

    @Override
    public void update() {
        // No necesita actualizaciones dinámicas.
    }

    @Override
    public void draw(Graphics2D g) {
        bg.draw(g);
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);

        Font customFont;
        try {
            InputStream is = getClass().getResourceAsStream("/fonts/CyberpunkCraftpixPixel.otf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (Exception e) {
            customFont = new Font("Arial", Font.BOLD, 40);
        }

        g.setFont(customFont.deriveFont(40f));
        g.setColor(Color.WHITE);
        String victoryText = "¡Ganaste!";
        int textWidth = g.getFontMetrics().stringWidth(victoryText);
        g.drawString(victoryText, (GamePanel.WIDTH - textWidth) / 2, GamePanel.HEIGHT / 2 - 40);

        String exitText = "Presiona Enter para salir al menú";
        g.setFont(customFont.deriveFont(25f));
        textWidth = g.getFontMetrics().stringWidth(exitText);
        g.drawString(exitText, (GamePanel.WIDTH - textWidth) / 2, GamePanel.HEIGHT / 2 + 40);
    }

    @Override
    public void keyPressed(int k) {
        if (k == KeyEvent.VK_ENTER) {
            gsm.setState(GameStateManager.MENULEVELS);
        }
    }
    @Override
    public void keyReleased(int k) {
        // No es necesario manejar eventos de keyReleased.
    }
}


