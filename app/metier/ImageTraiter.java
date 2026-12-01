
package app.metier;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;





public class ImageTraiter 
{

        private String imgSource;
        private String imgDest; 

        private Integer couleurFond ; // Utilisation de Integer pour permettre la valeur null

        private List<BufferedImage> images = new ArrayList<>();

        

        public ImageTraiter(String imgSource) 
        {
            this.imgSource = imgSource;
            this.imgDest = null;
            this.couleurFond = null; // null représente une couleur non définie
        }

        public ImageTraiter()
        {
            this.imgSource = null;
            this.imgDest = null;
            this.couleurFond = null;
        }
        

        


        

        


        public File decoupage(int x1, int y1, int x2, int y2)
        {
            // on supprime la couleur de fond de l'image

            

            int xMin = Math.min(x1, x2);
            int yMin = Math.min(y1, y2);
            int xMax = Math.max(x1, x2);
            int yMax = Math.max(y1, y2);

            int largeur = xMax - xMin;
            int hauteur = yMax - yMin; 


            try 
            {
                
                BufferedImage source = ImageIO.read(new File(this.imgSource));
                
                if (source == null)
                {
                    System.out.println("Erreur: Impossible de lire le fichier source " + this.imgSource);
                    return null;
                }

                // Type d'image
                int typeImage = source.getType();
                if (typeImage == BufferedImage.TYPE_CUSTOM)
                {
                    typeImage = BufferedImage.TYPE_INT_RGB;
                }

                // Création de l'image de destination
                BufferedImage dest = new BufferedImage(largeur, hauteur, typeImage);
                if (this.couleurFond == null)
                {
                    this.couleurFond = source.getRGB(0, 0);
                    System.out.println("Couleur de fond détectée : " + Integer.toHexString(this.couleurFond));
                }
                // Copie pixel par pixel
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
