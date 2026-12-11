package Niveles;

import Entidades.Jefe;
import Entidades.Player;
import Entidades.Slime;
import Fisica.TileMap;
import Graficos.BackgroundN;
import Graficos.HUD;
import Interfaces.MenuPausa;
import MainPackage.GamePanel;
import MainPackage.GameState;
import MainPackage.GameStateManager;
import MainPackage.ManejadorTeclas;
import Musica.MusicPlayer;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class PlatformLevel extends GameState {
    private static final int TILE_SIZE = 30;
    private static final int WORLD_SCALE = 2;
    private static final int HAZARD = 23;
    private static final int EXIT = 24;
    private static final int STARTING_LIVES = 3;
    private static final String[] SLIME_FILES = {"SlimeBlue.png", "SlimeGreen.png", "SlimeRed.png"};

    private final int number;
    private final int nextState;
    private final MusicPlayer music;
    private final MenuPausa pause = new MenuPausa();
    private final List<Slime> slimes = new ArrayList<>();
    private TileMap map;
    private BackgroundN background;
    private Player player;
    private Jefe boss;
    private HUD hud;
    private ManejadorTeclas keys;
    private int lives;

    PlatformLevel(GameStateManager gsm, int number, int nextState, String track) {
        this.gsm = gsm;
        this.number = number;
        this.nextState = nextState;
        music = new MusicPlayer("/Music/" + track);
    }

    @Override
    public void init() {
        lives = STARTING_LIVES;
        if (pause.isPaused()) {
            pause.togglePause();
        }
        map = new TileMap(TILE_SIZE, GamePanel.WIDTH / WORLD_SCALE, GamePanel.HEIGHT / WORLD_SCALE);
        map.loadTiles("/TileSet/escenarioN" + number + ".png");
        map.loadMap("/Niveles/level" + number + "-1.map");
        map.setTween(1);
        background = new BackgroundN("/BackgroundN/N" + number + ".png", 1,
                map.getWidth(), GamePanel.HEIGHT, GamePanel.WIDTH, GamePanel.HEIGHT);
        resetAttempt();
        music.playLoop();
    }

    private void resetAttempt() {
        player = new Player(map);
        player.setPosition(100, 316);
        hud = new HUD(player);
        keys = new ManejadorTeclas(player, music, gsm, pause);

        slimes.clear();
        spawnSlimes();
        if (number == 3) {
            boss = new Jefe(map, "/Entidades/Jefe.png", 1.1F);
            boss.setPosition(80, 50);
        }
        updateCamera();
    }

    protected abstract void spawnSlimes();

    protected void addSlime(int color, int x, int y) {
        Slime slime = new Slime(map, "/Entidades/" + SLIME_FILES[color - 1], color);
        slime.setInitialPosition(x, y);
        slime.resetToInitialPosition();
        slimes.add(slime);
    }

    @Override
    public void update() {
        if (pause.isPaused()) {
            return;
        }

        player.update();
        int playerTile = tileAt(player.getx(), player.gety());
        if (player.isDead() || player.gety() > map.getHeight() + TILE_SIZE || playerTile == HAZARD) {
            loseLife();
            return;
        }
        if (playerTile == EXIT) {
            music.stop();
            gsm.setState(nextState);
            return;
        }

        if (boss != null) {
            boss.update();
            if (boss.intersects(player) || tileAt(boss.getx(), boss.gety()) == EXIT) {
                loseLife();
                return;
            }
        }

        for (Iterator<Slime> iterator = slimes.iterator(); iterator.hasNext(); ) {
            Slime slime = iterator.next();
            slime.update();
            if (slime.hasFinishedDying()) {
                iterator.remove();
            } else if (!slime.isDead()) {
                if (slime.gety() > map.getHeight() + TILE_SIZE || tileAt(slime.getx(), slime.gety()) == HAZARD) {
                    slime.resetToInitialPosition();
                } else if (player.punchHits(slime)) {
                    slime.hit(player.getPunchDamage());
                } else {
                    slime.attackPlayer(player);
                }
            }
        }
        updateCamera();
    }

    private int tileAt(int x, int y) {
        return map.getRawValue(Math.floorDiv(y, TILE_SIZE), Math.floorDiv(x, TILE_SIZE));
    }

    private void loseLife() {
        lives--;
        if (lives == 0) {
            music.stop();
            gsm.setState(GameStateManager.GAMEOVER);
        } else {
            resetAttempt();
        }
    }

    private void updateCamera() {
        map.setPosition(GamePanel.WIDTH / (2 * WORLD_SCALE) - player.getx(), 0);
        background.setPosition(map.getx(), 0);
    }

    @Override
    public void draw(Graphics2D g) {
        background.draw(g);
        Graphics2D world = (Graphics2D) g.create();
        try {
            world.scale(WORLD_SCALE, WORLD_SCALE);
            map.draw(world);
            player.draw(world);
            for (Slime slime : slimes) {
                slime.draw(world);
            }
            if (boss != null) {
                boss.draw(world);
            }
            hud.draw(world);
        } finally {
            world.dispose();
        }
        g.setColor(new Color(0, 0, 0, 160));
        g.fillRoundRect(20, 54, 104, 31, 8, 8);
        g.setColor(Color.WHITE);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        g.drawString("Vidas: " + lives, 31, 76);
        pause.draw(g, GamePanel.WIDTH, GamePanel.HEIGHT);
    }

    @Override
    public void keyPressed(int key) {
        keys.keyPressed(key);
    }

    @Override
    public void keyReleased(int key) {
        keys.keyReleased(key);
    }
}
