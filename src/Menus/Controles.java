package Menus;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.InputStream;
import Graficos.Background;
import MainPackage.GameState;
import MainPackage.GameStateManager;
import Musica.MusicPlayer;

public class Controles extends GameState {
    private Background bg;
    private int currentChoice = 0;
    private String[] options = {
            "Volver"
    };
    private String[] controles = {
            "Moverse: A / D o flechas izquierda / derecha",
            "Saltar: W, flecha arriba o espacio",
            "Golpear: Tecla R",
            "Activar o silenciar música: M",
            "Pausar nivel: Tecla ESC",
            "Salir del nivel: Tecla Q"
    };
    private Color titleColor;
    private Font titleFont;
    private Font menuFont;
    private Font controlesFont;
    private MusicPlayer musicPlayer;
    public Controles(GameStateManager gsm) {
        this.gsm = gsm;
        try {
            bg = new Background("/Backgrounds/Controles.gif", 1);
            bg.setPosition(1280, 720);
            bg.setVector(0, 0);
            titleColor = new Color(47, 255, 0, 255);
            InputStream is = getClass().getResourceAsStream("/fonts/CyberpunkCraftpixPixel.otf");
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, is);
            titleFont = customFont.deriveFont(Font.PLAIN, 45);
            is = getClass().getResourceAsStream("/fonts/PixeloidSans-Bold.ttf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, is);
            menuFont = customFont.deriveFont(Font.PLAIN, 32);
            controlesFont = customFont.deriveFont(Font.PLAIN, 28);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void init() {
        musicPlayer = new MusicPlayer("/Music/e.q._city.wav");
        musicPlayer.playLoop();
    }
    @Override
    public void update() {
        bg.update();
    }
    @Override
    public void draw(Graphics2D g) {
        bg.draw(g);
        g.setColor(titleColor);
        g.setFont(titleFont);
        g.drawString("Controles", 515, 320);

        g.setFont(controlesFont);
        g.setColor(Color.WHITE);
        for (int i = 0; i < controles.length; i++) {
            g.drawString(controles[i], 400, 360 + i * 30);
        }
        g.setFont(menuFont);
        for (int i = 0; i < options.length; i++) {
            if (i == currentChoice) {
                g.setColor(Color.ORANGE);
            } else {
                g.setColor(Color.GREEN);
            }
            g.drawString(options[i], 600, 550 + i * 30);
        }
    }
    private void select() {
        if (currentChoice == 0) {
            musicPlayer.stop();
            gsm.setState(GameStateManager.MENUOPCIONES);
        }
    }
    @Override
    public void keyPressed(int k) {
        if (k == KeyEvent.VK_ENTER) {
            select();
        }
    }
    @Override
    public void keyReleased(int k) {}
}

