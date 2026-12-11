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
    private int jumpBuffer;
    private int punchDamage;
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
        maxSpeed = 2.1;
        stopSpeed = 0.4;
        jumpStart = -4.8;
        stopJumpSpeed = 0.3;
        facingRight = true;
        health = maxHealth = 5;
        punchDamage = 5;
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
        if (flinching || dead) return;
        punching = false;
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
    public void startPunch() {
        if (!punching && !hit && !dead) {
            punching = true;
            startAction(PUNCH, 55);
        }
    }

    public boolean punchHits(MapObject enemy) {
        if (!punching || animation.getFrame() < 1 || animation.getFrame() > 3) {
            return false;
        }
        Rectangle body = getRectangle();
        int reach = 22;
        int front = facingRight ? body.x + body.width / 2 : body.x + body.width / 2 - reach;
        return new Rectangle(front, body.y, reach, body.height).intersects(enemy.getRectangle());
    }
    public int getPunchDamage() {
        return punchDamage;
    }
    @Override
    public void setJumping(boolean pressed) {
        jumpBuffer = pressed ? 6 : 0;
    }
    private void getNextPosition() {
        if (left && !right) {
            dx -= moveSpeed;
            if (dx < -maxSpeed) dx = -maxSpeed;
        } else if (right && !left) {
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
        if (jumpBuffer > 0) {
            jumpBuffer--;
            if (onGround) {
                dy = jumpStart;
                jumpBuffer = 0;
                onGround = false;
            }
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
            startAction(HIT, 100);
        } else if (punching) {
            startAction(PUNCH, 55);
        } else if (!onGround) {
            startAction(JUMP, 65);
        } else if (dx != 0) {
            startAction(RUN, 55);
        } else {
            startAction(IDLE, 400);
        }

        if (!punching && !hit && left != right) {
            facingRight = right;
        }
        animation.update();
        if (animation.hasPlayedOnce()) {
            if (currentAction == PUNCH) punching = false;
            if (currentAction == HIT) hit = false;
        }
    }

    private void startAction(int action, long delay) {
        if (currentAction != action || animation.hasPlayedOnce() && action == PUNCH) {
            currentAction = action;
            animation.setFrames(sprites.get(action));
            animation.setDelay(delay);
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


