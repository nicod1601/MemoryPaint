package app.ihm.Calque;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.TitledBorder;
import app.Controleur;
import ihm.style.Theme;

/** Colonne de vignettes : un aperçu par calque, le calque actif est encadré en bleu. */
public class PanelApercuCalques extends JPanel
{
	private static final long serialVersionUID = 1L;

	private static final int LARGEUR_VIGNETTE   = 130;
	private static final int HAUTEUR_TITRE      = 16;   // ligne "Calque n (actif)" au-dessus de la vignette
	private static final int ESPACE             = 8;
	private static final int MARGE_GAUCHE       = 12;
	private static final int DEPART_Y           = 22;   // sous le titre de la bordure
	private static final int MARGE_BAS          = 40;
	private static final int TAILLE_CASE_DAMIER = 8;
	private static final int DELAI_RAFRAICHIR   = 300;  // en millisecondes

	private final Controleur ctrl;
	private final Timer      minuteur;

	public PanelApercuCalques(Controleur controleur)
	{
		this.ctrl = controleur;

		TitledBorder bordure = BorderFactory.createTitledBorder(
							   BorderFactory.createLineBorder(Theme.BORDER), "Aperçu des calques");
		bordure.setTitleColor(Theme.TEXT);
		this.setBorder(bordure);
		this.setBackground(Theme.PANEL);
		this.setForeground(Theme.TEXT);

		this.minuteur = new Timer(DELAI_RAFRAICHIR, e -> this.actualiserApercu());

		this.actualiserTaille();   // sinon la colonne reste vide jusqu'au premier tic
	}

	/** Le rafraîchissement ne tourne que tant que le panneau est affiché. */
	@Override
	public void addNotify()
	{
		super.addNotify();
		this.minuteur.start();
	}

	@Override
	public void removeNotify()
	{
		this.minuteur.stop();
		super.removeNotify();
	}

	private void actualiserApercu()
	{
		this.actualiserTaille();
		this.repaint();
	}

	/** La vignette garde les proportions du dessin. */
	private int obtenirHauteurVignette()
	{
		return Math.max(1, LARGEUR_VIGNETTE * this.ctrl.obtenirHauteurPeinture()
						                    / this.ctrl.obtenirLargeurPeinture());
	}

	private int obtenirHauteurCellule()
	{
		return HAUTEUR_TITRE + this.obtenirHauteurVignette() + ESPACE;
	}

	/** Ajuste la hauteur à la liste des calques (c'est ce qui fait apparaître l'ascenseur). */
	private void actualiserTaille()
	{
		Dimension taille = new Dimension(
			LARGEUR_VIGNETTE + 2 * ESPACE + 20,
			this.ctrl.obtenirNombreCalques() * this.obtenirHauteurCellule() + MARGE_BAS);

		if (!taille.equals(this.getPreferredSize()))
		{
			this.setPreferredSize(taille);
			this.revalidate();
		}
	}

	/*---------------------------*/
	/*          Dessin           */
	/*---------------------------*/

	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D) g.create();
		try
		{
			g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
			                    RenderingHints.VALUE_INTERPOLATION_BILINEAR);
			this.dessinerCalques(g2);
		}
		finally
		{
			g2.dispose();
		}
	}

	private void dessinerCalques(Graphics2D g2)
	{
		int indexActif = this.ctrl.obtenirIndexCalqueActif();
		int y          = DEPART_Y;

		for (int index = 0; index < this.ctrl.obtenirNombreCalques(); index++)
		{
			this.dessinerCalque(g2, index, index == indexActif, y);
			y += this.obtenirHauteurCellule();
		}
	}

	/** Une cellule : titre, puis vignette (damier + calque) encadrée. */
	private void dessinerCalque(Graphics2D g2, int index, boolean actif, int y)
	{
		int hauteurVignette = this.obtenirHauteurVignette();
		int yVignette       = y + HAUTEUR_TITRE;

		// Titre
		String titre = "Calque " + (index + 1) + (actif ? " (actif)" : "");
		if (!this.ctrl.estCalqueVisible(index)) { titre += " - masqué"; }

		g2.setColor(Theme.TEXT);
		g2.drawString(titre, MARGE_GAUCHE, y + 12);

		// Vignette
		this.dessinerDamier(g2, MARGE_GAUCHE, yVignette, LARGEUR_VIGNETTE, hauteurVignette);

		BufferedImage image = this.ctrl.obtenirImageCalque(index);
		g2.drawImage(image, MARGE_GAUCHE, yVignette, LARGEUR_VIGNETTE, hauteurVignette, null);

		// Cadre : bleu pour le calque actif
		g2.setColor(actif ? Theme.ACCENT : Theme.BORDER);
		g2.drawRect(MARGE_GAUCHE, yVignette, LARGEUR_VIGNETTE - 1, hauteurVignette - 1);
	}

	/** Fond à carreaux : montre les zones transparentes du calque. */
	private void dessinerDamier(Graphics2D g2, int origineX, int origineY, int largeur, int hauteur)
	{
		for (int y = 0; y < hauteur; y += TAILLE_CASE_DAMIER)
		{
			for (int x = 0; x < largeur; x += TAILLE_CASE_DAMIER)
			{
				boolean caseClaire = ((x / TAILLE_CASE_DAMIER) + (y / TAILLE_CASE_DAMIER)) % 2 == 0;

				g2.setColor(caseClaire ? Theme.EDITOR_BG : Theme.PANEL_ALT);
				g2.fillRect(origineX + x, origineY + y,
				            Math.min(TAILLE_CASE_DAMIER, largeur - x),
				            Math.min(TAILLE_CASE_DAMIER, hauteur - y));
			}
		}
	}
}