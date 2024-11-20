package Entidades;

import Fisica.MapObject;
import Fisica.Physics;
import Fisica.TileMap;
import Graficos.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Slime extends MapObject {
    private int damage; // Daño infligido al jugador
    private int health;
    private int maxHealth;
    private boolean dead;
    private boolean jumping;
    private boolean hurting;
    private boolean onGround;
    private ArrayList<BufferedImage[]> sprites;
    private final int[] numFrames = {7, 11, 20, 12}; // IDLE, HURT, JUMP, DEATH
    private static final int IDLE = 0;
    private static final int HURT = 1;
    private static final int JUMP = 2;
    private static final int DEATH = 3;
    private Physics physics;

    private long invulnerableTime; // Tiempo en que el slime es invulnerable (en milisegundos)
    private static final long INVULNERABLE_DURATION = 30000; // 30 segundos de invulnerabilidad

    public Slime(TileMap tm, String spritePath) {
        super(tm);
        width = 30;
        height = 30;
        cwidth = 20;
        cheight = 20;
        moveSpeed = 0.2;
        maxSpeed = 0.8;
        jumpStart = -4.5; // Velocidad inicial de salto
        stopJumpSpeed = 0.3;
        damage = 1;
        health = maxHealth = 3; // Vida inicial
        physics = new Physics(0.15, 4.0);
        try {
            BufferedImage spritesheet = ImageIO.read(getClass().getResourceAsStream(spritePath));
            sprites = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                BufferedImage[] bi = new BufferedImage[numFrames[i]];
                for (int j = 0; j < numFrames[i]; j++) {
                    bi[j] = spritesheet.getSubimage(
                            j * width,
                            i * height,
                            width,
                            height
                    );
                }
                sprites.add(bi);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        animation = new Animation();
        currentAction = IDLE;
        animation.setFrames(sprites.get(IDLE));
        animation.setDelay(400);
    }

    public int getDamage() {
        return damage;
    }

    public boolean isDead() {
        return dead;
    }

    public void hit(int damage) {
        // Si el slime está muerto o es invulnerable, no recibe daño
        if (dead || System.currentTimeMillis() - invulnerableTime < INVULNERABLE_DURATION) return;

        health -= damage; // Reduce la vida al recibir daño
        if (health <= 0) {
            currentAction = DEATH;
            animation.setFrames(sprites.get(DEATH));
            animation.setDelay(100);
            dead = true;
        } else {
            hurting = true;
            currentAction = HURT;
            animation.setFrames(sprites.get(HURT));
            animation.setDelay(200);
            invulnerableTime = System.currentTimeMillis(); // Marca el inicio de la invulnerabilidad
        }
    }

    private void getNextPosition() {
        if (hurting || dead) return;

        // Movimiento continuo y saltos ocasionales
        if (Math.random() < 0.01 && onGround) { // Probabilidad de saltar
            dy = jumpStart; // Velocidad de salto
            dx = facingRight ? moveSpeed : -moveSpeed; // Dirección horizontal durante el salto
            jumping = true;
            onGround = false;
        }

        // Si está en el aire, mantiene el desplazamiento horizontal
        if (!onGround && jumping) {
            dx = facingRight ? moveSpeed : -moveSpeed;
        }

        // Aplica gravedad
        dy = physics.applyGravity(dy, onGround);
    }

    public void attackPlayer(Player player) {
        if (intersects(player)) {
            player.hit(damage); // Aplica daño al jugador si está cerca
        }
    }

    public void update(Player player) {
        getNextPosition();
        checkTileMapCollision();

        // Verifica si aterrizó en el suelo
        if (dy > 0 && !falling) {
            onGround = true;
            dy = 0;
            jumping = false;
        } else {
            onGround = false;
        }

        setPosition(xtemp, ytemp);

        if (dead) {
            if (currentAction != DEATH) {
                currentAction = DEATH;
                animation.setFrames(sprites.get(DEATH));
                animation.setDelay(100);
            }
            return;
        }

        if (hurting) {
            if (currentAction != HURT) {
                currentAction = HURT;
                animation.setFrames(sprites.get(HURT));
                animation.setDelay(200);
            }
            if (animation.hasPlayedOnce()) hurting = false;
        } else if (jumping || dy > 0) {
            if (currentAction != JUMP) {
                currentAction = JUMP;
                animation.setFrames(sprites.get(JUMP));
                animation.setDelay(100);
            }
        } else {
            if (currentAction != IDLE) {
                currentAction = IDLE;
                animation.setFrames(sprites.get(IDLE));
                animation.setDelay(400);
            }
        }

        // Ataque al jugador si está cerca
        if (player != null) {
            attackPlayer(player);
        }

        animation.update();
    }

    public void draw(Graphics2D g) {
        setMapPosition();
        if (facingRight) {
            g.drawImage(animation.getImage(), (int) (x + xmap - width / 2), (int) (y + ymap - height / 2), null);
        } else {
            g.drawImage(animation.getImage(), (int) (x + xmap - width / 2 + width), (int) (y + ymap - height / 2), -width, height, null);
        }
    }
}



