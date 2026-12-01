package app.ihm;

import javax.swing.*;

import app.ihm.Calque.FrameCalque;
import ihm.style.Theme;

import java.awt.*;
import java.awt.event.*;

public class PanelOption extends JPanel implements ActionListener
{
    private JButton btnDecoupe;
    private JButton btnCalque;
    private JButton btnQuitter;

    private FrameAccueil frame;

    public PanelOption(FrameAccueil frame)
    {
        this.setLayout(new GridBagLayout());

        this.frame = frame;

        /*---------------------------*/
        /*  Création des composants  */
        /*---------------------------*/

        JPanel grille = new JPanel();
        grille.setLayout(new BoxLayout(grille, BoxLayout.Y_AXIS));

        this.btnCalque = Theme.button("Calque", Theme.ACCENT);
        this.btnCalque.setAlignmentX(Component.CENTER_ALIGNMENT);
        

        this.btnDecoupe = Theme.button("Decoupe", Theme.ACCENT);
        this.btnDecoupe.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.btnQuitter = Theme.button("Quitter", Theme.DANGER);
        this.btnQuitter.setAlignmentX(Component.CENTER_ALIGNMENT);

        /*---------------------------*/
        /*  Position des composants  */
        /*---------------------------*/

        grille.add(this.btnCalque);
        grille.add(Box.createVerticalStrut(16));
        grille.add(this.btnDecoupe);
        grille.add(Box.createVerticalStrut(16));
        grille.add(this.btnQuitter);

        this.add(grille);

        /*-----------------------------*/
        /*  Activation des composants  */
        /*-----------------------------*/

        this.btnDecoupe.addActionListener(this);
        this.btnQuitter.addActionListener(this);

		this.btnCalque.addActionListener(e -> {
            FrameAccueil accueil = (FrameAccueil) SwingUtilities.getWindowAncestor(this);
            FrameCalque fenetreCalque = new FrameCalque(accueil);
            accueil.setVisible(false);
            fenetreCalque.setVisible(true);
        });

    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == this.btnDecoupe)
        {
            this.frame.ActiveFrameDecoupe();
        }

        if(e.getSource() == this.btnQuitter)
        {
            System.exit(0);
        }

    }
}
