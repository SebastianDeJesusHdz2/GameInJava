package Fisica;

import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.imageio.ImageIO;

public class TileMap {
    private double x;
    private double y;
    private int xmin;
    private int ymin;
    private int xmax;
    private int ymax;
    private double tween;
    private int[][] map;
    private int tileSize;
    private int numRows;
    private int numCols;
    private int width;
    private int height;
    private BufferedImage tileset;
    private int numTilesAcross;
    private Tile[][] tiles;
    private int rowOffset;
    private int colOffset;
    private final int viewWidth;
    private final int viewHeight;
    private int numRowsToDraw;
    private int numColsToDraw;
    public TileMap(int tileSize, int viewWidth, int viewHeight) {
        this.tileSize = tileSize;
        this.viewWidth = viewWidth;
        this.viewHeight = viewHeight;
        numRowsToDraw = viewHeight / tileSize + 2;
        numColsToDraw = viewWidth / tileSize + 2;
        tween = 0.07;
    }
    public int getRawValue(int row, int col) {
        if (row < 0 || row >= map.length || col < 0 || col >= map[0].length) {
            return -1;
        }
        return map[row][col];
    }
    public int getNumRows() {
        return numRows;
    }
    public int getNumCols() {
        return numCols;
    }
    public void loadTiles(String s) {
        try {
            tileset = ImageIO.read(
                    getClass().getResourceAsStream(s)
            );
            numTilesAcross = tileset.getWidth() / tileSize;
            tiles = new Tile[2][numTilesAcross];
            BufferedImage subimage;
            for(int col = 0; col < numTilesAcross; col++) {
                subimage = tileset.getSubimage(
                        col * tileSize,
                        0,
                        tileSize,
                        tileSize
                );
                tiles[0][col] = new Tile(subimage, Tile.NORMAL);
                subimage = tileset.getSubimage(
                        col * tileSize,
                        tileSize,
                        tileSize,
                        tileSize
                );
                tiles[1][col] = new Tile(subimage, Tile.BLOCKED);
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void loadMap(String s) {
        try {
            InputStream in = getClass().getResourceAsStream(s);
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(in)
            );
            numCols = Integer.parseInt(br.readLine());
            numRows = Integer.parseInt(br.readLine());
            map = new int[numRows][numCols];
            width = numCols * tileSize;
            height = numRows * tileSize;
            xmin = Math.min(0, viewWidth - width);
            xmax = 0;
            ymin = Math.min(0, viewHeight - height);
            ymax = 0;
            String delims = "\\s+";
            for(int row = 0; row < numRows; row++) {
                String line = br.readLine();
                String[] tokens = line.split(delims);
                for(int col = 0; col < numCols; col++) {
                    map[row][col] = Integer.parseInt(tokens[col]);
                }
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public int getTileSize() { return tileSize; }
    public int getx() { return (int)x; }
    public int gety() { return (int)y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getType(int row, int col) {
        if (col < 0 || col >= numCols) return Tile.BLOCKED;
        if (row < 0 || row >= numRows) return Tile.NORMAL;
        int rc = map[row][col];
        int r = rc / numTilesAcross;
        int c = rc % numTilesAcross;
        return tiles[r][c].getType();
    }
    public void setTween(double d) { tween = d; }
    public void setPosition(double x, double y) {
        this.x += (x - this.x) * tween;
        this.y += (y - this.y) * tween;
        fixBounds();
        colOffset = (int)-this.x / tileSize;
        rowOffset = (int)-this.y / tileSize;

    }
    private void fixBounds() {
        if(x < xmin) x = xmin;
        if(y < ymin) y = ymin;
        if(x > xmax) x = xmax;
        if(y > ymax) y = ymax;
    }
    public void draw(Graphics2D g) {
        for(
                int row = rowOffset;
                row < rowOffset + numRowsToDraw;
                row++) {
            if(row >= numRows) break;
            for(
                    int col = colOffset;
                    col < colOffset + numColsToDraw;
                    col++) {
                if(col >= numCols) break;
                if(map[row][col] == 0) continue;
                int rc = map[row][col];
                int r = rc / numTilesAcross;
                int c = rc % numTilesAcross;
                g.drawImage(
                        tiles[r][c].getImage(),
                        (int)x + col * tileSize,
                        (int)y + row * tileSize,
                        null
                );
            }
        }
    }
}