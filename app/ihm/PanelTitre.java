package app.ihm;

import javax.swing.*;

import ihm.style.Theme;

import java.awt.*;

public class PanelTitre extends JPanel
{
    private JLabel titre;

    public PanelTitre()
    {
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Theme.HEADER_BG);

        this.titre = Theme.labelTitle("MemoryPaint");

        this.add(this.titre);
        this.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
    }
}
