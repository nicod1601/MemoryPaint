package app.ihm.Calque;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import app.Controleur;

public class PanelDessin extends JPanel
{
	private static final long serialVersionUID = 1L;
	private final Controleur controleur;
	private boolean actionSourisEnCours;

	public PanelDessin(Controleur controleur)
	{
		this.controleur = controleur;
		setBackground(Color.WHITE);
		setBorder(BorderFactory.createLineBorder(Color.GRAY));
		setPreferredSize(new Dimension(
			controleur.obtenirLargeurPeinture(),
			controleur.obtenirHauteurPeinture()));

		MouseAdapter ecouteurSouris = new MouseAdapter()
		{
			@Override
			public void mousePressed(MouseEvent evenement)
			{
				if (SwingUtilities.isLeftMouseButton(evenement))
				{
					Point point = convertirCoordonnees(evenement);
					controleur.commencerActionPeinture(point.x, point.y);
					actionSourisEnCours = true;
					repaint();
				}
			}

			@Override
			public void mouseDragged(MouseEvent evenement)
			{
				if (actionSourisEnCours)
				{
					Point point = convertirCoordonnees(evenement);
					controleur.continuerActionPeinture(point.x, point.y);
					repaint();
				}
			}

			@Override
			public void mouseReleased(MouseEvent evenement)
			{
				if (actionSourisEnCours && SwingUtilities.isLeftMouseButton(evenement))
				{
					Point point = convertirCoordonnees(evenement);
					controleur.terminerActionPeinture(point.x, point.y);
					actionSourisEnCours = false;
					repaint();
				}
			}
		};
		addMouseListener(ecouteurSouris);
		addMouseMotionListener(ecouteurSouris);
	}

	@Override
	protected void paintComponent(Graphics graphismes)
	{
		super.paintComponent(graphismes);
		Graphics2D contexteGraphique = (Graphics2D) graphismes.create();
		dessinerFondTransparent(contexteGraphique);

		double echelleX = (double) getWidth() / controleur.obtenirLargeurPeinture();
		double echelleY = (double) getHeight() / controleur.obtenirHauteurPeinture();
		contexteGraphique.scale(echelleX, echelleY);

		BufferedImage image = controleur.obtenirImageComplete();
		contexteGraphique.drawImage(image, 0, 0, null);
		dessinerSelection(contexteGraphique, controleur.obtenirZoneSelectionnee());
		contexteGraphique.dispose();
	}

	private void dessinerFondTransparent(Graphics2D contexteGraphique)
	{
		int tailleCase = 16;
		for (int y = 0; y < getHeight(); y += tailleCase)
		{
			for (int x = 0; x < getWidth(); x += tailleCase)
			{
				boolean caseClaire = ((x / tailleCase) + (y / tailleCase)) % 2 == 0;
				contexteGraphique.setColor(caseClaire
					? new Color(245, 245, 245)
					: new Color(220, 220, 220));
				contexteGraphique.fillRect(x, y, tailleCase, tailleCase);
			}
		}
	}

	private void dessinerSelection(Graphics2D contexteGraphique, Rectangle selection)
	{
		if (selection == null)
		{
			return;
		}

		contexteGraphique.setColor(new Color(0, 120, 255, 55));
		contexteGraphique.fillRect(
			selection.x, selection.y, selection.width, selection.height);
		contexteGraphique.setColor(new Color(0, 90, 220));
		contexteGraphique.setStroke(new BasicStroke(
			1.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
			10.0f, new float[] {5.0f, 4.0f}, 0.0f));
		contexteGraphique.drawRect(
			selection.x, selection.y,
			Math.max(0, selection.width - 1), Math.max(0, selection.height - 1));
	}

	private Point convertirCoordonnees(MouseEvent evenement)
	{
		int largeur = controleur.obtenirLargeurPeinture();
		int hauteur = controleur.obtenirHauteurPeinture();
		int x = (int) (evenement.getX() * (double) largeur / getWidth());
		int y = (int) (evenement.getY() * (double) hauteur / getHeight());
		return new Point(
			Math.max(0, Math.min(x, largeur - 1)),
			Math.max(0, Math.min(y, hauteur - 1)));
	}
}
