package Fisica;

import Graficos.Animation;
import MainPackage.GamePanel;
import java.awt.Rectangle;

public abstract class MapObject {
    protected TileMap tileMap;
    protected int tileSize;
    protected double xmap;
    protected double ymap;
    protected double x;
    protected double y;
    protected double dx;
    protected double dy;
    protected int width;
    protected int height;
    protected int cwidth;
    protected int cheight;
    protected int currRow;
    protected int currCol;
    protected double xdest;
    protected double ydest;
    protected double xtemp;
    protected double ytemp;
    protected boolean topLeft;
    protected boolean topRight;
    protected boolean bottomLeft;
    protected boolean bottomRight;
    protected Animation animation;
    protected int currentAction;
    protected int previousAction;
    protected boolean facingRight;
    protected boolean left;
    protected boolean right;
    protected boolean up;
    protected boolean down;
    protected boolean jumping;
    protected boolean falling;
    protected double moveSpeed;
    protected double maxSpeed;
    protected double stopSpeed;
    protected double fallSpeed;
    protected double maxFallSpeed;
    protected double jumpStart;
    protected double stopJumpSpeed;
    public MapObject(TileMap tm) {
        tileMap = tm;
        tileSize = tm.getTileSize();
    }
    public boolean intersects(MapObject o) {
        Rectangle r1 = getRectangle();
        Rectangle r2 = o.getRectangle();
        return r1.intersects(r2);
    }
    public Rectangle getRectangle() {
        return new Rectangle(
                (int)x - cwidth / 2,
                (int)y - cheight / 2,
                cwidth,
                cheight
        );
    }
    public void calculateCorners(double x, double y) {
        int leftTile = tileIndex(x - cwidth / 2.0);
        int rightTile = tileIndex(x + cwidth / 2.0 - 1);
        int topTile = tileIndex(y - cheight / 2.0);
        int bottomTile = tileIndex(y + cheight / 2.0 - 1);
        int tl = tileMap.getType(topTile, leftTile);
        int tr = tileMap.getType(topTile, rightTile);
        int bl = tileMap.getType(bottomTile, leftTile);
        int br = tileMap.getType(bottomTile, rightTile);
        topLeft = tl == Tile.BLOCKED;
        topRight = tr == Tile.BLOCKED;
        bottomLeft = bl == Tile.BLOCKED;
        bottomRight = br == Tile.BLOCKED;
    }
    private int tileIndex(double coordinate) {
        return (int) Math.floor(coordinate / tileSize);
    }

    public void checkTileMapCollision() {
        double halfWidth = cwidth / 2.0;
        double halfHeight = cheight / 2.0;
        xtemp = x + dx;
        ytemp = y + dy;

        calculateCorners(x, ytemp);
        if (dy < 0 && (topLeft || topRight)) {
            ytemp = (tileIndex(ytemp - halfHeight) + 1) * tileSize + halfHeight;
            dy = 0;
        } else if (dy > 0 && (bottomLeft || bottomRight)) {
            ytemp = tileIndex(ytemp + halfHeight - 1) * tileSize - halfHeight;
            dy = 0;
        }

        calculateCorners(xtemp, ytemp);
        if (dx < 0 && (topLeft || bottomLeft)) {
            xtemp = (tileIndex(xtemp - halfWidth) + 1) * tileSize + halfWidth;
            dx = 0;
        } else if (dx > 0 && (topRight || bottomRight)) {
            xtemp = tileIndex(xtemp + halfWidth - 1) * tileSize - halfWidth;
            dx = 0;
        }

        calculateCorners(xtemp, ytemp + 1);
        falling = dy < 0 || !(bottomLeft || bottomRight);
    }

    public int getx() { return (int)x; }
    public int gety() { return (int)y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getCWidth() { return cwidth; }
    public int getCHeight() { return cheight; }
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public void setVector(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }
    public void setMapPosition() {
        xmap = tileMap.getx();
        ymap = tileMap.gety();
    }
    public void setLeft(boolean b) { left = b; }
    public void setRight(boolean b) { right = b; }
    public void setUp(boolean b) { up = b; }
    public void setDown(boolean b) { down = b; }
    public void setJumping(boolean b) { jumping = b; }
    public boolean notOnScreen() {
        return x + xmap + width < 0 ||
                x + xmap - width > GamePanel.WIDTH ||
                y + ymap + height < 0 ||
                y + ymap - height > GamePanel.HEIGHT;
    }
}


