package app.ihm;

import app.Controleur;
import app.ihm.Calque.FrameCalque;
import app.ihm.Decoupe.FrameDecoupe;
import ihm.style.Theme;

import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.*;

/** Fenêtre d'accueil permettant d'ouvrir les espaces de découpe et de peinture. */
public class FrameAccueil extends JFrame
{
    private PanelTitre  panelTitre;
    private PanelOption panelOption;

    private FrameDecoupe frameDec;
    private FrameCalque frameCalque;

    private Controleur ctrl;


    /** Construit l'accueil et prépare les fenêtres secondaires de l'application. */
    public FrameAccueil(Controleur ctrl)
    {
        this.ctrl = ctrl;

        this.setTitle("MemoryPaint");
        Image icon = Toolkit.getDefaultToolkit().getImage("./images/logo/icone.png");
        this.setIconImage(icon);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 610);
        this.setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);

        this.getContentPane().setBackground(Theme.BACKGROUND);



        /*---------------------------*/
        /*  Création des composants  */
        /*---------------------------*/
        this.panelTitre  = new PanelTitre();
        this.panelOption = new PanelOption(this);

        this.frameDec = new FrameDecoupe(this.ctrl, this);
        this.frameCalque = new FrameCalque(this.ctrl, this);



        /*---------------------------*/
        /*  Position des composants  */
        /*---------------------------*/

        this.add(this.panelTitre, BorderLayout.NORTH);
        this.add(this.panelOption);

        


        /*-----------------------------*/
        /*  Activation des composants  */
        /*-----------------------------*/



        this.setVisible(true);
    }

    /** Affiche l'éditeur de calques en masquant l'accueil, ou inversement. */
    public void ActiveFrameCalque()
    {
        if(this.frameCalque.isVisible())
        {
            this.frameCalque.setVisible(false);
            this.setVisible(true);
        }
        else
        {
            this.frameCalque.setVisible(true);
            this.setVisible(false);
        }
    }

    /** Affiche l'outil de découpe en masquant l'accueil, ou inversement. */
    public void ActiveFrameDecoupe()
    {
        if(this.frameDec.isVisible())
        {
            this.frameDec.setVisible(false);
            this.setVisible(true);
        }
        else
        {
            this.frameDec.setVisible(true);
            this.setVisible(false);
        }
    }
}