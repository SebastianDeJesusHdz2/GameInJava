package Niveles;

import Fisica.TileMap;
import Interfaces.*;
import MainPackage.*;
import Graficos.*;
import Entidades.*;
import Musica.MusicPlayer;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Level1State extends GameState {
    private TileMap tileMap;
    private BackgroundN bg;
    private Player player;
    private ArrayList<Slime> slimes;
    private MusicPlayer musicPlayer;
    private HUD hud;
    private ManejadorTeclas Manejadorteclas;
    private MenuPausa Menupausa;
    private int lives;
    private GameOverScreen gameOverScreen;
    private VictoryScreen victoryScreen;
    private boolean gameOver;
    private boolean victory;
    public Level1State(GameStateManager gsm) {
        this.gsm = gsm;
        this.lives = 3;
        this.gameOverScreen = new GameOverScreen("/Backgrounds/GameOver.png");
        this.victoryScreen = new VictoryScreen("/Backgrounds/Win.png");
        this.gameOver = false;
        this.victory = false;
        init();
    }
    public void init() {
        tileMap = new TileMap(30);
        tileMap.loadTiles("/Tileset/escenarioN1.png");
        tileMap.loadMap("/Niveles/level1-1.map");
        tileMap.setPosition(0, 0);
        tileMap.setTween(1);
        bg = new BackgroundN("/BackgroundN/N1.png", 1, 6000, 720, 1280, 720);
        player = new Player(tileMap);
        player.setPosition(100, 316);
        slimes = new ArrayList<>();
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(0).setPosition(400, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(1).setPosition(700, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(2).setPosition(1000, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(3).setPosition(1700, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(4).setPosition(2600, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(5).setPosition(3000, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(6).setPosition(3400, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(7).setPosition(3900, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(8).setPosition(4400, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(9).setPosition(4700, 316);
        musicPlayer = new MusicPlayer("/Music/e.q._city.wav");
        hud = new HUD(player);
        Manejadorteclas = new ManejadorTeclas(player, musicPlayer, gsm, this);
        Menupausa = new MenuPausa();
    }
    public void update() {
        if (gameOver) {
            if (gameOverScreen.isExitSelected()) {
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENULEVELS);
            }
            return;
        }
        if (victory) {
            if (victoryScreen.isExitSelected()) {
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENULEVELS);
            }
            return;
        }
        if (Menupausa.isPaused()) {
            if (Menupausa.isExitTriggered()) {
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENULEVELS);
            }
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
        if (currentRow < 0 || currentRow >= tileMap.getNumRows() ||
                currentCol < 0 || currentCol >= tileMap.getNumCols()) {
            return;
        }
        if (tileMap.getRawValue(currentRow, currentCol) == 24) {
            victory = true;
            return;
        }
        tileMap.setPosition(
                GamePanel.WIDTH / 4 - player.getx(),
                GamePanel.HEIGHT / 4 - player.gety()
        );
        bg.setPosition(tileMap.getx(), tileMap.gety());
        for (int i = 0; i < slimes.size(); i++) {
            Slime s = slimes.get(i);
            s.update(player); // Actualiza comportamiento del slime
            // Verificar si el slime está muerto
            if (s.isDead()) {
                slimes.remove(i);
                i--;
                continue;
            }
            // Daño al jugador si lo toca
            if (s.intersects(player) && !player.isPunching()) {
                player.hit(s.getDamage());
            }
            // Golpear slime si el jugador lo ataca
            if (player.intersects(s) && player.isPunching() && !s.isDead()) {
                s.hit(player.getPunchDamage());
            }
        }
    }
    public void draw(Graphics2D g) {
        if (gameOver) {
            gameOverScreen.draw(g, GamePanel.WIDTH, GamePanel.HEIGHT);
            return;
        }
        if (victory) {
            victoryScreen.draw(g, GamePanel.WIDTH, GamePanel.HEIGHT);
            return;
        }
        bg.draw(g);
        g.scale(2.00,2.00);
        tileMap.draw(g);
        player.draw(g);
        for (Slime s : slimes) {
            s.draw(g);
        }
        hud.draw(g);
        g.scale(0.5,0.5);
        Menupausa.draw(g, GamePanel.WIDTH, GamePanel.HEIGHT);
    }
    public MenuPausa getPauseMenu() {
        return Menupausa;
    }
    public void keyPressed(int k) {
        if (gameOver) {
            if (k == KeyEvent.VK_ENTER) {
                gameOverScreen.toggleExitOption();
            }
            return;
        }
        if (victory) {
            if (k == KeyEvent.VK_ENTER) {
                victoryScreen.toggleExitOption();
            }
            return;
        }
        Manejadorteclas.keyPressed(k);
    }
    public void keyReleased(int k) {
        Manejadorteclas.keyReleased(k);
    }
}




