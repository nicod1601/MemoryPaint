package app.metier.partie_2;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Calque
{
	private final BufferedImage image;
	private final String nom;
	private boolean visible = true;
	private int opacite = 100;

	public Calque(String nom, int largeur, int hauteur)
	{
		if (largeur <= 0 || hauteur <= 0)
		{
			throw new IllegalArgumentException("La largeur et la hauteur doivent être positives.");
		}

		this.nom = nom;
		image = new BufferedImage(largeur, hauteur, BufferedImage.TYPE_INT_ARGB);
	}

	public String obtenirNom()
	{
		return nom;
	}

	public boolean estVisible()
	{
		return visible;
	}

	public int obtenirOpacite()
	{
		return opacite;
	}

	public void definirOpacite(int opacite)
	{
		if (opacite < 0 || opacite > 100)
		{
			throw new IllegalArgumentException("L'opacité doit être comprise entre 0 et 100.");
		}
		this.opacite = opacite;
	}

	public void definirVisible(boolean visible)
	{
		this.visible = visible;
	}

	public int obtenirLargeur()
	{
		return image.getWidth();
	}

	public int obtenirHauteur()
	{
		return image.getHeight();
	}

	public int obtenirCouleurPixel(int x, int y)
	{
		verifierCoordonnees(x, y);
		return image.getRGB(x, y);
	}

	public void modifierPixel(int x, int y, int couleurArgb)
	{
		verifierCoordonnees(x, y);
		image.setRGB(x, y, couleurArgb);
	}

	public BufferedImage obtenirImage()
	{
		BufferedImage copie = new BufferedImage(
			obtenirLargeur(), obtenirHauteur(), BufferedImage.TYPE_INT_ARGB);
		Graphics2D contexteGraphique = copie.createGraphics();
		contexteGraphique.drawImage(image, 0, 0, null);
		contexteGraphique.dispose();
		return copie;
	}

	private void verifierCoordonnees(int x, int y)
	{
		if (x < 0 || x >= obtenirLargeur() || y < 0 || y >= obtenirHauteur())
		{
			throw new IllegalArgumentException("Les coordonnées doivent être dans les limites du calque.");
		}
	}
}