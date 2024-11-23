package Menus;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.InputStream;

import Graficos.Background;
import MainPackage.GameState;
import MainPackage.GameStateManager;
import Musica.MusicPlayer;
import Musica.VolumeManager;

public class MenuOpciones extends GameState {
    private Background bg;
    private int currentChoice = 0;
    private String[] options = {
            "Volumen",
            "Controles",
            "Volver"
    };
    private Color titleColor;
    private Font titleFont;
    private Font menuFont;
    private int volume = 40;
    private MusicPlayer musicPlayer;
    public MenuOpciones(GameStateManager gsm) {
        this.gsm = gsm;
        try {
            bg = new Background("/Backgrounds/menuopciones.gif", 1);
            bg.setPosition(1280, 720);
            bg.setVector(0, 0);
            titleColor = new Color(0, 0, 0, 255);
            InputStream is = getClass().getResourceAsStream("/fonts/CyberpunkCraftpixPixel.otf");
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, is);
            titleFont = customFont.deriveFont(Font.PLAIN, 45);
            is = getClass().getResourceAsStream("/fonts/PixeloidSans-Bold.ttf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, is);
            menuFont = customFont.deriveFont(Font.PLAIN, 32);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void init() {
        musicPlayer = new MusicPlayer("/Music/e.q.citymix3.wav");
        musicPlayer.playLoop();
        VolumeManager.registerMusicPlayer(musicPlayer);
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
        g.drawString("Opciones", 560, 320);
        g.setFont(menuFont);
        for (int i = 0; i < options.length; i++) {
            if (i == currentChoice) {
                g.setColor(Color.ORANGE);
            } else {
                g.setColor(Color.GREEN);
            }
            g.drawString(options[i], 600, 360 + i * 30);
        }
        if (currentChoice == 0) {
            g.setColor(Color.WHITE);
            g.drawString("Volumen: " + volume + "%", 600, 450);
        }
    }
    private void select() {
        switch (currentChoice) {
            case 0:
                volume = (volume + 10) % 110;
                VolumeManager.setVolume(volume / 100f);
                break;
            case 1:
                musicPlayer.stop();
                gsm.setState(GameStateManager.CONTROLES);
                break;
            case 2:
                gsm.setState(GameStateManager.MENUSTATE);
                GameState menuPrincipal = gsm.getGameState(GameStateManager.MENUSTATE);
                if (menuPrincipal instanceof MenuPrincipal) {
                    ((MenuPrincipal) menuPrincipal).onReturnToMenuPrincipal();
                }
                musicPlayer.stop();
                break;
        }
    }
    @Override
    public void keyPressed(int k) {
        if (k == KeyEvent.VK_ENTER) {
            select();
        }
        if (k == KeyEvent.VK_UP) {
            currentChoice--;
            if (currentChoice == -1) {
                currentChoice = options.length - 1;
            }
        }
        if (k == KeyEvent.VK_DOWN) {
            currentChoice++;
            if (currentChoice == options.length) {
                currentChoice = 0;
            }
        }
    }
    @Override
    public void keyReleased(int k) {}
}
