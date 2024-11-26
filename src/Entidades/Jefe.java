package Entidades;

import Fisica.MapObject;
import Fisica.TileMap;
import Graficos.Animation;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Jefe extends MapObject {
    private boolean dead;
    private float speed;
    private BufferedImage[] walkSprites;
    private static final int WALK = 0;
    public Jefe(TileMap tm, String spritePath, float speed) {
        super(tm);
        this.speed = speed;
        this.dead = false;
        width = 30;
        height = 30;
        cwidth = 20;
        cheight = 20;
        moveSpeed = speed;
        try {
            BufferedImage spritesheet = ImageIO.read(getClass().getResourceAsStream(spritePath));
            walkSprites = new BufferedImage[6];
            for (int i = 0; i < 6; i++) {
                walkSprites[i] = spritesheet.getSubimage(i * width, 0, width, height);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        animation = new Animation();
        currentAction = WALK;
        animation.setFrames(walkSprites);
        animation.setDelay(100);
        facingRight = true;
    }
    private void getNextPosition() {
        if (dead) return;
        dx = facingRight ? speed : -speed;
    }
    @Override
    public void checkTileMapCollision() {
        super.checkTileMapCollision();
        if (dx == 0) {
            facingRight = !facingRight;
        }
    }
    public void update() {
        getNextPosition();
        checkTileMapCollision();
        setPosition(xtemp, ytemp);
        if (!dead && currentAction != WALK) {
            currentAction = WALK;
            animation.setFrames(walkSprites);
            animation.setDelay(100);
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
