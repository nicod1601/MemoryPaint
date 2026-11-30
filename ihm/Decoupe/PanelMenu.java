package ihm.Decoupe;

import javax.swing.*;
import java.awt.*;

public class PanelMenu extends JPanel
{
    private JButton btnContoure;
    private JButton btnImportIMG;
    
    public PanelMenu()
    {
        this.btnContoure = new JButton("Contoure");
        this.btnImportIMG = new JButton("Impoter");

        this.add(this.btnContoure);
    }
}
