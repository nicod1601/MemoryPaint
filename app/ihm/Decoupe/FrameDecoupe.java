package app.ihm.Decoupe;

import java.awt.BorderLayout;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.swing.*;

import app.Controleur;

public class FrameDecoupe extends JFrame
{
    private PanelImage panelImage;
    private PanelMenu panelMenu;
    private PanelListDecoupe panelListDecoupe;

    private boolean modeSelect;

    private Controleur ctrl;

    public FrameDecoupe(Controleur ctrl)
    {
        this.ctrl = ctrl;
        this.setTitle("Decoupe");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(1000, 700);
        this.setLocationRelativeTo(null);

        this.modeSelect = false;

        this.panelImage = new PanelImage();
        this.panelListDecoupe = new PanelListDecoupe(this.panelImage);
        this.panelMenu = new PanelMenu(this);

        
        this.add(this.panelImage, BorderLayout.CENTER);
        this.add(this.panelMenu, BorderLayout.NORTH);
       
        JScrollPane listeDefilante = new JScrollPane(this.panelListDecoupe);
        listeDefilante.setPreferredSize(new java.awt.Dimension(190, 0));
        listeDefilante.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(listeDefilante, BorderLayout.WEST);


        this.setVisible(false);
    }

    public void ajouterImageImportee(BufferedImage image)
    {
        this.panelListDecoupe.ajouterImage(image);
    }

    public void setImage(File file)
    {
       this.ctrl.setImage(file);
    }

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

}
