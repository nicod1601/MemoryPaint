package app.ihm.Decoupe;

import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.swing.*;

import app.Controleur;
import app.ihm.FrameAccueil;
import ihm.style.Theme;

/** Fenêtre de découpe : aperçu de l'image, commandes et liste des résultats. */
public class FrameDecoupe extends JFrame
{
    private PanelImage panelImage;
    private PanelMenu panelMenu;
    private PanelListDecoupe panelListDecoupe;

    private boolean modeSelect;

    private Controleur ctrl;
    private FrameAccueil frameAccueil;

    /** Initialise l'espace de découpe et ses différents panneaux. */
    public FrameDecoupe(Controleur ctrl, FrameAccueil frameAccueil)
    {
        this.ctrl = ctrl;
        this.frameAccueil = frameAccueil;
        this.setTitle("Decoupe");
        Image icon = Toolkit.getDefaultToolkit().getImage("./images/logo/icone.png");
        this.setIconImage(icon);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(Theme.BACKGROUND);
        this.setSize(800, 610);
        this.setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);

        this.modeSelect = false;

        this.panelImage = new PanelImage(this);
        this.panelListDecoupe = new PanelListDecoupe(this.panelImage);
        this.panelMenu = new PanelMenu(this);

        
        this.add(this.panelImage, BorderLayout.CENTER);
        this.add(this.panelMenu, BorderLayout.NORTH);
       
        JScrollPane listeDefilante = new JScrollPane(this.panelListDecoupe);
        listeDefilante.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        listeDefilante.setBackground(Theme.PANEL);
        listeDefilante.getViewport().setBackground(Theme.PANEL);
        listeDefilante.setPreferredSize(new java.awt.Dimension(190, 0));
        listeDefilante.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(listeDefilante, BorderLayout.WEST);


        this.setVisible(false);
    }

    /** Ajoute l'image importée à la liste et l'affiche dans la zone centrale. */
    public void ajouterImageImportee(BufferedImage image)
    {
        this.panelListDecoupe.ajouterImage(image);
    }

    /** Ajoute à la liste le fichier généré par une découpe. */
    public void ajouterListeDecoupe(File file)
    {
        this.panelListDecoupe.ajouterImage(file);
    }

    /** Définit auprès du contrôleur la source utilisée pour découper. */
    public void setImage(File file)
    {
       this.ctrl.setImage(file);
    }

    /** Active ou désactive le mode qui permet de tracer une zone à découper. */
    public void ActiveModeSelection()
    {
        if(modeSelect)
        {
            modeSelect = false;
            this.panelImage.setModeContour(false);
        }
        else
        {
            modeSelect = true;
            this.panelImage.setModeContour(true);
        }
    }

    /** Ferme l'espace de découpe et réaffiche l'accueil. */
    public void retourFrameAccueil()
    {
        this.setVisible(false);
        this.frameAccueil.setVisible(true);
        
    }

    /** Délègue la découpe au contrôleur et retourne le fichier produit. */
    public File decoupage(int x1, int y1, int x2, int y2)
    {
        return this.ctrl.decoupage(x1, y1, x2, y2);
    }

}
