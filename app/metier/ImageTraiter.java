
package app.metier;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;





/** Découpe une zone d'une image source et enregistre le résultat en PNG. */
public class ImageTraiter
{

        private String imgSource;
        private String imgDest; 

        private Integer couleurFond ; // Utilisation de Integer pour permettre la valeur null

        private List<BufferedImage> images = new ArrayList<>();

        

        /** Prépare le traitement à partir du chemin de l'image source. */
        public ImageTraiter(String imgSource)
        {
            this.imgSource = imgSource;
            this.imgDest = null;
            this.couleurFond = null; // null représente une couleur non définie
        }

        /** Crée un traitement sans image source définie. */
        public ImageTraiter()
        {
            this.imgSource = null;
            this.imgDest = null;
            this.couleurFond = null;
        }
        

        


        

        


        /**
         * Extrait le rectangle entre les deux points, rend transparente la couleur
         * du pixel supérieur gauche et écrit le résultat dans le dossier images.
         */
        public File decoupage(int x1, int y1, int x2, int y2)
        {
            // Normalise les coins pour accepter un glissement dans n'importe quel sens.
            int xMin = Math.min(x1, x2);
            int yMin = Math.min(y1, y2);
            int xMax = Math.max(x1, x2);
            int yMax = Math.max(y1, y2);

            int largeur = xMax - xMin;
            int hauteur = yMax - yMin; 

            if(largeur <= 0 || hauteur <= 0)
            {
                return null;
            }


            try 
            {
                
                BufferedImage source = ImageIO.read(new File(this.imgSource));
                
                if (source == null)
                {
                    System.out.println("Erreur: Impossible de lire le fichier source " + this.imgSource);
                    return null;
                }

                // L'image de destination doit conserver le canal alpha.
                BufferedImage dest = new BufferedImage(largeur, hauteur, BufferedImage.TYPE_INT_ARGB);
                if (this.couleurFond == null)
                {
                    this.couleurFond = source.getRGB(0, 0);
                    System.out.println("Couleur de fond détectée : " + Integer.toHexString(this.couleurFond));
                }
                // Remplace la couleur de fond détectée par de la transparence.
                for (int y = 0; y < hauteur; y++)
                {
                    for (int x = 0; x < largeur; x++)
                    {
                        int rgb = source.getRGB(xMin + x, yMin + y);
                        if ( rgb == this.couleurFond)
                        {
                            dest.setRGB(x, y, 0x00000000);// transparent
                        }
                        else 
                        {
                            dest.setRGB(x, y, rgb);
                        }
                        
                    }
                }

                // Sauvegarde de l'image
                File destination = prochainFichierDestination();
                this.imgDest = destination.getPath();
                ImageIO.write(dest, "png", destination);
                System.out.println("Image extraite avec succès : " + this.imgDest);

                return destination;
            }
            catch (IOException e)
            {
                System.out.println("Erreur lors du traitement de l'image: " + e.getMessage());
            }

            return null;
        }

        /** Choisit un nom libre afin de ne pas écraser une découpe existante. */
        private File prochainFichierDestination()
        {
            int numero = 1;
            File destination;

            do
            {
                String nom = String.format("schéma_%03d.png", numero++);
                destination = new File("images", nom);
            }
            while (destination.exists());

            return destination;
        }
                






}
