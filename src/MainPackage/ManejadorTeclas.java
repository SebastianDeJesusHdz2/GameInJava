package MainPackage;

import Entidades.Player;
import Interfaces.MenuPausa;
import Musica.MusicPlayer;

import java.awt.event.KeyEvent;

public class ManejadorTeclas {
    private final Player player;
    private final MusicPlayer music;
    private final GameStateManager gsm;
    private final MenuPausa pause;
    private boolean leftArrow;
    private boolean rightArrow;
    private boolean leftLetter;
    private boolean rightLetter;

    public ManejadorTeclas(Player player, MusicPlayer music, GameStateManager gsm, MenuPausa pause) {
        this.player = player;
        this.music = music;
        this.gsm = gsm;
        this.pause = pause;
    }

    public void keyPressed(int key) {
        if (key == KeyEvent.VK_ESCAPE) {
            pause.togglePause();
            leftArrow = rightArrow = leftLetter = rightLetter = false;
            updateMovement();
            player.setJumping(false);
            return;
        }
        if (pause.isPaused()) {
            return;
        }
        switch (key) {
            case KeyEvent.VK_LEFT -> leftArrow = true;
            case KeyEvent.VK_RIGHT -> rightArrow = true;
            case KeyEvent.VK_A -> leftLetter = true;
            case KeyEvent.VK_D -> rightLetter = true;
            case KeyEvent.VK_W, KeyEvent.VK_UP, KeyEvent.VK_SPACE -> player.setJumping(true);
            case KeyEvent.VK_R -> player.startPunch();
            case KeyEvent.VK_M -> music.toggle();
            case KeyEvent.VK_Q -> {
                music.stop();
                gsm.setState(GameStateManager.MENULEVELS);
            }
            default -> { }
        }
        updateMovement();
    }

    public void keyReleased(int key) {
        switch (key) {
            case KeyEvent.VK_LEFT -> leftArrow = false;
            case KeyEvent.VK_RIGHT -> rightArrow = false;
            case KeyEvent.VK_A -> leftLetter = false;
            case KeyEvent.VK_D -> rightLetter = false;
            default -> { }
        }
        updateMovement();
    }

    private void updateMovement() {
        player.setLeft(leftArrow || leftLetter);
        player.setRight(rightArrow || rightLetter);
    }
}
