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
    private int damage;
    private boolean dead;
    private boolean onGround;
    private boolean jumping;
    private ArrayList<BufferedImage[]> sprites;
    private final int[] numFrames = {7, 11, 10, 6};
    private static final int IDLE = 0;
    private static final int HURT = 1;
    private static final int JUMP = 2;
    private static final int DEATH = 3;
    private Physics physics;
    private double initialX;
    private double initialY;
    public Slime(TileMap tm, String spritePath, int damage) {
        super(tm);
        this.damage = Math.min(2, Math.max(1, damage));
        this.dead = false;
        width = 30;
        height = 30;
        cwidth = 20;
        cheight = 20;
        moveSpeed = 0.2;
        maxSpeed = 0.8;
        jumpStart = -4.5;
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
    private void getNextPosition() {
        if (dead) return;
        if (facingRight) {
            dx = moveSpeed;
        } else {
            dx = -moveSpeed;
        }
        if (Math.random() < 0.01 && onGround) {
            dy = jumpStart;
            jumping = true;
        }
        dy = physics.applyGravity(dy, onGround);
    }
    @Override
    public void checkTileMapCollision() {
        super.checkTileMapCollision();
        if (dx == 0) {
            facingRight = !facingRight;
        }
    }
    public void hit(int damage) {
        if (dead) return;
        dead = true;
        currentAction = DEATH;
        animation.setFrames(sprites.get(DEATH));
        animation.setDelay(100);
        dx = 0;
    }
    public void attackPlayer(Player player) {
        if (intersects(player)) {
            player.hit(damage);
        }
    }
    public void update(Player player) {
        getNextPosition();
        checkTileMapCollision();
        setPosition(xtemp, ytemp);
        if (dy > 0 && !falling) {
            onGround = true;
            dy = 0;
            jumping = false;
        } else {
            onGround = false;
        }
        if (dead) {
            if (currentAction != DEATH) {
                currentAction = DEATH;
                animation.setFrames(sprites.get(DEATH));
                animation.setDelay(40);
            }
        } else if (jumping || dy < 0) {
            if (currentAction != JUMP) {
                currentAction = JUMP;
                animation.setFrames(sprites.get(JUMP));
                animation.setDelay(50);
            }
        } else if (dx != 0) {
            if (currentAction != HURT) {
                currentAction = HURT;
                animation.setFrames(sprites.get(HURT));
                animation.setDelay(200);
            }
        } else {
            if (currentAction != IDLE) {
                currentAction = IDLE;
                animation.setFrames(sprites.get(IDLE));
                animation.setDelay(400);
            }
        }
        if (player != null) {
            attackPlayer(player);
        }
        animation.update();
    }
    public boolean isDead() {
        return dead;
    }
    public int getDamage() {
        return damage;
    }
    public void draw(Graphics2D g) {
        setMapPosition();
        if (facingRight) {
            g.drawImage(animation.getImage(), (int) (x + xmap - width / 2), (int) (y + ymap - height / 2), null);
        } else {
            g.drawImage(animation.getImage(), (int) (x + xmap - width / 2 + width), (int) (y + ymap - height / 2), -width, height, null);
        }
    }
    public void setInitialPosition(double x, double y) {
        this.initialX = x;
        this.initialY = y;
    }
    public void resetToInitialPosition() {
        setPosition(initialX, initialY);
    }
}



