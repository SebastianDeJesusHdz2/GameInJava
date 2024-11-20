package Graficos;

import javax.swing.*;
import java.awt.*;

public class BackgroundN {
    private Image image;
    private double x;
    private double y;
    private double moveScale;
    private int mapWidth;
    private int mapHeight;
    private int windowWidth;
    private int windowHeight;
    public BackgroundN(String s, double ms, int mapWidth, int mapHeight, int windowWidth, int windowHeight) {
        try {
            ImageIcon imageIcon = new ImageIcon(getClass().getResource(s));
            this.image = imageIcon.getImage();
            this.moveScale = ms;
            this.mapWidth = mapWidth;
            this.mapHeight = mapHeight;
            this.windowWidth = windowWidth;
            this.windowHeight = windowHeight;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void setPosition(double x, double y) {
        this.x = Math.min(Math.max(x * moveScale, -(mapWidth - windowWidth)), 0);
        this.y = Math.min(Math.max(y * moveScale, -(mapHeight - windowHeight)), 0);
    }
    public void draw(Graphics2D g) {
        g.drawImage(image, (int) x, (int) y, null);
    }
}
