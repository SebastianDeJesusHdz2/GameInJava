package Graficos;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import Entidades.Player;

public class HUD {
    private Player player;
    private BufferedImage healthBar;
    public HUD(Player player) {
        this.player = player;
        try {
            healthBar = ImageIO.read(getClass().getResourceAsStream("/TileSet/HealthBar1.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void draw(Graphics2D g) {
        int health = player.getHealth();
        int barWidth = healthBar.getWidth();
        for (int i = 0; i < health; i++) {
            g.drawImage(healthBar, 10 + i * barWidth, 10, null);
        }
    }
}

