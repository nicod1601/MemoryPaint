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

public class PanelDessin extends JPanel
{
	private static final long serialVersionUID = 1L;
	private static final int TAILLE_CASE_DAMIER = 16;

	private final Controleur controleur;
	private final PanelApercuCalques panelApercu;
	private boolean actionSourisEnCours;

	public PanelDessin(Controleur controleur, PanelApercuCalques panelApercu)
	{
		this.controleur = controleur;
		this.panelApercu = panelApercu;
		this.configurerApparence();
		this.ajouterEcouteursSouris();
	}

	private void configurerApparence()
	{
		this.setBackground(Theme.EDITOR_BG);
		this.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
		this.setPreferredSize(new Dimension(
			this.controleur.obtenirLargeurPeinture(),
			this.controleur.obtenirHauteurPeinture()));
	}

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
