package Graficos;

import MainPackage.GamePanel;

import javax.swing.*;
import java.awt.*;

public class Background {
    private ImageIcon imageIcon;
    private Image image;
    private double x;
    private double y;
    private double dx;
    private double dy;
    private double moveScale;
    public Background(String s, double ms) {
        try {
            imageIcon = new ImageIcon(getClass().getResource(s));
            image = imageIcon.getImage();
            moveScale = ms;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void setPosition(double x, double y) {
        this.x = (x * moveScale) % GamePanel.WIDTH;
        this.y = (y * moveScale) % GamePanel.HEIGHT;
    }
    public void setVector(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }
    public void update() {
        x += dx;
        y += dy;
    }
    public void draw(Graphics2D g) {
        g.drawImage(image, (int) x, (int) y, null);
        if (x < 0) {
            g.drawImage(image, (int) x + GamePanel.WIDTH, (int) y, null);
        }
        if (x > 0) {
            g.drawImage(image, (int) x - GamePanel.WIDTH, (int) y, null);
        }
    }
    public void setImage(Image newImage) {
        this.image = newImage;
    }
}