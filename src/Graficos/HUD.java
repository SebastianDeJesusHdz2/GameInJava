package Graficos;

import Entidades.Player;

import javax.imageio.ImageIO;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class HUD {
    private static final int LEFT = 10;
    private static final int TOP = 10;
    private static final int GAP = 2;
    private static final int PADDING = 4;
    private static final Font LABEL_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 10);
    private static final Color PANEL_COLOR = new Color(14, 12, 23, 220);
    private static final BufferedImage FULL_BAR = loadBar();
    private static final BufferedImage EMPTY_BAR = makeEmptyBar();

    private final Player player;

    public HUD(Player player) {
        this.player = player;
    }

    public void draw(Graphics2D graphics) {
        int slots = player.getMaxHealth();
        int health = player.getHealth();
        int step = FULL_BAR.getWidth() + GAP;
        int height = FULL_BAR.getHeight();
        int barsWidth = slots * step - GAP;
        String label = "Vida " + health + "/" + slots;

        Graphics2D g = (Graphics2D) graphics.create();
        try {
            g.setFont(LABEL_FONT);
            int labelX = LEFT + barsWidth + 2 * PADDING;
            int panelWidth = labelX - LEFT + g.getFontMetrics().stringWidth(label) + 2 * PADDING;
            g.setColor(PANEL_COLOR);
            g.fillRoundRect(LEFT - PADDING, TOP - PADDING, panelWidth, height + 2 * PADDING, 5, 5);

            for (int slot = 0; slot < slots; slot++) {
                BufferedImage bar = slot < health ? FULL_BAR : EMPTY_BAR;
                g.drawImage(bar, LEFT + slot * step, TOP, null);
            }

            g.setColor(Color.WHITE);
            int baseline = TOP + (height - g.getFontMetrics().getHeight()) / 2 + g.getFontMetrics().getAscent();
            g.drawString(label, labelX, baseline);
        } finally {
            g.dispose();
        }
    }

    private static BufferedImage loadBar() {
        try (var resource = HUD.class.getResourceAsStream("/TileSet/HealthBar1.png")) {
            if (resource == null) {
                throw new IllegalStateException("No se encontró la imagen de la barra de vida.");
            }
            return ImageIO.read(resource);
        } catch (IOException error) {
            throw new IllegalStateException("No se pudo leer la imagen de la barra de vida.", error);
        }
    }

    private static BufferedImage makeEmptyBar() {
        BufferedImage empty = new BufferedImage(FULL_BAR.getWidth(), FULL_BAR.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = empty.createGraphics();
        try {
            g.drawImage(FULL_BAR, 0, 0, null);
            g.setComposite(AlphaComposite.SrcAtop);
            g.setColor(new Color(43, 37, 58, 205));
            g.fillRect(0, 0, empty.getWidth(), empty.getHeight());
        } finally {
            g.dispose();
        }
        return empty;
    }
}
