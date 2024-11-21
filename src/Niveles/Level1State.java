package Niveles;

import Fisica.TileMap;
import MainPackage.*;
import Graficos.*;
import Entidades.*;
import Musica.MusicPlayer;
import Musica.VolumeManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Level1State extends GameState {
    private TileMap tileMap;
    private BackgroundN bg;
    private Player player;
    private ArrayList<Slime> slimes; // Lista de enemigos
    private MusicPlayer musicPlayer;
    private BufferedImage healthBar;
    public Level1State(GameStateManager gsm) {
        this.gsm = gsm;
        init();
    }

    public void init() {
        tileMap = new TileMap(30);
        tileMap.loadTiles("/Tileset/escenario.png");
        tileMap.loadMap("/Niveles/level1-1.map");
        tileMap.setPosition(0, 0);
        tileMap.setTween(1);

        bg = new BackgroundN("/BackgroundN/N1.png", 1, 10752, 720, 1280, 720);

        player = new Player(tileMap);
        player.setPosition(100, 316);

        slimes = new ArrayList<>(); // Inicializa la lista de slimes

        // Agrega slimes con posiciones específicas
        slimes.add(new Slime(tileMap, "/Entidades/SlimeRed.png"));
        slimes.get(0).setPosition(400, 316); // Posición inicial del primer slime

        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png"));
        slimes.get(1).setPosition(800, 316); // Posición inicial del segundo slime

        musicPlayer = new MusicPlayer("/Music/e.q._city.wav");
        try {
            healthBar = ImageIO.read(getClass().getResourceAsStream("/TileSet/HealthBar1.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update() {
        player.update();

        if (player.isDead()) {
            musicPlayer.stop();
            gsm.setState(GameStateManager.MENULEVELS);
            return;
        }
        // Actualiza la posición del mapa según la posición del jugador
        tileMap.setPosition(
                GamePanel.WIDTH / 2 - player.getx(),
                GamePanel.HEIGHT / 2 - player.gety()
        );

        bg.setPosition(tileMap.getx(), tileMap.gety());

        // Actualiza los slimes
        for (int i = 0; i < slimes.size(); i++) {
            Slime s = slimes.get(i);
            s.update(player);
            if (s.isDead()) {
                slimes.remove(i);
                i--;
            }
            if (player.intersects(s) && player.isPunching() && !s.isDead()) {
                s.hit(player.getPunchDamage()); // Aplica daño al slime
            }
            if (s.intersects(player) && !s.isDead()) {
                player.setHit(true); // Marca al jugador como golpeado
                player.hit(s.getDamage()); // Aplica daño
            }
        }
    }

    public void draw(Graphics2D g) {
        bg.draw(g);
        g.scale(2.00,2.00);
        tileMap.draw(g);
        player.draw(g);

        // Dibuja los slimes
        for (Slime s : slimes) {
            s.draw(g);
        }
        int health = player.getHealth();
        int barWidth = healthBar.getWidth();
        for (int i = 0; i < health; i++) {
            g.drawImage(healthBar, 10 + i * barWidth, 10, null);
        }
        g.scale(0.5,0.5);
    }

    public void keyPressed(int k) {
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




