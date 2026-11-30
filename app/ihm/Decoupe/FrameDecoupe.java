package app.ihm.Decoupe;

import java.awt.BorderLayout;

import javax.swing.*;

import app.Controleur;

public class FrameDecoupe extends JFrame
{
    private PanelImage panelImage;
    private PanelMenu panelMenu;
    private PanelListDecoupe panelListDecoupe;

    private Controleur ctrl;

    public FrameDecoupe(Controleur ctrl)
    {
        this.ctrl = ctrl;
        this.setTitle("Decoupe");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(1000, 700);
        this.setLocationRelativeTo(null);



        this.panelImage = new PanelImage();
        this.panelListDecoupe = new PanelListDecoupe(this.panelImage);
        this.panelMenu = new PanelMenu(this.panelImage, this.panelListDecoupe);

        
        this.add(this.panelImage, BorderLayout.CENTER);
        this.add(this.panelMenu, BorderLayout.NORTH);
        JScrollPane listeDefilante = new JScrollPane(this.panelListDecoupe);
        listeDefilante.setPreferredSize(new java.awt.Dimension(190, 0));
        listeDefilante.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(listeDefilante, BorderLayout.WEST);


        this.setVisible(false);
    }
}
