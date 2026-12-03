package app.ihm;

import javax.swing.*;

import app.ihm.Calque.FrameCalque;
import ihm.style.Theme;

import java.awt.Component;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Présente les actions principales disponibles depuis la fenêtre d'accueil. */
public class PanelOption extends JPanel implements ActionListener
{
    private JButton btnDecoupe;
    private JButton btnCalque;
    private JButton btnQuitter;

    private FrameAccueil frame;

    /** Construit les boutons et les relie à la fenêtre d'accueil. */
    public PanelOption(FrameAccueil frame)
    {
        this.setLayout(new GridBagLayout());
        this.setBackground(Theme.BACKGROUND);

        this.frame = frame;

        /*---------------------------*/
        /*  Création des composants  */
        /*---------------------------*/

        JPanel grille = new JPanel();
        grille.setBackground(Theme.BACKGROUND);
        grille.setLayout(new BoxLayout(grille, BoxLayout.Y_AXIS));

        this.btnCalque = Theme.button("Calque", Theme.ACCENT);
        this.btnCalque.setAlignmentX(Component.CENTER_ALIGNMENT);
        

        this.btnDecoupe = Theme.button("Decoupe", Theme.ACCENT_SOFT);
        this.btnDecoupe.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.btnQuitter = Theme.button("Quitter", Theme.DANGER);
        this.btnQuitter.setAlignmentX(Component.CENTER_ALIGNMENT);

        /*---------------------------*/
        /*  Position des composants  */
        /*---------------------------*/

        grille.add(this.btnCalque);
        grille.add(Box.createVerticalStrut(15));
        grille.add(this.btnDecoupe);
        grille.add(Box.createVerticalStrut(15));
        grille.add(this.btnQuitter);

        this.add(grille);

        /*-----------------------------*/
        /*  Activation des composants  */
        /*-----------------------------*/

        this.btnDecoupe.addActionListener(this);
        this.btnCalque.addActionListener(this);
        this.btnQuitter.addActionListener(this);

    }

    /** Ouvre l'espace demandé ou ferme l'application selon le bouton choisi. */
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == this.btnDecoupe)
        {
            this.frame.ActiveFrameDecoupe();
        }

        if(e.getSource() == this.btnCalque)
        {
            this.frame.ActiveFrameCalque();
        }

        if(e.getSource() == this.btnQuitter)
        {
            System.exit(0);
        }

    }
}
