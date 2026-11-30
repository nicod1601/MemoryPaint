package app.ihm;

import javax.swing.*;
import java.awt.*;

public class PanelTitre extends JPanel
{
    private JLabel titre;

    public PanelTitre()
    {
        this.setLayout(new FlowLayout(FlowLayout.CENTER));

        this.titre = new JLabel("MemoryPaint");
        this.titre.setFont(this.titre.getFont().deriveFont(Font.BOLD, 36f));

        this.add(this.titre);
        this.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
    }
}
