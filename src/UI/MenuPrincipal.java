package UI;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.InputStream;
import Graficos.Background;
import MainPackage.GameState;
import MainPackage.GameStateManager;
import Musica.MusicPlayer;
import Musica.VolumeManager;

public class MenuPrincipal extends GameState {
    private Background bg;
    private int currentChoice = 0;
    private String[] mainOptions = {
            "Niveles",
            "Opciones/Ayuda",
            "Salir"
    };
    private Color titleColor;
    private Font titleFont;
    private Font menuFont;
    private MusicPlayer musicPlayer;
    private MusicPlayer savedMusicPlayer;
    public MenuPrincipal(GameStateManager gsm) {
        this.gsm = gsm;
        try {
            bg = new Background("/Backgrounds/menu.gif", 1);
            bg.setPosition(1280, 720);
            bg.setVector(-0.5, 0);
            titleColor = new Color(255, 255, 255);
            InputStream is = getClass().getResourceAsStream("/fonts/CyberpunkCraftpixPixel.otf");
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, is);
            titleFont = customFont.deriveFont(Font.PLAIN, 45);
            is = getClass().getResourceAsStream("/fonts/PixeloidSans-Bold.ttf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, is);
            menuFont = customFont.deriveFont(Font.PLAIN, 32);
            musicPlayer = new MusicPlayer("/Music/Menu.wav");
            musicPlayer.playLoop();
            VolumeManager.registerMusicPlayer(musicPlayer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void init() {}
    public void update() {
        bg.update();
    }
    public void draw(Graphics2D g) {
        bg.draw(g);
        g.setColor(titleColor);
        g.setFont(titleFont);
        g.drawString("Hikari Rebellion", 460, 320);
        g.setFont(menuFont);
        for (int i = 0; i < mainOptions.length; i++) {
            if (i == currentChoice) {
                g.setColor(Color.ORANGE);
            } else {
                g.setColor(Color.GREEN);
            }
            g.drawString(mainOptions[i], 600, 360 + i * 30);
        }
    }
    private void select() {
        switch (currentChoice) {
            case 0:
                savedMusicPlayer=musicPlayer;
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENULEVELS);
                break;
            case 1:
                savedMusicPlayer=musicPlayer;
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENUOPCIONES);
                break;
            case 2:
                musicPlayer.stop();
                System.exit(0);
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
                currentChoice = mainOptions.length - 1;
            }
        }
        if (k == KeyEvent.VK_DOWN) {
            currentChoice++;
            if (currentChoice == mainOptions.length) {
                currentChoice = 0;
            }
        }
    }
    public void keyReleased(int k) {}
    public void onReturnToMenuPrincipal() {
        if (savedMusicPlayer != null) {
            musicPlayer=savedMusicPlayer;
            musicPlayer.playLoop();
        }
    }
}
