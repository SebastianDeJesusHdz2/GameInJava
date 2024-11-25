package Niveles;

import Fisica.TileMap;
import MainPackage.*;
import Graficos.*;
import Entidades.*;
import Musica.MusicPlayer;
import Musica.VolumeManager;
import java.awt.*;
import java.awt.event.KeyEvent;

public class Level2State extends GameState {
    private TileMap tileMap;
    private BackgroundN bg;
    private Player player;
    private HUD hud;
    private MusicPlayer musicPlayer;
    private int lives;
    private boolean gameOver;
    private boolean victory;
    public Level2State(GameStateManager gsm) {
        this.gsm = gsm;
        this.lives = 3;
        this.gameOver = false;
        this.victory = false;
        init();
    }
    public void init() {
        tileMap = new TileMap(30);
        tileMap.loadTiles("/Tileset/escenarioN2.png");
        tileMap.loadMap("/Niveles/level2-1.map");
        tileMap.setPosition(0, 0);
        tileMap.setTween(1);
        bg = new BackgroundN("/BackgroundN/N2.png", 1, 6000, 720, 1280, 720);
        player = new Player(tileMap);
        player.setPosition(100, 316);
        musicPlayer = new MusicPlayer("/Music/e.q.citymix2.wav");
        hud = new HUD(player);
    }
    public void update() {
        if (gameOver) {
            gsm.setState(GameStateManager.GAMEOVER);
            return;
        }
        if (victory) {
            gsm.setState(GameStateManager.VICTORY);
            return;
        }
        player.update();
        if (player.isDead()) {
            lives--;
            if (lives > 0) {
                init();
            } else {
                gameOver = true;
            }
            return;
        }
        int currentRow = player.gety() / tileMap.getTileSize();
        int currentCol = player.getx() / tileMap.getTileSize();
        if (currentRow >= 0 && currentRow < tileMap.getNumRows() &&
                currentCol >= 0 && currentCol < tileMap.getNumCols()) {
            int tileValue = tileMap.getRawValue(currentRow, currentCol);
            if (tileValue == 23) {
                player.hit(5);
                lives--;
                if (lives > 0) {
                    init();
                } else {
                    gameOver = true;
                }
                return;
            }
            if (tileValue == 24) {
                victory = true;
                return;
            }
        }
        tileMap.setPosition(
                GamePanel.WIDTH / 4 - player.getx(),
                GamePanel.HEIGHT / 4 - player.gety()
        );
        bg.setPosition(tileMap.getx(), tileMap.gety());
    }
    public void draw(Graphics2D g) {
        bg.draw(g);
        g.scale(2.00,2.00);
        tileMap.draw(g);
        player.draw(g);
        hud.draw(g);
        g.scale(0.5,0.5);
    }
    public void keyPressed(int k) {
        if (gameOver || victory) return;
        if (k == KeyEvent.VK_LEFT) player.setLeft(true);
        if (k == KeyEvent.VK_RIGHT) player.setRight(true);
        if (k == KeyEvent.VK_W) player.setJumping(true);
        if (k == KeyEvent.VK_R) player.setPunching(true);
        if (k == KeyEvent.VK_M) {
            musicPlayer.playLoop();
            VolumeManager.registerMusicPlayer(musicPlayer);
        }
        if (k == KeyEvent.VK_ESCAPE) {
            musicPlayer.stop();
            gsm.setState(GameStateManager.MENULEVELS);
        }
    }
    public void keyReleased(int k) {
        if (k == KeyEvent.VK_LEFT) player.setLeft(false);
        if (k == KeyEvent.VK_RIGHT) player.setRight(false);
        if (k == KeyEvent.VK_W) player.setJumping(false);
        if (k == KeyEvent.VK_R) player.setPunching(false);
    }
}

