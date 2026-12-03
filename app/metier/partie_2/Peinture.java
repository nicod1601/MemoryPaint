package app.metier.partie_2;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.*;
import java.awt.AlphaComposite;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;

/**
 * Modèle de peinture : conserve les calques, les réglages et l'état des outils
 * pendant les gestes de dessin.
 */
public class Peinture
{
	// Calques et calque sélectionné.
	private ArrayList<Calque> calques;
	private Calque calqueActif;
	private int numeroCalque = 1;
	
	// Réglages de l'outil de peinture courant.
	private Outil outilActif;

	// Réglages du pinceau utilisés par les opérations de dessin.
	private int couleurActuelle;
	private int taillePinceau;

	// Dimensions communes au canevas et à ses calques.
	private int largeur;
	private int hauteur;

	// État temporaire conservé entre le début, le déplacement et la fin d'un geste.
	private Outil outilDeLAction;
	private boolean actionEnCours;
	private boolean collageEnCours;
	private int dernierX;
	private int dernierY;
	private Point debutForme;
	private Point finForme;
	private Point debutSelection;
	private Rectangle zoneSelectionnee;
	private int[][] pressePapiers;


	/** Crée un canevas de taille fixe avec trois calques transparents. */
	public Peinture(int largeur, int hauteur)
	{
		if (largeur <= 0 || hauteur <= 0)
		{
			throw new IllegalArgumentException("La largeur et la hauteur doivent être positives.");
		}

		this.largeur = largeur;
		this.hauteur = hauteur;
		this.calques = new ArrayList<>();

		// 3 calques par défaut
		this.ajouterCalque();
		this.ajouterCalque();
		this.ajouterCalque();

		this.calqueActif = calques.get(0);
		this.outilActif = Outil.CRAYON;
		this.couleurActuelle = 0xFF000000; // noir par défaut
		this.taillePinceau = 10; // taille par défaut
	}


	// Gestion des calques.
	/** Ajoute un nouveau calque transparent à la pile. */
	public void ajouterCalque()
	{
		calques.add(new Calque("Calque " + numeroCalque++, this.largeur, this.hauteur));
	}
	
	/** Supprime le calque indiqué, sans autoriser la suppression du dernier. */
	public void supprimerCalque(int index)
	{
		if (index < 0 || index >= calques.size())
		{
			throw new IllegalArgumentException("Index de calque invalide.");
		}
		if (calques.size() <= 1)
		{
			throw new IllegalStateException("Impossible de supprimer le dernier calque.");
		}
		Calque supprime = calques.remove(index);
		if (calqueActif == supprime)
		{
			calqueActif = calques.get(0); // définir le premier calque comme actif si le calque actif est supprimé
		}
	}

	/** Déplace un calque à une nouvelle position dans la pile. */
	public void changerOrdreCalque(int indexSource, int indexDestination)
	{
		if (indexSource < 0 || indexSource >= calques.size() || indexDestination < 0 || indexDestination >= calques.size())
		{
			throw new IllegalArgumentException("Index de calque invalide.");
		}
		Calque calque = calques.remove(indexSource);
		calques.add(indexDestination, calque);
	}


	// Accesseurs du modèle.
	public Outil obtenirOutilActif()
	{
		return outilActif;
	}

	public Calque obtenirCalqueActif()
	{
		return calqueActif;
	}

	public int obtenirIndexCalqueActif()
	{
		return calques.indexOf(calqueActif);
	}

	public int obtenirCouleurActuelle()
	{
		return couleurActuelle;
	}

	public int obtenirTaillePinceau()
	{
		return taillePinceau;
	}

	/** Retourne une copie de la liste pour protéger la collection interne. */
	public List<Calque> obtenirCalques()
	{
		return new ArrayList<>(calques);
	}

	public int nbCalques()
	{
		return calques.size();
	}

	/**
	 * Compose les calques visibles en respectant leur ordre dans la pile.
	 */
	public BufferedImage obtenirImageComplete()
	{
		BufferedImage image = new BufferedImage(
			this.calqueActif.obtenirLargeur(), this.calqueActif.obtenirHauteur(), BufferedImage.TYPE_INT_ARGB);
		Graphics2D contexte = image.createGraphics();
		List<Calque> calques = this.obtenirCalques();
		for (int index = calques.size() - 1; index >= 0; index--)
		{
			Calque calque = calques.get(index);
			if (calque.estVisible())
			{
				float opacite = calque.obtenirOpacite() / 100.0f;
				contexte.setComposite(AlphaComposite.getInstance(
					AlphaComposite.SRC_OVER, opacite));
				contexte.drawImage(calque.obtenirImage(), 0, 0, null);
			}
		}
		contexte.dispose();
		return image;
	}

	// Modification des réglages et du calque actif.
	/** Sélectionne le calque actif après validation de son index. */
	public void definirCalqueActif(int index)
	{
		if (index < 0 || index >= calques.size())
		{
			throw new IllegalArgumentException("Index de calque invalide.");
		}
		calqueActif = calques.get(index);
	}

	/** Change l'outil utilisé pour les prochains gestes de peinture. */
	public void definirOutilActif(Outil outil)
	{
		if (outil == null)
		{
			throw new IllegalArgumentException("L'outil ne peut pas être nul.");
		}
		outilActif = outil;
	}

	/** Définit la couleur du pinceau au format ARGB. */
	public void definirCouleurActuelle(int couleurArgb)
	{
		couleurActuelle = couleurArgb;
	}

	/** Définit une taille de pinceau strictement positive. */
	public void definirTaillePinceau(int taille)
	{
		if (taille <= 0)
		{
			throw new IllegalArgumentException("La taille du pinceau doit être positive.");
		}
		taillePinceau = taille;
	}

	// Cycle des gestes de peinture appelé par le contrôleur.
	/** Démarre un geste et mémorise l'outil qui devra le terminer. */
	public void commencerAction(int x, int y)
	{
		if (actionEnCours)
		{
			throw new IllegalStateException("Une action est déjà en cours.");
		}
		verifierCoordonnees(x, y);

		outilDeLAction = outilActif;
		actionEnCours = true;
		collageEnCours = false;

		switch (outilDeLAction)
		{
			case CRAYON:
			case GOMME:
				appliquerTrait(x, y, x, y);
				dernierX = x;
				dernierY = y;
				break;
			case POT_DE_PEINTURE:
				remplir(x, y);
				break;
			case SELECTION:
				if (pressePapiers != null)
				{
					coller(x, y);
					collageEnCours = true;
				}
				else
				{
					debutSelection = new Point(x, y);
					zoneSelectionnee = new Rectangle(x, y, 1, 1);
				}
				break;
			case FLECHE:
			case RECTANGLE:
				commencerForme(x, y);
				break;
			default:
				throw new IllegalStateException("L’outil actif n’est pas pris en charge.");
		}
	}

	/** Applique la progression du geste à partir des nouvelles coordonnées. */
	public void continuerAction(int x, int y)
	{
		exigerActionEnCours();
		verifierCoordonnees(x, y);

		if (outilDeLAction == Outil.CRAYON || outilDeLAction == Outil.GOMME)
		{
			if (x != dernierX || y != dernierY)
			{
				appliquerTrait(dernierX, dernierY, x, y);
			}
			dernierX = x;
			dernierY = y;
		}
		else if (outilDeLAction == Outil.SELECTION && !collageEnCours)
		{
			zoneSelectionnee = creerRectangle(debutSelection, new Point(x, y));
		}
		else if (outilDeLAction == Outil.FLECHE || outilDeLAction == Outil.RECTANGLE)
		{
			finForme = new Point(x, y);
		}
	}

	/** Termine le geste et finalise les opérations propres à l'outil actif. */
	public void terminerAction(int x, int y)
	{
		exigerActionEnCours();
		continuerAction(x, y);

		if (outilDeLAction == Outil.SELECTION && !collageEnCours)
		{
			copierZoneSelectionnee();
		}
		else if (outilDeLAction == Outil.FLECHE || outilDeLAction == Outil.RECTANGLE)
		{
			terminerForme();
		}

		actionEnCours = false;
		outilDeLAction = null;
	}

	/**
	 * Ajuste l'image aux dimensions du canevas et remplace le contenu du calque
	 * actif.
	 */
	public void importerImage(BufferedImage image)
	{
		if (image == null)
		{
			throw new IllegalArgumentException("L'image ne peut pas être nulle.");
		}
		if (actionEnCours)
		{
			throw new IllegalStateException("Impossible d'importer une image pendant une action.");
		}

		BufferedImage imageAjustee = new BufferedImage(
			largeur, hauteur, BufferedImage.TYPE_INT_ARGB);
		Graphics2D contexte = imageAjustee.createGraphics();
		try
		{
			contexte.drawImage(image, 0, 0, largeur, hauteur, null);
		}
		finally
		{
			contexte.dispose();
		}

		for (int y = 0; y < hauteur; y++)
		{
			for (int x = 0; x < largeur; x++)
			{
				calqueActif.modifierPixel(x, y, imageAjustee.getRGB(x, y));
			}
		}

		pressePapiers = null;
		zoneSelectionnee = null;
		debutSelection = null;
	}

	/** Retourne une copie de la sélection courante, ou null si elle est absente. */
	public Rectangle obtenirZoneSelectionnee()
	{
		return zoneSelectionnee == null ? null : new Rectangle(zoneSelectionnee);
	}

	/** Construit la forme temporaire affichée pendant le tracé. */
	public Shape obtenirApercuForme()
	{
		if (debutForme == null || finForme == null)
		{
			return null;
		}

		if (outilDeLAction == Outil.RECTANGLE)
		{
			int x = Math.min(debutForme.x, finForme.x);
			int y = Math.min(debutForme.y, finForme.y);
			return new Rectangle2D.Double(x, y,
				Math.abs(debutForme.x - finForme.x),
				Math.abs(debutForme.y - finForme.y));
		}

		if (outilDeLAction == Outil.FLECHE)
		{
			return creerFleche();
		}

		return null;
	}

	/** Efface la sélection et son contenu copié si aucun geste n'est en cours. */
	public void annulerSelection()
	{
		if (actionEnCours)
		{
			throw new IllegalStateException("Impossible d’annuler une sélection pendant une action.");
		}
		zoneSelectionnee = null;
		debutSelection = null;
		pressePapiers = null;
	}

	/**
	 * Parcourt les pixels d'un segment afin d'obtenir un trait continu entre
	 * deux points.
	 */
	private void appliquerTrait(int xDebut, int yDebut, int xFin, int yFin)
	{
		boolean gomme = outilDeLAction == Outil.GOMME;
		int deltaX = Math.abs(xFin - xDebut);
		int pasX = xDebut < xFin ? 1 : -1;
		int deltaY = -Math.abs(yFin - yDebut);
		int pasY = yDebut < yFin ? 1 : -1;
		int erreur = deltaX + deltaY;
		int x = xDebut;
		int y = yDebut;

		while (true)
		{
			appliquerPinceau(x, y, gomme);
			if (x == xFin && y == yFin)
			{
				break;
			}

			int doubleErreur = 2 * erreur;
			if (doubleErreur >= deltaY)
			{
				erreur += deltaY;
				x += pasX;
			}
			if (doubleErreur <= deltaX)
			{
				erreur += deltaX;
				y += pasY;
			}
		}
	}

	private void commencerForme(int x, int y)
	{
		debutForme = new Point(x, y);
		finForme = new Point(x, y);
	}

	private void terminerForme()
	{
		if (outilDeLAction == Outil.RECTANGLE)
		{
			dessinerRectangle();
		}
		else
		{
			dessinerFleche();
		}

		debutForme = null;
		finForme = null;
	}

	/** Trace les quatre côtés du rectangle défini par les points du geste. */
	private void dessinerRectangle()
	{
		int xDebut = Math.min(debutForme.x, finForme.x);
		int yDebut = Math.min(debutForme.y, finForme.y);
		int xFin = Math.max(debutForme.x, finForme.x);
		int yFin = Math.max(debutForme.y, finForme.y);

		appliquerTrait(xDebut, yDebut, xFin, yDebut);
		if (yFin > yDebut)
		{
			appliquerTrait(xDebut, yFin, xFin, yFin);
		}
		if (yFin - yDebut > 1)
		{
			appliquerTrait(xDebut, yDebut + 1, xDebut, yFin - 1);
			if (xFin > xDebut)
			{
				appliquerTrait(xFin, yDebut + 1, xFin, yFin - 1);
			}
		}
	}

	/** Trace le segment principal et les deux côtés de la pointe de flèche. */
	private void dessinerFleche()
	{
		double deltaX = finForme.x - debutForme.x;
		double deltaY = finForme.y - debutForme.y;
		double longueur = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
		appliquerTrait(debutForme.x, debutForme.y, finForme.x, finForme.y);

		if (longueur == 0)
		{
			return;
		}

		double longueurPointe = Math.min(longueur * 0.35,
			Math.max(6.0, taillePinceau * 3.0));
		double angle = Math.atan2(deltaY, deltaX);
		double anglePointe = Math.PI / 6.0;
		int xPointeGauche = (int) Math.round(
			finForme.x - longueurPointe * Math.cos(angle - anglePointe));
		int yPointeGauche = (int) Math.round(
			finForme.y - longueurPointe * Math.sin(angle - anglePointe));
		int xPointeDroite = (int) Math.round(
			finForme.x - longueurPointe * Math.cos(angle + anglePointe));
		int yPointeDroite = (int) Math.round(
			finForme.y - longueurPointe * Math.sin(angle + anglePointe));
		appliquerTrait(finForme.x, finForme.y, xPointeGauche, yPointeGauche);
		appliquerTrait(finForme.x, finForme.y, xPointeDroite, yPointeDroite);
	}

	/** Crée la géométrie de prévisualisation de la flèche en cours. */
	private Shape creerFleche()
	{
		double deltaX = finForme.x - debutForme.x;
		double deltaY = finForme.y - debutForme.y;
		double longueur = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
		double longueurPointe = Math.min(longueur * 0.35,
			Math.max(6.0, taillePinceau * 3.0));
		double angle = Math.atan2(deltaY, deltaX);
		double anglePointe = Math.PI / 6.0;
		Path2D.Double fleche = new Path2D.Double();
		fleche.moveTo(debutForme.x, debutForme.y);
		fleche.lineTo(finForme.x, finForme.y);
		fleche.lineTo(finForme.x - longueurPointe * Math.cos(angle - anglePointe),
			finForme.y - longueurPointe * Math.sin(angle - anglePointe));
		fleche.moveTo(finForme.x, finForme.y);
		fleche.lineTo(finForme.x - longueurPointe * Math.cos(angle + anglePointe),
			finForme.y - longueurPointe * Math.sin(angle + anglePointe));
		return fleche;
	}

	/** Applique le pinceau carré autour d'un pixel, ou l'efface si nécessaire. */
	private void appliquerPinceau(int centreX, int centreY, boolean gomme)
	{
		int debutX = centreX - (taillePinceau - 1) / 2;
		int debutY = centreY - (taillePinceau - 1) / 2;
		for (int y = debutY; y < debutY + taillePinceau; y++)
		{
			for (int x = debutX; x < debutX + taillePinceau; x++)
			{
				if (x >= 0 && x < largeur && y >= 0 && y < hauteur)
				{
					int couleurPixel = gomme
						? 0
						: composerCouleurs(
							couleurActuelle, calqueActif.obtenirCouleurPixel(x, y));
					calqueActif.modifierPixel(x, y, couleurPixel);
				}
			}
		}
	}

	/** Compose deux pixels ARGB en conservant correctement leur transparence. */
	private int composerCouleurs(int couleurSource, int couleurDestination)
	{
		int alphaSource = couleurSource >>> 24;
		if (alphaSource == 255)
		{
			return couleurSource;
		}
		if (alphaSource == 0)
		{
			return couleurDestination;
		}

		int alphaDestination = couleurDestination >>> 24;
		double alphaSourceNormalise = alphaSource / 255.0;
		double alphaDestinationNormalise = alphaDestination / 255.0;
		double alphaFinalNormalise = alphaSourceNormalise
			+ alphaDestinationNormalise * (1.0 - alphaSourceNormalise);
		int alphaFinal = (int) Math.round(alphaFinalNormalise * 255.0);

		int rouge = composerComposante(
			(couleurSource >>> 16) & 0xFF,
			(couleurDestination >>> 16) & 0xFF,
			alphaSourceNormalise,
			alphaDestinationNormalise,
			alphaFinalNormalise);
		int vert = composerComposante(
			(couleurSource >>> 8) & 0xFF,
			(couleurDestination >>> 8) & 0xFF,
			alphaSourceNormalise,
			alphaDestinationNormalise,
			alphaFinalNormalise);
		int bleu = composerComposante(
			couleurSource & 0xFF,
			couleurDestination & 0xFF,
			alphaSourceNormalise,
			alphaDestinationNormalise,
			alphaFinalNormalise);

		return (alphaFinal << 24) | (rouge << 16) | (vert << 8) | bleu;
	}

	/** Calcule une composante RGB après composition alpha. */
	private int composerComposante(
		int composanteSource,
		int composanteDestination,
		double alphaSource,
		double alphaDestination,
		double alphaFinal)
	{
		double valeur = (composanteSource * alphaSource
			+ composanteDestination * alphaDestination * (1.0 - alphaSource))
			/ alphaFinal;
		return (int) Math.round(valeur);
	}

	/** Remplit la région contiguë de pixels ayant la couleur du point de départ. */
	private void remplir(int x, int y)
	{
		int couleurCible = calqueActif.obtenirCouleurPixel(x, y);
		if (couleurCible == couleurActuelle)
		{
			return;
		}

		ArrayDeque<Integer> pixelsEnAttente = new ArrayDeque<>();
		pixelsEnAttente.add(y * largeur + x);
		calqueActif.modifierPixel(x, y, couleurActuelle);

		while (!pixelsEnAttente.isEmpty())
		{
			int indicePixel = pixelsEnAttente.removeFirst();
			int xPixel = indicePixel % largeur;
			int yPixel = indicePixel / largeur;
			ajouterPixelAremplir(pixelsEnAttente,
				xPixel - 1, yPixel, couleurCible);
			ajouterPixelAremplir(pixelsEnAttente,
				xPixel + 1, yPixel, couleurCible);
			ajouterPixelAremplir(pixelsEnAttente,
				xPixel, yPixel - 1, couleurCible);
			ajouterPixelAremplir(pixelsEnAttente,
				xPixel, yPixel + 1, couleurCible);
		}
	}

	/** Ajoute à la file un voisin correspondant à la couleur cible. */
	private void ajouterPixelAremplir(
		ArrayDeque<Integer> pixelsEnAttente,
		int x,
		int y,
		int couleurCible)
	{
		if (x >= 0 && x < largeur
			&& y >= 0 && y < hauteur
			&& calqueActif.obtenirCouleurPixel(x, y) == couleurCible)
		{
			calqueActif.modifierPixel(x, y, couleurActuelle);
			pixelsEnAttente.add(y * largeur + x);
		}
	}

	/** Copie les pixels de la sélection dans le presse-papiers interne. */
	private void copierZoneSelectionnee()
	{
		pressePapiers = new int[zoneSelectionnee.height][zoneSelectionnee.width];
		for (int y = 0; y < zoneSelectionnee.height; y++)
		{
			for (int x = 0; x < zoneSelectionnee.width; x++)
			{
				pressePapiers[y][x] = calqueActif.obtenirCouleurPixel(
					zoneSelectionnee.x + x, zoneSelectionnee.y + y);
			}
		}
	}

	/** Colle le presse-papiers centré sur le point et tronqué aux limites. */
	private void coller(int destinationX, int destinationY)
	{
		destinationX -= pressePapiers[0].length / 2;
		destinationY -= pressePapiers.length / 2;

		for (int y = 0; y < pressePapiers.length; y++)
		{
			for (int x = 0; x < pressePapiers[y].length; x++)
			{
				int xDestination = destinationX + x;
				int yDestination = destinationY + y;
				if (xDestination >= 0 && xDestination < largeur
					&& yDestination >= 0 && yDestination < hauteur)
				{
					int couleurPixel = composerCouleurs(
						pressePapiers[y][x],
						calqueActif.obtenirCouleurPixel(xDestination, yDestination));
					calqueActif.modifierPixel(xDestination, yDestination, couleurPixel);
				}
			}
		}
		pressePapiers = null;
		zoneSelectionnee = null;
		debutSelection = null;
	}

	/** Construit un rectangle normalisé incluant les deux points extrêmes. */
	private Rectangle creerRectangle(Point debut, Point fin)
	{
		int x = Math.min(debut.x, fin.x);
		int y = Math.min(debut.y, fin.y);
		return new Rectangle(x, y,
			Math.abs(debut.x - fin.x) + 1,
			Math.abs(debut.y - fin.y) + 1);
	}

	/** Refuse toute coordonnée située en dehors du canevas. */
	private void verifierCoordonnees(int x, int y)
	{
		if (x < 0 || x >= largeur || y < 0 || y >= hauteur)
		{
			throw new IllegalArgumentException("Les coordonnées doivent être dans les limites du calque.");
		}
	}

	/** Vérifie qu'une action a bien été commencée avant de la poursuivre. */
	private void exigerActionEnCours()
	{
		if (!actionEnCours)
		{
			throw new IllegalStateException("Aucune action n’est en cours.");
		}
	}

}