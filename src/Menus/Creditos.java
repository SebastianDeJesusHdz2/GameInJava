package Menus;

import Graficos.Background;
import MainPackage.GameState;
import MainPackage.GameStateManager;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

public class Creditos extends GameState {
    private static final Color ACCENT = new Color(255, 195, 125);
    private static final Color MUTED = new Color(194, 209, 226);
    private final Background background = new Background("/Backgrounds/Win.png", 0);
    private final Font body = new Font(Font.SANS_SERIF, Font.PLAIN, 20);

    public Creditos(GameStateManager gsm) {
        this.gsm = gsm;
    }

    @Override
    public void init() {}

    @Override
    public void update() {}

    @Override
    public void draw(Graphics2D g) {
        background.draw(g);
        g.setColor(new Color(9, 17, 29, 225));
        g.fillRoundRect(70, 58, 1140, 604, 24, 24);
        g.setColor(ACCENT);
        g.setFont(body.deriveFont(Font.BOLD, 44f));
        g.drawString("Créditos", 112, 126);
        g.setColor(MUTED);
        g.setFont(body);
        g.drawString("Actividad de la materia de Programación Orientada a Objetos", 114, 161);
        g.setColor(new Color(102, 122, 144));
        g.drawLine(112, 183, 1168, 183);

        section(g, 114, "Arte y fondos", new String[][]{
                {"waneella", "Fondo del menú principal"},
                {"Pixel Jeff", "Mastermind · X-Team Radio"},
                {"Luna van Egdom", "Synthwave Style Elven City"},
                {"Soo Aguilar", "Animación del escritorio"},
                {"Jubilee (8pxl)", "Torii to Another Time"},
                {"Lennart Butz", "View over japanese City"},
                {"Alina_ino", "Neon city FREE"},
                {"Elthen", "Cacodaemon"}
        });

        section(g, 698, "Música y tipografía", new String[][]{
                {"vitalezzz", "E.Q. City · CC0 1.0"},
                {"glitchart y Zodik", "Mezclas 2 y 3 · CC BY 3.0"},
                {"GGBotNet", "Pixeloid · SIL OFL 1.1"},
                {"Vladislav Rublev", "CyberpunkCraftpixPixel"}
        });

        g.setColor(MUTED);
        g.setFont(body.deriveFont(17f));
        g.drawString("Fuentes, licencias y recursos pendientes en la carpeta Licencias.", 114, 594);
        g.setColor(ACCENT);
        g.setFont(body.deriveFont(Font.BOLD, 19f));
        g.drawString("Enter o Esc para volver", 114, 630);
    }

    private void section(Graphics2D g, int x, String heading, String[][] entries) {
        g.setColor(ACCENT);
        g.setFont(body.deriveFont(Font.BOLD, 23f));
        g.drawString(heading, x, 220);
        int y = 258;
        for (String[] entry : entries) {
            g.setColor(Color.WHITE);
            g.setFont(body.deriveFont(Font.BOLD, 17f));
            g.drawString(entry[0], x, y);
            g.setColor(MUTED);
            g.setFont(body.deriveFont(17f));
            g.drawString(entry[1], x + 180, y);
            y += 36;
        }
    }

    @Override
    public void keyPressed(int key) {
        if (key == KeyEvent.VK_ENTER || key == KeyEvent.VK_ESCAPE) gsm.setState(GameStateManager.MENUSTATE);
    }

    @Override
    public void keyReleased(int key) {}
}
