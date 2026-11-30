package ihm.Decoupe;

import java.awt.BorderLayout;

import javax.swing.*;

public class FrameDecoupe extends JFrame
{
    private PanelImage panelImage;
    private PanelMenu panelMenu;

    public FrameDecoupe()
    {
        this.panelImage = new PanelImage();
        this.panelMenu = new PanelMenu();

        this.add(this.panelImage);
        this.add(this.panelMenu, BorderLayout.NORTH);
    }
}
