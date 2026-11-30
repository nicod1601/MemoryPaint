package app.metier.partie_2;

import java.util.ArrayList;
import java.util.List;

public class Peinture
{
	// pour le calque
	private ArrayList<Calque> calques;
	private Calque calqueActif;
	
	// pour l'outil
	private Outil outilActif;

	// pour le pinceau
	private int couleurActuelle;
	private int taillePinceau;

	// pour la taille des calques
	private int largeur;
	private int hauteur;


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
		calques.add(new Calque(largeur, hauteur));
		calques.add(new Calque(largeur, hauteur));
		calques.add(new Calque(largeur, hauteur));

		this.calqueActif = calques.get(0);
		this.outilActif = Outil.CRAYON;
		this.couleurActuelle = 0xFF000000; // noir par défaut
		this.taillePinceau = 10; // taille par défaut
	}


	// methodes pour gérer les calques
	public void ajouterCalque()
	{
		calques.add(new Calque(this.largeur, this.hauteur));
	}
	
	public void supprimerCalque(int index)
	{
		if (index < 0 || index >= calques.size())
		{
			throw new IllegalArgumentException("Index de calque invalide.");
		}
		calques.remove(index);
		if (calqueActif == calques.get(index))
		{
			calqueActif = calques.get(0); // définir le premier calque comme actif si le calque actif est supprimé
		}
	}

	public void changerOrdreCalque(int indexSource, int indexDestination)
	{
		if (indexSource < 0 || indexSource >= calques.size() || indexDestination < 0 || indexDestination >= calques.size())
		{
			throw new IllegalArgumentException("Index de calque invalide.");
		}
		Calque calque = calques.remove(indexSource);
		calques.add(indexDestination, calque);
	}


	// Getters
	public Outil obtenirOutilActif()
	{
		return outilActif;
	}

	public Calque obtenirCalqueActif()
	{
		return calqueActif;
	}

	public int obtenirCouleurActuelle()
	{
		return couleurActuelle;
	}

	public int obtenirTaillePinceau()
	{
		return taillePinceau;
	}

	public List<Calque> obtenirCalques()
	{
		return new ArrayList<>(calques);
	}

	public int nbCalques()
	{
		return calques.size();
	}

	// setters
	public void definirCalqueActif(int index)
	{
		if (index < 0 || index >= calques.size())
		{
			throw new IllegalArgumentException("Index de calque invalide.");
		}
		calqueActif = calques.get(index);
	}

	public void definirOutilActif(Outil outil)
	{
		if (outil == null)
		{
			throw new IllegalArgumentException("L'outil ne peut pas être nul.");
		}
		outilActif = outil;
	}

	public void definirCouleurActuelle(int couleurArgb)
	{
		couleurActuelle = couleurArgb;
	}

	public void definirTaillePinceau(int taille)
	{
		if (taille <= 0)
		{
			throw new IllegalArgumentException("La taille du pinceau doit être positive.");
		}
		taillePinceau = taille;
	}

}
