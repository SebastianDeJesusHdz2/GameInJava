package MainPackage;

import Entidades.Player;
import Interfaces.MenuPausa;
import Musica.MusicPlayer;
import Musica.VolumeManager;
import Niveles.Level1State;
import Niveles.Level2State;
import Niveles.Level3State;

import java.awt.event.KeyEvent;

public class ManejadorTeclas {
    private Player player;
    private MusicPlayer musicPlayer;
    private GameStateManager gsm;
    private Level1State levelState;
    public ManejadorTeclas(Player player, MusicPlayer musicPlayer, GameStateManager gsm, Level1State levelState) {
        this.player = player;
        this.musicPlayer = musicPlayer;
        this.gsm = gsm;
        this.levelState = levelState;
    }
    public void keyPressed(int k) {
        MenuPausa pauseMenu = levelState.getPauseMenu();
        if (pauseMenu.isPaused()) {
            if (k == KeyEvent.VK_ESCAPE) {
                pauseMenu.togglePause();
            } else if (k == KeyEvent.VK_ENTER) {
                if (pauseMenu.isExitSelected()) {
                    pauseMenu.confirmExit();
                }
            } else if (k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) {
                pauseMenu.toggleExitOption();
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
            default -> {}
        }
    }
    public void keyReleased(int k) {
        if (levelState.getPauseMenu().isPaused()) return;
        switch (k) {
            case KeyEvent.VK_LEFT -> player.setLeft(false);
            case KeyEvent.VK_RIGHT -> player.setRight(false);
            case KeyEvent.VK_W -> player.setJumping(false);
            case KeyEvent.VK_R -> player.setPunching(false);
            default -> {}
        }
    }
}

