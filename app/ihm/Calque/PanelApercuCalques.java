package app.ihm.Calque;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.Timer;
import app.Controleur;
import ihm.style.Theme;

public class PanelApercuCalques extends JPanel
{
	private static final long serialVersionUID = 1L;
	private static final int LARGEUR_VIGNETTE = 130;
	private static final int ESPACE = 8;
	private static final int HAUTEUR_TITRE = 16;
	private static final int POSITION_INITIALE_Y = 22;
	private static final int HAUTEUR_SUPPLEMENTAIRE = 40;
	private static final int TAILLE_CASE_DAMIER = 8;

	private final Controleur controleur;
	private final Timer minuteur;

	public PanelApercuCalques(Controleur controleur)
	{
		this.controleur = controleur;
		this.configurerApparence();
		this.minuteur = new Timer(300, evenement -> this.actualiserApercu());
	}

	private void configurerApparence()
	{
		javax.swing.border.TitledBorder bordure = BorderFactory.createTitledBorder(
		BorderFactory.createLineBorder(Theme.BORDER), "Aperçu des calques");
		bordure.setTitleColor(Theme.TEXT);
		this.setBorder(bordure);
		this.setBackground(Theme.PANEL);
		this.setForeground(Theme.TEXT);
	}

	

	private void actualiserApercu()
	{
		this.actualiserTaille();
		this.repaint();
	}

	private int obtenirHauteurVignette()
	{
		return Math.max(1, LARGEUR_VIGNETTE * this.controleur.obtenirHauteurPeinture() / this.controleur.obtenirLargeurPeinture());
	}

	private void actualiserTaille()
	{
		int hauteurVignette = this.obtenirHauteurVignette();
		int hauteurCellule = HAUTEUR_TITRE + hauteurVignette + ESPACE;
		Dimension taille = new Dimension(LARGEUR_VIGNETTE + 2 * ESPACE + 20, this.controleur.obtenirNombreCalques() * hauteurCellule + HAUTEUR_SUPPLEMENTAIRE);

		if (!taille.equals(this.getPreferredSize()))
		{
			this.setPreferredSize(taille);
			this.revalidate();
		}
	}

	protected void paintComponent(Graphics graphismes)
	{
		super.paintComponent(graphismes);
		Graphics2D contexteGraphique = (Graphics2D) graphismes.create();
		try
		{
			contexteGraphique.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
			this.dessinerCalques(contexteGraphique);
		}
		finally
		{
			contexteGraphique.dispose();
		}
	}

	private void dessinerCalques(Graphics2D contexteGraphique)
	{
		int hauteurVignette = this.obtenirHauteurVignette();
		int indexActif = this.controleur.obtenirIndexCalqueActif();
		int positionY = POSITION_INITIALE_Y;

		for (int index = 0;
			index < this.controleur.obtenirNombreCalques();
			index++)
		{
			this.dessinerCalque(
				contexteGraphique, index, indexActif, positionY, hauteurVignette);
			positionY += HAUTEUR_TITRE + hauteurVignette + ESPACE;
		}
	}

	private void dessinerCalque(
		Graphics2D contexteGraphique,
		int index,
		int indexActif,
		int positionY,
		int hauteurVignette)
	{
		int positionX = ESPACE + 4;
		int positionVignetteY = positionY + HAUTEUR_TITRE;

		contexteGraphique.setColor(Theme.TEXT);
		String titre = "Calque " + (index + 1)
			+ (index == indexActif ? " (actif)" : "");
		if (!this.controleur.estCalqueVisible(index))
		{
			titre += " - masqué";
		}
		contexteGraphique.drawString(titre, positionX, positionY + 12);

		this.dessinerDamier(
			contexteGraphique, positionX, positionVignetteY,
			LARGEUR_VIGNETTE, hauteurVignette);
		BufferedImage image = this.controleur.obtenirImageCalque(index);
		contexteGraphique.drawImage(
			image, positionX, positionVignetteY,
			LARGEUR_VIGNETTE, hauteurVignette, null);

		contexteGraphique.setColor(
			index == indexActif ? Theme.ACCENT : Theme.BORDER);
		contexteGraphique.drawRect(
			positionX, positionVignetteY,
			LARGEUR_VIGNETTE - 1, hauteurVignette - 1);
	}

	private void dessinerDamier(
		Graphics2D contexteGraphique,
		int origineX,
		int origineY,
		int largeur,
		int hauteur)
	{
		for (int y = 0; y < hauteur; y += TAILLE_CASE_DAMIER)
		{
			for (int x = 0; x < largeur; x += TAILLE_CASE_DAMIER)
			{
				boolean caseClaire = ((x / TAILLE_CASE_DAMIER)
					+ (y / TAILLE_CASE_DAMIER)) % 2 == 0;
				contexteGraphique.setColor(caseClaire
					? Theme.EDITOR_BG
					: Theme.PANEL_ALT);
				contexteGraphique.fillRect(
					origineX + x, origineY + y,
					Math.min(TAILLE_CASE_DAMIER, largeur - x),
					Math.min(TAILLE_CASE_DAMIER, hauteur - y));
			}
		}
	}
}
