package Interfaces;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;

public class MenuPausa {
    private boolean paused;

    public MenuPausa() {
        paused = false;
    }

    public boolean isPaused() {
        return paused;
    }

    public void togglePause() {
        paused = !paused;
    }

    public void draw(Graphics2D g, int width, int height) {
        if (!paused) return;

        // Dibujar fondo semitransparente
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, width, height);

        // Configurar fuente personalizada o predeterminada
        Font customFont;
        try {
            InputStream is = getClass().getResourceAsStream("/fonts/CyberpunkCraftpixPixel.otf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException | IOException e) {
            customFont = new Font("Arial", Font.BOLD, 40);
        }

        // Dibujar texto "Pausado"
        g.setColor(Color.WHITE);
        g.setFont(customFont.deriveFont(40f));
        String pausedText = "Pausado";
        int textWidth = g.getFontMetrics().stringWidth(pausedText);
        g.drawString(pausedText, (width - textWidth) / 2, height / 2);
    }
}


