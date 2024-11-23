package Interfaces;

import Graficos.Background;
import Graficos.BackgroundN;
import java.awt.*;
import java.io.InputStream;

public class GameOverScreen {
    private Background bg;
    private boolean exitSelected;
    public GameOverScreen(String backgroundPath) {
        bg = new Background(backgroundPath, 0);
        exitSelected = false;
    }
    public void toggleExitOption() {
        exitSelected = !exitSelected;
    }
    public boolean isExitSelected() {
        return exitSelected;
    }
    public void draw(Graphics2D g, int width, int height) {
        bg.draw(g);
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, width, height);
        Font customFont;
        try {
            InputStream is = getClass().getResourceAsStream("/fonts/PixeloidMono.ttf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (Exception e) {
            customFont = new Font("Arial", Font.BOLD, 40);
        }
        g.setFont(customFont.deriveFont(40f));
        g.setColor(Color.WHITE);
        String gameOverText = "Game Over";
        int textWidth = g.getFontMetrics().stringWidth(gameOverText);
        g.drawString(gameOverText, (width - textWidth) / 2, height / 2 - 40);
        String exitText = "Salir al Menu";
        g.setFont(customFont.deriveFont(25f));
        textWidth = g.getFontMetrics().stringWidth(exitText);
        g.drawString(exitText, (width - textWidth) / 2, height / 2 + 40);
    }
}

