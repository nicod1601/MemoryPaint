package app.ihm.Calque;

import app.Controleur;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class PanelApercuCalques extends JPanel
{
    private static final long serialVersionUID = 1L;
    private static final int LARGEUR_VIGNETTE = 130;
    private static final int ESPACE = 8;
    private static final int HAUTEUR_TITRE = 16;

    private final Controleur controleur;

    public PanelApercuCalques(Controleur controleur)
    {
        this.controleur = controleur;
        setBorder(BorderFactory.createTitledBorder("Aperçu des calques"));
        actualiserTaille();
    }

    public void actualiser()
    {
        actualiserTaille();
        repaint();
    }

    private int hauteurVignette()
    {
        return Math.max(1, LARGEUR_VIGNETTE * controleur.obtenirHauteurPeinture()
            / controleur.obtenirLargeurPeinture()); // a quoi elle sert la formule ? 
    }

    private void actualiserTaille()
    {
        int hauteurCellule = HAUTEUR_TITRE + hauteurVignette() + ESPACE;
        Dimension taille = new Dimension(
            LARGEUR_VIGNETTE + 2 * ESPACE + 20,
            controleur.obtenirNombreCalques() * hauteurCellule + 40); // new dimmension ? 
        if (!taille.equals(getPreferredSize()))
        {
            setPreferredSize(taille);
            revalidate();
        }
    }

    @Override
    protected void paintComponent(Graphics graphismes)
    {
        super.paintComponent(graphismes);
        Graphics2D g = (Graphics2D) graphismes.create();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_BILINEAR); // aspect graphique ? 

        int hauteurVignette = hauteurVignette();
        int actif = controleur.obtenirIndexCalqueActif();
        int y = 22;
        for (int i = 0; i < controleur.obtenirNombreCalques(); i++)
        {
            g.setColor(Color.BLACK);
            String titre = controleur.obtenirNomCalque(i) + (i == actif ? " (actif)" : "");
            if (!controleur.estCalqueVisible(i))
            {
                titre += " - masqué";
            }
            g.drawString(titre, ESPACE + 4, y + 12);

            int yVignette = y + HAUTEUR_TITRE;
            dessinerDamier(g, ESPACE + 4, yVignette, LARGEUR_VIGNETTE, hauteurVignette);
            BufferedImage image = controleur.obtenirImageCalque(i);
            g.drawImage(image, ESPACE + 4, yVignette, LARGEUR_VIGNETTE, hauteurVignette, null);
            g.setColor(i == actif ? new Color(0, 120, 255) : Color.GRAY);
            g.drawRect(ESPACE + 4, yVignette, LARGEUR_VIGNETTE - 1, hauteurVignette - 1);
            y += HAUTEUR_TITRE + hauteurVignette + ESPACE;
        }
        g.dispose();
    }

    private void dessinerDamier(Graphics2D g, int x0, int y0, int largeur, int hauteur)
    {
        int tailleCase = 8;
        for (int y = 0; y < hauteur; y += tailleCase)
        {
            for (int x = 0; x < largeur; x += tailleCase)
            {
                g.setColor(((x / tailleCase) + (y / tailleCase)) % 2 == 0
                    ? new Color(245, 245, 245) : new Color(220, 220, 220));
                g.fillRect(x0 + x, y0 + y,
                    Math.min(tailleCase, largeur - x), Math.min(tailleCase, hauteur - y));
            }
        }
    }
}