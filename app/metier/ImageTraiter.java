
package app.metier;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;





public class ImageTraiter 
{

        private static int compteur = 0;
        private String imgSource;
        private String imgDest; 

        private int couleurFond ;

        private List<BufferedImage> images = new ArrayList<>();

        

        public ImageTraiter(String imgSource) 
        {
            this.imgSource = imgSource;
            this.imgDest = "image_" + ++compteur + ".png";
            this.couleurFond = -1; // -1 représente une couleur non définie
        }

        public ImageTraiter()
        {
            this.imgSource = null;
            this.imgDest = null;
            this.couleurFond = -1;
        }
        

        


        // a voir pour la méthode peinture
        // - On prend par le pixel de haut 
        // - on détermine la couleur avec une méthode récursive qui s'arrete quand un des bords est de la meme couleur. 

        public boolean peinture() 
        {
            return true;
        }


        public void decoupage(int x1, int y1, int x2, int y2)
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
                    return;
                }

                // Type d'image
                int typeImage = source.getType();
                if (typeImage == BufferedImage.TYPE_CUSTOM)
                {
                    typeImage = BufferedImage.TYPE_INT_RGB;
                }

                // Création de l'image de destination
                BufferedImage dest = new BufferedImage(largeur, hauteur, typeImage);

                // Copie pixel par pixel
                for (int y = 0; y < hauteur; y++)
                {
                    for (int x = 0; x < largeur; x++)
                    {
                        int rgb = source.getRGB(xMin + x, yMin + y);
                        if (this.couleurFond == -1)
                        {
                            this.couleurFond = source.getRGB(0,0);
                        }
                        else 
                        {
                            dest.setRGB(x, y, rgb);
                        }
                        
                    }
                }

                // Sauvegarde de l'image
                ImageIO.write(dest, "png", new File(this.imgDest));
                System.out.println("Image extraite avec succès : " + this.imgDest);
            }
            catch (IOException e)
            {
                System.out.println("Erreur lors du traitement de l'image: " + e.getMessage());
            }
        }
                






}
