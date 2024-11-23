package Interfaces;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;

public class MenuPausa {
    private boolean paused;
    private boolean exitSelected;
    private boolean exitTriggered;
    public MenuPausa() {
        paused = false;
        exitSelected = false;
        exitTriggered = false;
    }
    public boolean isPaused() {
        return paused;
    }
    public boolean isExitSelected() {
        return exitSelected;
    }
    public boolean isExitTriggered() {
        return exitTriggered;
    }
    public void togglePause() {
        paused = !paused;
        if (!paused) {
            exitSelected = false;
            exitTriggered = false;
        }
    }
    public void toggleExitOption() {
        exitSelected = !exitSelected;
    }
    public void confirmExit() {
        if (exitSelected) {
            exitTriggered = true;
        }
    }
    public void draw(Graphics2D g, int width, int height) {
        if (!paused) return;
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, width, height);
        Font customFont;
        try {
            InputStream is = getClass().getResourceAsStream("/fonts/CyberpunkCraftpixPixel.otf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException | IOException e) {
            customFont = new Font("Arial", Font.BOLD, 40);
        }
        g.setColor(Color.WHITE);
        g.setFont(customFont.deriveFont(40f));
        String pausedText = "Pausado";
        int textWidth = g.getFontMetrics().stringWidth(pausedText);
        g.drawString(pausedText, (width - textWidth) / 2, height / 2 - 40);
        g.setFont(customFont.deriveFont(20f));
        String continueText = exitSelected ? "Presiona ENTER para salir" : "Salir al Menú";
        String exitText = exitSelected ? "Salir al Menú" : "Presiona ESC para continuar";
        textWidth = g.getFontMetrics().stringWidth(continueText);
        g.drawString(continueText, (width - textWidth) / 2, height / 2 + 20);
        textWidth = g.getFontMetrics().stringWidth(exitText);
        g.drawString(exitText, (width - textWidth) / 2, height / 2 + 60);
    }
}

