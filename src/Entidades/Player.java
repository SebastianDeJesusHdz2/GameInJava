package Entidades;

import Fisica.MapObject;
import Fisica.Physics;
import Fisica.TileMap;
import Graficos.*;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends MapObject {
    private int health;
    private int maxHealth;
    private boolean dead;
    private boolean flinching;
    private long flinchTimer;
    private boolean punching;
    private boolean hit;
    private boolean jumping;
    private int punchDamage;
    private int hitDamage;
    private Physics physics;
    private boolean onGround;
    private ArrayList<BufferedImage[]> sprites;
    private final int[] numFrames = {6, 8, 6, 6, 3};
    private static final int IDLE = 0;
    private static final int JUMP = 1;
    private static final int RUN = 2;
    private static final int PUNCH = 3;
    private static final int HIT = 4;
    public Player(TileMap tm) {
        super(tm);
        width = 30;
        height = 30;
        cwidth = 20;
        cheight = 20;
        moveSpeed = 0.3;
        maxSpeed = 1.6;
        stopSpeed = 0.4;
        jumpStart = -4.8;
        stopJumpSpeed = 0.3;
        facingRight = true;
        health = maxHealth = 5;
        punchDamage = 5;
        hitDamage = 10;
        physics = new Physics(0.15, 4.0);
        try {
            BufferedImage spritesheet = ImageIO.read(getClass().getResourceAsStream("/Entidades/Santa.png"));
            sprites = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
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
    public void hit(int damage) {
        if (flinching || punching) return;
        health -= damage;
        if (health <= 0) {
            health = 0;
            dead = true;
        }
        hit = true;
        flinching = true;
        flinchTimer = System.nanoTime();
    }
    public int getHealth() {
        return health;
    }
    public int getMaxHealth() {
        return maxHealth;
    }
    public boolean isDead() {
        return dead;
    }
    public void setPunching(boolean val) {
        punching = val;
    }
    public void setHit(boolean val) {
        hit = val;
    }
    public boolean isPunching() {
        return punching;
    }
    public int getPunchDamage() {
        return punchDamage;
    }
    public void setJumping(boolean val) {
        if (onGround) {
            jumping = val;
        }
    }
    private void getNextPosition() {
        if (left) {
            dx -= moveSpeed;
            if (dx < -maxSpeed) dx = -maxSpeed;
        } else if (right) {
            dx += moveSpeed;
            if (dx > maxSpeed) dx = maxSpeed;
        } else {
            if (dx > 0) {
                dx -= stopSpeed;
                if (dx < 0) dx = 0;
            } else if (dx < 0) {
                dx += stopSpeed;
                if (dx > 0) dx = 0;
            }
        }
        if (jumping && onGround) {
            dy = jumpStart;
            jumping = false;
            onGround = false;
        }
        dy = physics.applyGravity(dy, onGround);
    }
    public void update() {
        getNextPosition();
        checkTileMapCollision();

        if (dy >= 0 && !falling) {
            onGround = true;
            dy = 0;
        } else {
            onGround = false;
        }
        setPosition(xtemp, ytemp);
        if (flinching) {
            long elapsed = (System.nanoTime() - flinchTimer) / 1_000_000;
            if (elapsed > 1000) flinching = false;
        }
        if (hit) {
            if (currentAction != HIT) {
                currentAction = HIT;
                animation.setFrames(sprites.get(HIT));
                animation.setDelay(100);
            }
            if (animation.hasPlayedOnce()) hit = false;
        } else if (punching) {
            if (currentAction != PUNCH) {
                currentAction = PUNCH;
                animation.setFrames(sprites.get(PUNCH));
                animation.setDelay(100);
            }
        } else if (jumping || dy > 0) {
            if (currentAction != JUMP) {
                currentAction = JUMP;
                animation.setFrames(sprites.get(JUMP));
                animation.setDelay(100);
            }
        } else if (left || right) {
            if (currentAction != RUN) {
                currentAction = RUN;
                animation.setFrames(sprites.get(RUN));
                animation.setDelay(50);
            }
        } else {
            if (currentAction != IDLE) {
                currentAction = IDLE;
                animation.setFrames(sprites.get(IDLE));
                animation.setDelay(400);
            }
        }
        animation.update();
        if (currentAction != PUNCH && currentAction != HIT) {
            if (right) facingRight = true;
            if (left) facingRight = false;
        }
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


