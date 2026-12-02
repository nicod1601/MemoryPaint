package app.ihm.Decoupe;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import ihm.style.Theme;

/** Liste les images importées et découpées sous forme de vignettes sélectionnables. */
public class PanelListDecoupe extends JPanel
{
    private static final double LARGEUR_MAX_MINIATURE = 140.0;
    private static final double HAUTEUR_MAX_MINIATURE = 100.0;
    private static final int LARGEUR_MAX_BOUTON = 160;
    private static final int HAUTEUR_MAX_BOUTON = 140;

    private final List<BufferedImage> listImageDecoupe;
    private final PanelImage panelImage;

    /** Initialise la liste et conserve le panneau qui affichera l'image choisie. */
    public PanelListDecoupe(PanelImage panelImage)
    {
        this.panelImage = panelImage;
        this.listImageDecoupe = new ArrayList<>();
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(Theme.PANEL);
        this.setForeground(Theme.TEXT);
        TitledBorder bordureTitre = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Theme.BORDER), "Images");
        bordureTitre.setTitleColor(Theme.TEXT);
        this.setBorder(BorderFactory.createCompoundBorder(
            bordureTitre,
            BorderFactory.createEmptyBorder(8, 8, 8, 8)));
    }

    /** Ajoute une image à la liste et l'affiche immédiatement dans l'aperçu. */
    public void ajouterImage(BufferedImage image)
    {
        this.listImageDecoupe.add(image);

        Image miniature = this.creerMiniature(image);
        JButton boutonImage = new JButton(new ImageIcon(miniature));
        boutonImage.setText("Image " + this.listImageDecoupe.size());
        boutonImage.setHorizontalTextPosition(SwingConstants.CENTER);
        boutonImage.setVerticalTextPosition(SwingConstants.BOTTOM);
        boutonImage.setAlignmentX(CENTER_ALIGNMENT);
        boutonImage.setBackground(Theme.PANEL_ALT);
        boutonImage.setForeground(Theme.TEXT);
        boutonImage.setOpaque(true);
        boutonImage.setMaximumSize(new Dimension(LARGEUR_MAX_BOUTON, HAUTEUR_MAX_BOUTON));
        boutonImage.setToolTipText("Afficher cette image");
        boutonImage.addActionListener(event -> this.panelImage.setImage(image));

        this.add(boutonImage);
        this.add(Box.createVerticalStrut(8));
        this.panelImage.setImage(image);
        this.revalidate();
        this.repaint();
    }

    /** Charge un fichier image puis le délègue à l'ajout par image mémoire. */
    public void ajouterImage(File file)
    {
        if (file == null)
        {
            JOptionPane.showMessageDialog(
                this,
                "Aucun fichier à charger.",
                "Erreur de lecture",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        try
        {
            BufferedImage image = ImageIO.read(file);
            if (image == null)
            {
                throw new IOException("Format d'image non pris en charge.");
            }

            this.ajouterImage(image);
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(
                this,
                "Impossible de charger l'image " + file.getName() + " : " + e.getMessage(),
                "Erreur de lecture",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Réduit l'image sans déformer ses proportions pour créer une vignette. */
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
