package app.ihm.Decoupe;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelListDecoupe extends JPanel
{
    private static final double LARGEUR_MAX_MINIATURE = 140.0;
    private static final double HAUTEUR_MAX_MINIATURE = 100.0;
    private static final int LARGEUR_MAX_BOUTON = 160;
    private static final int HAUTEUR_MAX_BOUTON = 140;

    private final List<BufferedImage> listImageDecoupe;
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

        Image miniature = this.creerMiniature(image);
        JButton boutonImage = new JButton(new ImageIcon(miniature));
        boutonImage.setText("Image " + this.listImageDecoupe.size());
        boutonImage.setHorizontalTextPosition(SwingConstants.CENTER);
        boutonImage.setVerticalTextPosition(SwingConstants.BOTTOM);
        boutonImage.setAlignmentX(CENTER_ALIGNMENT);
        boutonImage.setMaximumSize(new Dimension(LARGEUR_MAX_BOUTON, HAUTEUR_MAX_BOUTON));
        boutonImage.setToolTipText("Afficher cette image");
        boutonImage.addActionListener(event -> this.panelImage.setImage(image));

        this.add(boutonImage);
        this.add(Box.createVerticalStrut(8));
        this.panelImage.setImage(image);
        this.revalidate();
        this.repaint();
    }

    private Image creerMiniature(BufferedImage image)
    {
        double facteurEchelle = Math.min(
            LARGEUR_MAX_MINIATURE / image.getWidth(),
            HAUTEUR_MAX_MINIATURE / image.getHeight());
        int largeur = Math.max(1, (int) Math.round(image.getWidth() * facteurEchelle));
        int hauteur = Math.max(1, (int) Math.round(image.getHeight() * facteurEchelle));

        return image.getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);
    }
}
