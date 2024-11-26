package Niveles;

import Fisica.TileMap;
import Interfaces.MenuPausa;
import MainPackage.*;
import Graficos.*;
import Entidades.*;
import Musica.MusicPlayer;
import java.awt.*;
import java.util.ArrayList;

public class Level2State extends GameState {
    private TileMap tileMap;
    private BackgroundN bg;
    private Player player;
    private HUD hud;
    private ArrayList<Slime> slimes;
    private MusicPlayer musicPlayer;
    private MenuPausa menuPausa;
    private ManejadorTeclas manejadorTeclas;
    private int lives;
    private boolean gameOver;
    private boolean victory;
    public Level2State(GameStateManager gsm) {
        this.gsm = gsm;
        this.lives = 3;
        this.gameOver = false;
        this.victory = false;
        this.menuPausa = new MenuPausa();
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
        slimes = new ArrayList<>();
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(0).setPosition(370, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(1).setPosition(1900, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(2).setPosition(2500, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(3).setPosition(2800, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeRed.png",3));
        slimes.get(4).setPosition(3000, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeRed.png",3));
        slimes.get(5).setPosition(3400, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeRed.png",3));
        slimes.get(6).setPosition(3700, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeRed.png",3));
        slimes.get(7).setPosition(4300, 316);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(8).setPosition(650, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(9).setPosition(770, 116);
        for (Slime s : slimes) {
            s.setInitialPosition(s.getx(), s.gety());
        }
        musicPlayer = new MusicPlayer("/Music/e.q.citymix2.wav");
        hud = new HUD(player);
        manejadorTeclas = new ManejadorTeclas(player, musicPlayer, gsm, menuPausa);
    }
    public void update() {
        if (menuPausa.isPaused()) return;
        if (gameOver) {
            lives = 3;
            gameOver = false;
            musicPlayer.stop();
            gsm.setState(GameStateManager.GAMEOVER);
            return;
        }
        if (victory) {
            lives = 3;
            victory = false;
            musicPlayer.stop();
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
        for (int i = 0; i < slimes.size(); i++) {
            Slime s = slimes.get(i);
            s.update(player);
            if (s.isDead()) {
                slimes.remove(i);
                i--;
                continue;
            }
            int slimeRow = s.gety() / tileMap.getTileSize();
            int slimeCol = s.getx() / tileMap.getTileSize();
            if (slimeRow >= 0 && slimeRow < tileMap.getNumRows() &&
                    slimeCol >= 0 && slimeCol < tileMap.getNumCols()) {
                int tileValue = tileMap.getRawValue(slimeRow, slimeCol);
                if (tileValue == 23) {
                    s.resetToInitialPosition();
                    continue;
                }
            }
            if (s.intersects(player) && !player.isPunching()) {
                player.hit(s.getDamage());
            }
            if (player.intersects(s) && player.isPunching() && !s.isDead()) {
                s.hit(player.getPunchDamage());
            }
        }
    }
    public void draw(Graphics2D g) {
        bg.draw(g);
        g.scale(2.00,2.00);
        tileMap.draw(g);
        player.draw(g);
        for (Slime s : slimes) {
            s.draw(g);
        }
        hud.draw(g);
        g.scale(0.5,0.5);
        menuPausa.draw(g, GamePanel.WIDTH, GamePanel.HEIGHT);
    }
    public void keyPressed(int k) {
        manejadorTeclas.keyPressed(k);
    }
    public void keyReleased(int k) {
        manejadorTeclas.keyReleased(k);
    }
}

