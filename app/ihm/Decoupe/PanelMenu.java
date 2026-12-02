package app.ihm.Decoupe;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;

import ihm.style.Theme;

/** Barre d'actions pour importer une image, découper et revenir à l'accueil. */
public class PanelMenu extends JPanel implements ActionListener
{
    private JButton btnContoure;
    private JButton btnImportIMG;
    private JButton btnRetour;
    private final FrameDecoupe frameDecoupe;

    /** Crée les boutons de la barre et enregistre leurs écouteurs. */
    public PanelMenu(FrameDecoupe frameDecoupe)
    {
        this.frameDecoupe = frameDecoupe;

        this.setBackground(Theme.PANEL);


        this.btnContoure = Theme.button("✂", Theme.ACCENT);
        this.btnContoure.setEnabled(false);
        this.btnImportIMG = Theme.button("Importer", Theme.ACCENT_SOFT);
        this.btnRetour = Theme.button("↩︎", Theme.ACCENT);

        this.add(this.btnContoure);
        this.add(this.btnImportIMG);
        this.add(this.btnRetour);

        this.btnImportIMG.addActionListener(this);
        this.btnContoure.addActionListener(this);
        this.btnRetour.addActionListener(this);
    }

    /** Traite les demandes d'import, de sélection et de retour. */
    public void actionPerformed(ActionEvent event)
    {
        if (event.getSource() == this.btnImportIMG)
        {

            JFileChooser choixFichier = new JFileChooser();
            choixFichier.setDialogTitle("Importer une image");
            choixFichier.setAcceptAllFileFilterUsed(false);
            choixFichier.setFileFilter(new FileNameExtensionFilter(
                "Images (PNG, JPEG, GIF, BMP)", "png", "jpg", "jpeg", "gif", "bmp"));

            if (choixFichier.showOpenDialog(this) != JFileChooser.APPROVE_OPTION){return;}

            try
            {
                BufferedImage image = ImageIO.read(choixFichier.getSelectedFile());
                
                // La source est transmise au moteur de découpe après sélection du fichier.
                this.frameDecoupe.setImage(choixFichier.getSelectedFile());
                
                if (image == null)
                {
                    JOptionPane.showMessageDialog(
                        this,
                        "Le fichier selectionne n'est pas une image prise en charge.",
                        "Import impossible",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }

                this.frameDecoupe.ajouterImageImportee(image);
                this.btnContoure.setEnabled(true);
                this.btnImportIMG.setEnabled(false);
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


        if(event.getSource() == this.btnContoure)
        {
            this.frameDecoupe.ActiveModeSelection();
        }

        if(event.getSource() == this.btnRetour)
        {
            this.frameDecoupe.retourFrameAccueil();
        }
    }
}
