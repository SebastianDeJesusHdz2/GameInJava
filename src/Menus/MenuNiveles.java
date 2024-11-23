package Menus;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.InputStream;

import Graficos.Background;
import MainPackage.GameState;
import MainPackage.GameStateManager;
import Musica.MusicPlayer;
import Musica.VolumeManager;

public class MenuNiveles extends GameState {
    private Background bg;
    private int currentChoice = 0;
    private String[] levelOptions = {
            "Nivel 1",
            "Nivel 2",
            "Nivel 3",
            "Volver"
    };
    private Color titleColor;
    private Font titleFont;
    private Font menuFont;
    private MusicPlayer musicPlayer;
    public MenuNiveles(GameStateManager gsm) {
        this.gsm = gsm;
        try {
            bg = new Background("/Backgrounds/menuniveles.gif", 1);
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
    public void init() {
        musicPlayer = new MusicPlayer("/Music/e.q.citymix2.wav");
        musicPlayer.playLoop();
        VolumeManager.registerMusicPlayer(musicPlayer);
    }
    public void update() {
        bg.update();
    }
    public void draw(Graphics2D g) {
        bg.draw(g);
        g.setColor(titleColor);
        g.setFont(titleFont);
        g.drawString("Seleccionar Nivel", 420, 320);
        g.setFont(menuFont);
        for (int i = 0; i < levelOptions.length; i++) {
            if (i == currentChoice) {
                g.setColor(Color.ORANGE);
            } else {
                g.setColor(Color.GREEN);
            }
            g.drawString(levelOptions[i], 600, 360 + i * 30);
        }
    }
    private void select() {
        switch (currentChoice) {
            case 0:
                musicPlayer.stop();
                gsm.setState(GameStateManager.LEVEL1STATE);
                break;
            case 1:
                musicPlayer.stop();
                gsm.setState(GameStateManager.LEVEL2STATE);
                break;
            case 2:
                musicPlayer.stop();
                gsm.setState(GameStateManager.LEVEL3STATE);
                break;
            case 3:
                gsm.setState(GameStateManager.MENUSTATE);
                GameState menuPrincipal = gsm.getGameState(GameStateManager.MENUSTATE);
                if (menuPrincipal instanceof MenuPrincipal) {
                    ((MenuPrincipal) menuPrincipal).onReturnToMenuPrincipal();
                }
                musicPlayer.stop();
                break;
        }
    }
    public void keyPressed(int k) {
        if (k == KeyEvent.VK_ENTER) {
            select();
        }
        if (k == KeyEvent.VK_UP) {
            currentChoice--;
            if (currentChoice == -1) {
                currentChoice = levelOptions.length - 1;
            }
        }
        if (k == KeyEvent.VK_DOWN) {
            currentChoice++;
            if (currentChoice == levelOptions.length) {
                currentChoice = 0;
            }
        }
    }
    public void keyReleased(int k) {}
}