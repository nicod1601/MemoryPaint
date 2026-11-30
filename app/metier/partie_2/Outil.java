package app.metier.partie_2;

public enum Outil
{
	CRAYON("Dessiner"),
	GOMME("Effacer"),
	POT_DE_PEINTURE("Pot de peinture"),
	SELECTION("Sélection");

	private final String nom;

	Outil(String nom)
	{
		this.nom = nom;
	}

	public String obtenirNom()
	{
		return nom;
	}
}
