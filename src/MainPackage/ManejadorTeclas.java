package MainPackage;

import Entidades.Player;
import Musica.MusicPlayer;
import Musica.VolumeManager;
import java.awt.event.KeyEvent;

public class ManejadorTeclas {
    private Player player;
    private MusicPlayer musicPlayer;
    private GameStateManager gsm;
    public ManejadorTeclas(Player player, MusicPlayer musicPlayer, GameStateManager gsm) {
        this.player = player;
        this.musicPlayer = musicPlayer;
        this.gsm = gsm;
    }

    public void keyPressed(int k) {
        switch (k) {
            case KeyEvent.VK_LEFT:
                player.setLeft(true);
                break;
            case KeyEvent.VK_RIGHT:
                player.setRight(true);
                break;
            case KeyEvent.VK_W:
                player.setJumping(true);
                break;
            case KeyEvent.VK_R:
                player.setPunching(true);
                break;
            case KeyEvent.VK_M:
                musicPlayer.playLoop();
                VolumeManager.registerMusicPlayer(musicPlayer);
                break;
            case KeyEvent.VK_ESCAPE:
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENULEVELS);
                break;
            default:
                break;
        }
    }

    public void keyReleased(int k) {
        switch (k) {
            case KeyEvent.VK_LEFT:
                player.setLeft(false);
                break;
            case KeyEvent.VK_RIGHT:
                player.setRight(false);
                break;
            case KeyEvent.VK_W:
                player.setJumping(false);
                break;
            case KeyEvent.VK_R:
                player.setPunching(false);
                break;
            default:
                break;
        }
    }
}

