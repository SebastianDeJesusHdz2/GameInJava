package MainPackage;

import Entidades.Player;
import Interfaces.MenuPausa;
import Musica.MusicPlayer;
import Musica.VolumeManager;

import java.awt.event.KeyEvent;

public class ManejadorTeclas {
    private Player player;
    private MusicPlayer musicPlayer;
    private GameStateManager gsm;
    private MenuPausa pauseMenu;
    public ManejadorTeclas(Player player, MusicPlayer musicPlayer, GameStateManager gsm, MenuPausa pauseMenu) {
        this.player = player;
        this.musicPlayer = musicPlayer;
        this.gsm = gsm;
        this.pauseMenu = pauseMenu;
    }
    public void keyPressed(int k) {
        if (pauseMenu.isPaused()) {
            if (k == KeyEvent.VK_ESCAPE) {
                pauseMenu.togglePause();
            }
            return;
        }
        switch (k) {
            case KeyEvent.VK_LEFT -> player.setLeft(true);
            case KeyEvent.VK_RIGHT -> player.setRight(true);
            case KeyEvent.VK_W -> player.setJumping(true);
            case KeyEvent.VK_R -> player.setPunching(true);
            case KeyEvent.VK_M -> {
                musicPlayer.playLoop();
                VolumeManager.registerMusicPlayer(musicPlayer);
            }
            case KeyEvent.VK_ESCAPE -> pauseMenu.togglePause();
            case KeyEvent.VK_Q -> {
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENULEVELS);
            }
            default -> {}
        }
    }
    public void keyReleased(int k) {
        if (pauseMenu.isPaused()) return;
        switch (k) {
            case KeyEvent.VK_LEFT -> player.setLeft(false);
            case KeyEvent.VK_RIGHT -> player.setRight(false);
            case KeyEvent.VK_W -> player.setJumping(false);
            case KeyEvent.VK_R -> player.setPunching(false);
            default -> {}
        }
    }
}

