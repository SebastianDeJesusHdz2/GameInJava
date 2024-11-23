package Niveles;

import Fisica.TileMap;
import Interfaces.MenuPausa;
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
    private ArrayList<Slime> slimes; // Lista de enemigos
    private MusicPlayer musicPlayer;
    private HUD hud;
    private ManejadorTeclas Manejadorteclas;
    private MenuPausa Menupausa;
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

        bg = new BackgroundN("/BackgroundN/N1.png", 1, 6000, 720, 1280, 720);

        player = new Player(tileMap);
        player.setPosition(100, 316);

        slimes = new ArrayList<>(); // Inicializa la lista de slimes

        // Agrega slimes con posiciones específicas
        slimes.add(new Slime(tileMap, "/Entidades/SlimeRed.png"));
        slimes.get(0).setPosition(400, 316); // Posición inicial del primer slime

        slimes.add(new Slime(tileMap, "/Entidades/SlimeBlue.png"));
        slimes.get(1).setPosition(800, 316); // Posición inicial del segundo slime

        musicPlayer = new MusicPlayer("/Music/e.q._city.wav");
        hud = new HUD(player);
        Manejadorteclas = new ManejadorTeclas(player, musicPlayer, gsm, this);
        Menupausa = new MenuPausa();
    }

    public void update() {
        if (Menupausa.isPaused()) {
            if (Menupausa.isExitTriggered()) {
                musicPlayer.stop();
                gsm.setState(GameStateManager.MENULEVELS); // Cambia al menú niveles
            }
            return; // Bloquea la lógica del juego mientras está pausado
        }
        player.update();

        if (player.isDead()) {
            musicPlayer.stop();
            gsm.setState(GameStateManager.MENULEVELS);
            return;
        }
        // Actualiza la posición del mapa según la posición del jugador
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
            }
            if (player.intersects(s) && player.isPunching() && !s.isDead()) {
                s.hit(player.getPunchDamage());
            }
            if (s.intersects(player) && !s.isDead()) {
                player.setHit(true);
                player.hit(s.getDamage());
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
        hud.draw(g);
        g.scale(0.5,0.5);
        Menupausa.draw(g, GamePanel.WIDTH, GamePanel.HEIGHT);
    }
    public MenuPausa getPauseMenu() {
        return Menupausa;
    }
    public void keyPressed(int k) {
        Manejadorteclas.keyPressed(k);
    }
    public void keyReleased(int k) {
        Manejadorteclas.keyReleased(k);
    }
}




