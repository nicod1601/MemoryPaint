package app.ihm.Decoupe;

import javax.swing.*;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class PanelListDecoupe extends JPanel
{
    private final ArrayList<BufferedImage> listImageDecoupe;
    private final PanelImage panelImage;
    
    public PanelListDecoupe(PanelImage panelImage)
    {
        this.panelImage = panelImage;
        this.listImageDecoupe = new ArrayList<>();
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Images"),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)));
    }

    public void ajouterImage(BufferedImage image)
    {
        this.listImageDecoupe.add(image);

        double scale = Math.min(140.0 / image.getWidth(), 100.0 / image.getHeight());
        int width = Math.max(1, (int) Math.round(image.getWidth() * scale));
        int height = Math.max(1, (int) Math.round(image.getHeight() * scale));
        Image miniature = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);

        JButton boutonImage = new JButton(
            new ImageIcon(miniature));
        boutonImage.setText("Image " + this.listImageDecoupe.size());
        boutonImage.setHorizontalTextPosition(SwingConstants.CENTER);
        boutonImage.setVerticalTextPosition(SwingConstants.BOTTOM);
        boutonImage.setAlignmentX(CENTER_ALIGNMENT);
        boutonImage.setMaximumSize(new Dimension(160, 140));
        boutonImage.setToolTipText("Afficher cette image");
        boutonImage.addActionListener(event -> this.panelImage.setImage(image));

        this.add(boutonImage);
        this.add(Box.createVerticalStrut(8));
        this.panelImage.setImage(image);
        this.revalidate();
        this.repaint();
    }
}
