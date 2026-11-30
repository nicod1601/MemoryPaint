package app.ihm.Decoupe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;

public class PanelMenu extends JPanel implements ActionListener
{
    private JButton btnContoure;
    private JButton btnImportIMG;
    private final PanelImage panelImage;
    private final PanelListDecoupe panelListDecoupe;
    
    public PanelMenu(PanelImage panelImage, PanelListDecoupe panelListDecoupe)
    {
        this.panelImage = panelImage;
        this.panelListDecoupe = panelListDecoupe;
        this.btnContoure = new JButton("Contoure");
        this.btnImportIMG = new JButton("Importer");

        this.add(this.btnContoure);
        this.add(this.btnImportIMG);

        this.btnImportIMG.addActionListener(this);
    }

    public void actionPerformed(ActionEvent event)
    {
        if (event.getSource() != this.btnImportIMG){return;}

        JFileChooser choixFichier = new JFileChooser();
        choixFichier.setDialogTitle("Importer une image");
        choixFichier.setAcceptAllFileFilterUsed(false);
        choixFichier.setFileFilter(new FileNameExtensionFilter("Images (PNG, JPEG, GIF, BMP)", "png", "jpg", "jpeg", "gif", "bmp"));

        if (choixFichier.showOpenDialog(this) != JFileChooser.APPROVE_OPTION){return;}

        try
        {
            BufferedImage image = ImageIO.read(choixFichier.getSelectedFile());
            if (image == null)
            {
                JOptionPane.showMessageDialog(
                    this,
                    "Le fichier selectionne n'est pas une image prise en charge.",
                    "Import impossible",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            this.panelListDecoupe.ajouterImage(image);
        }
        catch (IOException exception)
        {
            JOptionPane.showMessageDialog(
                this,
                "Impossible de lire l'image : " + exception.getMessage(),
                "Erreur d'import",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
