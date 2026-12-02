package app.metier.partie_2;

/** Outils de peinture proposés par l'éditeur. */
public enum Outil
{
	/** Dessine des traits avec la couleur et la taille de pinceau actives. */
	CRAYON("Dessiner"),
	/** Efface les pixels du calque actif. */
	GOMME("Effacer"),
	/** Remplit une zone contiguë de couleur. */
	POT_DE_PEINTURE("Pot de peinture"),
	/** Sélectionne, copie ou colle une zone. */
	SELECTION("Sélection"),
	/** Trace une flèche. */
	FLECHE("Flèche"),
	/** Trace le contour d'un rectangle. */
	RECTANGLE("Rectangle");

	private final String nom;

	Outil(String nom)
	{
		this.nom = nom;
	}

	/** Retourne le libellé affiché dans l'interface. */
	public String obtenirNom()
	{
		return nom;
	}
}
