package app;

import app.ihm.FrameAccueil;
import app.metier.ImageTraiter;
import app.metier.partie_2.Outil;
import app.metier.partie_2.Peinture;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/** Relie l'interface graphique aux traitements métier de l'application. */
public class Controleur
{
    
    private FrameAccueil frameAccueil;
    private ImageTraiter imageTraiter;
    private Peinture peinture;

    /** Initialise le modèle de peinture puis ouvre la fenêtre d'accueil. */
    public Controleur()
    {
        this.imageTraiter = new ImageTraiter();
        this.peinture = new Peinture(800, 600); // dimensions par défaut
        this.frameAccueil = new FrameAccueil(this);
    }


    /** Définit le fichier source utilisé par les opérations de découpe. */
    public void setImage(File file)
    {
        this.imageTraiter = new ImageTraiter(file.getAbsolutePath());
    }

    /** Découpe la zone définie par deux points et retourne le fichier créé. */
    public File decoupage(int x1, int y1, int x2, int y2)
    {
       return this.imageTraiter.decoupage(x1, y1, x2, y2);
    }
    /** Point d'entrée de l'application. */
    public static void main(String[] args)
    {
        new Controleur();
    }

    // Accès au modèle de peinture utilisés par les panneaux de l'éditeur.
    public int obtenirLargeurPeinture() { return peinture.obtenirCalqueActif().obtenirLargeur(); }
	public int obtenirHauteurPeinture() { return peinture.obtenirCalqueActif().obtenirHauteur(); }
	public int obtenirNombreCalques() { return peinture.nbCalques(); }
	public int obtenirIndexCalqueActif() { return peinture.obtenirIndexCalqueActif(); }
	public int obtenirCouleurPeinture() { return peinture.obtenirCouleurActuelle(); }
	public int obtenirTaillePinceau() { return peinture.obtenirTaillePinceau(); }
	public Outil obtenirOutilPeinture() { return peinture.obtenirOutilActif(); }
	public void definirCouleurPeinture(int couleur) { peinture.definirCouleurActuelle(couleur); }
	public void definirTaillePinceau(int taille) { peinture.definirTaillePinceau(taille); }
	public void definirOutilPeinture(Outil outil) { peinture.definirOutilActif(outil); }
	public void definirCalquePeinture(int index) { peinture.definirCalqueActif(index); }
	public void ajouterCalquePeinture() { peinture.ajouterCalque(); }
	public BufferedImage obtenirImageCalque(int index) { return peinture.obtenirCalques().get(index).obtenirImage(); }
	public boolean estCalqueVisible(int index) { return peinture.obtenirCalques().get(index).estVisible(); }
	public int obtenirOpaciteCalque(int index) { return peinture.obtenirCalques().get(index).obtenirOpacite(); }
	public void definirOpaciteCalque(int index, int opacite)
	{
		peinture.obtenirCalques().get(index).definirOpacite(opacite);
	}
	public void definirCalqueVisible(int index, boolean visible)
	{
		peinture.obtenirCalques().get(index).definirVisible(visible);
	}
	public String obtenirNomCalque(int index) { return peinture.obtenirCalques().get(index).obtenirNom(); }
	public void supprimerCalquePeinture(int index) { peinture.supprimerCalque(index); }
	public void changerOrdreCalquePeinture(int source, int destination)
	{
		peinture.changerOrdreCalque(source, destination);
	}
	public void commencerActionPeinture(int x, int y) { peinture.commencerAction(x, y); }
	public void continuerActionPeinture(int x, int y) { peinture.continuerAction(x, y); }
	public void terminerActionPeinture(int x, int y) { peinture.terminerAction(x, y); }
	public Rectangle obtenirZoneSelectionnee() { return peinture.obtenirZoneSelectionnee(); }
	public Shape obtenirApercuForme() { return peinture.obtenirApercuForme(); }

	public BufferedImage obtenirImageComplete()
	{
		return peinture.obtenirImageComplete();
	}

	/** Importe une image dans le calque actif; retourne false si le format est illisible. */
	public boolean importerImagePeinture(File fichier) throws IOException
	{
		BufferedImage image = ImageIO.read(fichier);
		if (image == null)
		{
			return false;
		}
		peinture.importerImage(image);
		return true;
	}

	/** Enregistre une copie de l'image du calque demandé au format PNG. */
	public boolean enregistrerCalquePeinture(int indexCalque, String cheminFichier) throws IOException
	{
		if (indexCalque < 0 || indexCalque >= peinture.nbCalques())
		{
			return false;
		}

		BufferedImage imageCalque = peinture.obtenirCalques().get(indexCalque).obtenirImage();
		File fichier = new File(cheminFichier);

		return ImageIO.write(imageCalque, "png", fichier);
	}

}