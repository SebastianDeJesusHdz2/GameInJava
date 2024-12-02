package Niveles;

import Fisica.TileMap;
import Interfaces.*;
import MainPackage.*;
import Graficos.*;
import Entidades.*;
import Musica.MusicPlayer;
import java.awt.*;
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
    private boolean gameOver;
    private boolean victory;
    public Level1State(GameStateManager gsm) {
        try {
        this.gsm = gsm;
        this.lives = 3;
        this.gameOver = false;
        this.victory = false;
        this.Menupausa = new MenuPausa();
        init();
        } catch (Exception e) {
            System.err.println("Error al inicializar el nivel 1: " + e.getMessage());
        }
    }
    public void init() {
        try {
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
        slimes.get(0).setPosition(300, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(1).setPosition(600, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(2).setPosition(820, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(3).setPosition(1200, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(4).setPosition(1400, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(5).setPosition(1600, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png",1));
        slimes.get(6).setPosition(2000, 86);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(7).setPosition(2700, 156);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(8).setPosition(3010, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(9).setPosition(3300, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(10).setPosition(3600, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(11).setPosition(4000, 86);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(12).setPosition(4260, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeGreen.png",2));
        slimes.get(13).setPosition(4400, 116);
        slimes.add(new Slime(tileMap, "/Entidades/SlimeRed.png",3));
        slimes.get(14).setPosition(5020, 66);
        for (Slime s : slimes) {
            s.setInitialPosition(s.getx(), s.gety());
        }
        musicPlayer = new MusicPlayer("/Music/e.q._city.wav");
        hud = new HUD(player);
        Manejadorteclas = new ManejadorTeclas(player, musicPlayer, gsm, Menupausa);
        } catch (Exception e) {
            System.err.println("Error al cargar recursos o inicializar objetos en el nivel 1: " + e.getMessage());
        }
    }
    public void update() {
        try {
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
            gsm.setState(GameStateManager.LEVEL2STATE);
            return;
        }
        if (Menupausa.isPaused()) return;
        player.update();
        if (player.isDead()) {
            lives--;
            if (lives > 0) {
                musicPlayer.stop();
                init();
            } else {
                gameOver = true;
            }
            return;
        }
        int currentRow = player.gety() / tileMap.getTileSize();
        int currentCol = player.getx() / tileMap.getTileSize();
        if (currentRow >= 0 && currentRow < tileMap.getNumRows() && currentCol >= 0 && currentCol < tileMap.getNumCols()) {
            int tileValue = tileMap.getRawValue(currentRow, currentCol);
            if (tileValue == 23) {
                player.hit(5);
                lives--;
                if (lives > 0) {
                    musicPlayer.stop();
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
        } catch (Exception e) {
            System.err.println("Error al actualizar el nivel 1: " + e.getMessage());
        }
    }
    public void draw(Graphics2D g) {
        try {
            bg.draw(g);
            g.scale(2.00, 2.00);
            tileMap.draw(g);
            player.draw(g);
            for (Slime s : slimes) {
                s.draw(g);
            }
            hud.draw(g);
            g.scale(0.5, 0.5);
            Menupausa.draw(g, GamePanel.WIDTH, GamePanel.HEIGHT);
        } catch (Exception e) {
            System.err.println("Error al dibujar el nivel 1: " + e.getMessage());
        }
    }
    public void keyPressed(int k) {
        try {
        Manejadorteclas.keyPressed(k);
        } catch (Exception e) {
            System.err.println("Error al procesar la pulsación de tecla del nivel 1: " + e.getMessage());
        }
    }
    public void keyReleased(int k) {
        try {
        Manejadorteclas.keyReleased(k);
        } catch (Exception e) {
            System.err.println("Error al procesar la liberación de tecla del nivel 1: " + e.getMessage());
        }
    }
}




