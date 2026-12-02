package app.ihm.Calque;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import app.Controleur;
import ihm.style.Theme;

/** Zone interactive qui affiche le canevas et relaie les gestes de peinture. */
public class PanelDessin extends JPanel
{
	private static final long serialVersionUID = 1L;
	private static final int TAILLE_CASE_DAMIER = 16;

	private final Controleur controleur;
	private final PanelApercuCalques panelApercu;
	private boolean actionSourisEnCours;

	/** Initialise le dessin et relie les événements souris au contrôleur. */
	public PanelDessin(Controleur controleur, PanelApercuCalques panelApercu)
	{
		this.controleur = controleur;
		this.panelApercu = panelApercu;
		this.configurerApparence();
		this.ajouterEcouteursSouris();
	}

	/** Définit le fond et la taille de référence du canevas. */
	private void configurerApparence()
	{
		this.setBackground(Theme.EDITOR_BG);
		this.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
		this.setPreferredSize(new Dimension(
			this.controleur.obtenirLargeurPeinture(),
			this.controleur.obtenirHauteurPeinture()));
	}

	/** Relie les événements de souris au cycle d'une action de dessin. */
	private void ajouterEcouteursSouris()
	{
		MouseAdapter ecouteurSouris = new MouseAdapter()
		{
			@Override
			public void mousePressed(MouseEvent evenement)
			{
				commencerAction(evenement);
			}

			@Override
			public void mouseDragged(MouseEvent evenement)
			{
				continuerAction(evenement);
			}

			@Override
			public void mouseReleased(MouseEvent evenement)
			{
				terminerAction(evenement);
			}
		};

		this.addMouseListener(ecouteurSouris);
		this.addMouseMotionListener(ecouteurSouris);
	}

	/** Démarre une action uniquement avec le bouton gauche de la souris. */
	private void commencerAction(MouseEvent evenement)
	{
		if (!SwingUtilities.isLeftMouseButton(evenement))
		{
			return;
		}

		Point point = this.convertirCoordonnees(evenement);
		this.controleur.commencerActionPeinture(point.x, point.y);
		this.actionSourisEnCours = true;
		this.repaint();
		this.panelApercu.actualiser();
	}

	/** Transmet au modèle les nouvelles coordonnées pendant le glissement. */
	private void continuerAction(MouseEvent evenement)
	{
		if (!this.actionSourisEnCours)
		{
			return;
		}

		Point point = this.convertirCoordonnees(evenement);
		this.controleur.continuerActionPeinture(point.x, point.y);
		this.repaint();
		this.panelApercu.actualiser();
	}

	/** Termine l'action en cours et rafraîchit le canevas et les vignettes. */
	private void terminerAction(MouseEvent evenement)
	{
		if (!this.actionSourisEnCours || !SwingUtilities.isLeftMouseButton(evenement))
		{
			return;
		}

		Point point = this.convertirCoordonnees(evenement);
		this.controleur.terminerActionPeinture(point.x, point.y);
		this.actionSourisEnCours = false;
		this.repaint();
		this.panelApercu.actualiser();
	}

	@Override
	/** Redessine le damier, l'image fusionnée, la sélection et la forme prévisualisée. */
	protected void paintComponent(Graphics graphismes)
	{
		super.paintComponent(graphismes);
		Graphics2D contexteGraphique = (Graphics2D) graphismes.create();
		try
		{
			this.dessinerFondTransparent(contexteGraphique);
			this.dessinerImageEtSelection(contexteGraphique);
		}
		finally
		{
			contexteGraphique.dispose();
		}
	}

	/** Met à l'échelle l'image du modèle et superpose les aides de dessin. */
	private void dessinerImageEtSelection(Graphics2D contexteGraphique)
	{
		double echelleX = (double) this.getWidth()
			/ this.controleur.obtenirLargeurPeinture();
		double echelleY = (double) this.getHeight()
			/ this.controleur.obtenirHauteurPeinture();
		contexteGraphique.scale(echelleX, echelleY);

		BufferedImage image = this.controleur.obtenirImageComplete();
		contexteGraphique.drawImage(image, 0, 0, null);
		this.dessinerSelection(
			contexteGraphique, this.controleur.obtenirZoneSelectionnee());
		this.dessinerApercuForme(
			contexteGraphique, this.controleur.obtenirApercuForme());
	}

	/** Dessine le damier qui rend visibles les zones transparentes. */
	private void dessinerFondTransparent(Graphics2D contexteGraphique)
	{
		for (int y = 0; y < this.getHeight(); y += TAILLE_CASE_DAMIER)
		{
			for (int x = 0; x < this.getWidth(); x += TAILLE_CASE_DAMIER)
			{
				boolean caseClaire = ((x / TAILLE_CASE_DAMIER)
					+ (y / TAILLE_CASE_DAMIER)) % 2 == 0;
				contexteGraphique.setColor(caseClaire
					? Theme.EDITOR_BG
					: Theme.PANEL_ALT);
				contexteGraphique.fillRect(
					x, y, TAILLE_CASE_DAMIER, TAILLE_CASE_DAMIER);
			}
		}
	}

	/** Affiche la zone sélectionnée avec un remplissage et un contour pointillé. */
	private void dessinerSelection(Graphics2D contexteGraphique, Rectangle selection)
	{
		if (selection == null)
		{
			return;
		}

		contexteGraphique.setColor(Theme.SELECT_BG);
		contexteGraphique.fillRect(
			selection.x, selection.y, selection.width, selection.height);
		contexteGraphique.setColor(Theme.ACCENT);
		contexteGraphique.setStroke(new BasicStroke(
			1.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
			10.0f, new float[] {5.0f, 4.0f}, 0.0f));
		contexteGraphique.drawRect(
			selection.x, selection.y,
			Math.max(0, selection.width - 1), Math.max(0, selection.height - 1));
	}

	/** Dessine la prévisualisation pointillée d'une flèche ou d'un rectangle. */
	private void dessinerApercuForme(
		Graphics2D contexteGraphique, Shape forme)
	{
		if (forme == null)
		{
			return;
		}

		contexteGraphique.setColor(Theme.ACCENT);
		contexteGraphique.setStroke(new BasicStroke(
			1.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
			10.0f, new float[] {5.0f, 4.0f}, 0.0f));
		contexteGraphique.draw(forme);
	}

	/** Convertit un point d'écran en coordonnées bornées du canevas métier. */
	private Point convertirCoordonnees(MouseEvent evenement)
	{
		int largeur = this.controleur.obtenirLargeurPeinture();
		int hauteur = this.controleur.obtenirHauteurPeinture();
		int x = (int) (evenement.getX() * (double) largeur / this.getWidth());
		int y = (int) (evenement.getY() * (double) hauteur / this.getHeight());

		return new Point(
			Math.max(0, Math.min(x, largeur - 1)),
			Math.max(0, Math.min(y, hauteur - 1)));
	}
}
