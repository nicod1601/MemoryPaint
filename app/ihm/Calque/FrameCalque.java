package app.ihm.Calque;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import app.Controleur;
import app.ihm.FrameAccueil;
import ihm.style.Theme;

/** Fenêtre principale de peinture, organisée autour du dessin et des calques. */
public class FrameCalque extends JFrame
{
	private static final long serialVersionUID = 1L;

	private static final int LARGEUR_APERCU = 190;
	private static final int LARGEUR_OUTILS = 320;

	private final FrameAccueil frame;
	private final Controleur   ctrl;

	private PanelApercuCalques panelApercu;
	private PanelDessin        panelDessin;
	private PanelOutils        panelOutils;

	/** Construit les panneaux de dessin, d'aperçu et de réglages. */
	public FrameCalque(Controleur ctrl, FrameAccueil frame)
	{
		this.frame = frame;
		this.ctrl  = ctrl;

		this.setTitle("Peinture - Gestion des calques");
		Image icon = Toolkit.getDefaultToolkit().getImage("./images/logo/icone.png");
        this.setIconImage(icon);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout(8, 0));
		this.getContentPane().setBackground(Theme.BACKGROUND);
		this.setMinimumSize(new Dimension(900, 600));
		this.setSize(1280, 760);
		this.setLocationRelativeTo(frame);

		// Crée les trois zones qui composent l'éditeur de peinture.
		this.panelApercu = new PanelApercuCalques(this.ctrl);
		this.panelDessin = new PanelDessin(this.ctrl, this.panelApercu);
		this.panelOutils = new PanelOutils(this.ctrl);

		this.panelOutils.setPreferredSize(new Dimension(LARGEUR_OUTILS, 0));

		// Place les aperçus et les outils autour de la zone de dessin.
		this.add(this.creerZoneApercu(), BorderLayout.WEST);
		this.add(this.creerZoneDessin(), BorderLayout.CENTER);
		this.add(this.panelOutils,       BorderLayout.EAST);

		// Réaffiche l'accueil lorsque la fenêtre de peinture est fermée.
		this.addWindowListener(new WindowAdapter()
		{
			public void windowClosed(WindowEvent e)
			{
				FrameCalque.this.frame.setVisible(true);
			}
		});
	}

	/** Crée la colonne de vignettes défilante des calques. */
	private JScrollPane creerZoneApercu()
	{
		JScrollPane defilement = new JScrollPane(this.panelApercu);

		defilement.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
		defilement.setBackground(Theme.PANEL);
		defilement.getViewport().setBackground(Theme.PANEL);
		defilement.setPreferredSize(new Dimension(LARGEUR_APERCU, 0));
		defilement.getVerticalScrollBar().setUnitIncrement(16);

		return defilement;
	}

	/**
	 * Centre le dessin dans l'espace disponible en préservant ses proportions
	 * et sans l'agrandir au-delà de sa taille d'origine.
	 */
	private JPanel creerZoneDessin()
	{
		JPanel centre = new JPanel(null)
		{
			private static final long serialVersionUID = 1L;

			@Override
			public void doLayout()
			{
				int largeurDessin = FrameCalque.this.ctrl.obtenirLargeurPeinture();
				int hauteurDessin = FrameCalque.this.ctrl.obtenirHauteurPeinture();

				double echelle = Math.min(1.0, Math.min((double) this.getWidth()  / largeurDessin,
				                                        (double) this.getHeight() / hauteurDessin));

				int largeur = Math.max(1, (int) (largeurDessin * echelle));
				int hauteur = Math.max(1, (int) (hauteurDessin * echelle));

				FrameCalque.this.panelDessin.setBounds((this.getWidth()  - largeur) / 2,
				                                       (this.getHeight() - hauteur) / 2,
				                                       largeur, hauteur);
			}
		};

		centre.setBackground(Theme.BACKGROUND);
		centre.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
		centre.add(this.panelDessin);

		return centre;
	}
}