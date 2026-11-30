package ihm;

import javax.swing.*;
import java.awt.*;

public class FrameAccueil extends JFrame
{
    private PanelTitre  panelTitre;
    private PanelOption panelOption;


    public FrameAccueil()
    {

        this.setTitle("MemoryPaint");
        //Image icon = Toolkit.getDefaultToolkit().getImage("./img/logo.png");
        //this.setIconImage(icon);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 610);
        this.setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);



        /*---------------------------*/
        /*  Création des composants  */
        /*---------------------------*/
        this.panelTitre  = new PanelTitre();
        this.panelOption = new PanelOption();



        /*---------------------------*/
        /*  Position des composants  */
        /*---------------------------*/

        this.add(this.panelTitre, BorderLayout.NORTH);
        this.add(this.panelOption);

        this.setVisible(true);


        /*-----------------------------*/
        /*  Activation des composants  */
        /*-----------------------------*/
    }
}