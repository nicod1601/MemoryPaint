package app.ihm.Decoupe;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.awt.Cursor;

public class PanelImage extends JPanel
{
    private BufferedImage image;

    private boolean modeContour;

    private int imgX, imgY, imgW, imgH;

    public void setImage(BufferedImage image)
    {
        this.image = image;
        this.modeContour = false;
        this.repaint();

        this.imgX = -1;
        this.imgY = -1;
        this.imgW = -1;
        this.imgH = -1;

    }

    protected void paintComponent(Graphics graphics)
    {
        super.paintComponent(graphics);

        if (this.image == null || this.getWidth() <= 0 || this.getHeight() <= 0)
        {
            return;
        }

        double scale = Math.min((double) this.getWidth() / this.image.getWidth(),
                                (double) this.getHeight() / this.image.getHeight());
        
        int width = Math.max(1, (int) Math.round(this.image.getWidth() * scale));
        int height = Math.max(1, (int) Math.round(this.image.getHeight() * scale));
        int x = (this.getWidth() - width) / 2;
        int y = (this.getHeight() - height) / 2;

        Graphics2D graphics2D = (Graphics2D) graphics.create();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        graphics2D.drawImage(this.image, x, y, width, height, null);
        graphics2D.dispose();
    }

    public BufferedImage getImage()
    {
        return this.image;
    }

    public void setModeContour(boolean actif)
    {

        System.out.println("Mode Contoure");

        this.modeContour = actif;

        if (actif)
            this.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
        else
            this.setCursor(Cursor.getDefaultCursor());
    }

    
}
