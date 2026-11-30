package ihm;

import javax.swing.*;
import java.awt.*;

public class PanelOption extends JPanel
{
    private JButton btnDecoupe;
    private JButton btnCalque;
    private JButton btnQuitter;

    public PanelOption()
    {
        this.setLayout(new GridBagLayout());

        /*---------------------------*/
        /*  Création des composants  */
        /*---------------------------*/

        JPanel grille = new JPanel();
        grille.setLayout(new BoxLayout(grille, BoxLayout.Y_AXIS));

        this.btnCalque = new JButton("Calque");
        this.btnCalque.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.btnDecoupe = new JButton("Decoupe");
        this.btnDecoupe.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.btnQuitter = new JButton("Quitter");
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
    }
}
