package app.ihm.Calque;

import app.Controleur;
import app.ihm.FrameAccueil;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import ihm.style.Theme;

public class FrameCalque extends JFrame
{
	private final FrameAccueil frameAccueil;
	private final Controleur controleur;
	private JPanel panneauCalques;
	private ButtonGroup groupeCalques;
	private PanelDessin panneauDessin;

	public FrameCalque(Controleur controleur, FrameAccueil frameAccueil)
	{
		this.frameAccueil = frameAccueil;
		this.controleur = controleur;
		this.setTitle("Test de peinture - partie 2");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout(12, 12));
		this.getContentPane().setBackground(Theme.BACKGROUND);
		this.setMinimumSize(new Dimension(900, 600));

		panneauDessin = new PanelDessin(controleur);
		this.add(panneauDessin, BorderLayout.CENTER);

		JPanel panneauDroit = new JPanel(new BorderLayout(8, 12));
		panneauDroit.setBackground(Theme.BACKGROUND);
		panneauDroit.setPreferredSize(new Dimension(300, 0));
		panneauDroit.add(new PanelOutils(controleur, panneauDessin::repaint), BorderLayout.NORTH);
		panneauDroit.add(creerPanelCalques(panneauDessin), BorderLayout.CENTER);

		javax.swing.JScrollPane defilementApercu = new javax.swing.JScrollPane(
			new PanelApercuCalques(controleur));
		defilementApercu.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
		defilementApercu.setBackground(Theme.PANEL);
		defilementApercu.getViewport().setBackground(Theme.PANEL);
		defilementApercu.setPreferredSize(new Dimension(190, 0));
		defilementApercu.getVerticalScrollBar().setUnitIncrement(16);

		JPanel zoneEst = new JPanel(new BorderLayout(8, 0));
		zoneEst.setBackground(Theme.BACKGROUND);
		zoneEst.add(defilementApercu, BorderLayout.WEST);
		zoneEst.add(panneauDroit, BorderLayout.CENTER);
		this.add(zoneEst, BorderLayout.EAST);

		this.setSize(1280, 760);
		this.setLocationRelativeTo(frameAccueil);
		this.addWindowListener(new WindowAdapter()
		{
			@Override
			public void windowClosed(WindowEvent e)
			{
				if (FrameCalque.this.frameAccueil != null)
				{
					FrameCalque.this.frameAccueil.setVisible(true);
				}
			}
		});
	}

	private JPanel creerPanelCalques(PanelDessin panneauDessin)
	{
		JPanel panneau = new JPanel(new BorderLayout(8, 8));
		panneau.setBackground(Theme.PANEL);
		javax.swing.border.TitledBorder bordure = BorderFactory.createTitledBorder(
			BorderFactory.createLineBorder(Theme.BORDER), "Calque actif");
		bordure.setTitleColor(Theme.TEXT);
		panneau.setBorder(bordure);

		panneauCalques = new JPanel(new java.awt.GridLayout(0, 1, 0, 8));
		panneauCalques.setBackground(Theme.PANEL);
		groupeCalques = new ButtonGroup();
		actualiserListeCalques();
		panneau.add(panneauCalques, BorderLayout.NORTH);

		JPanel actions = new JPanel(new java.awt.GridLayout(1, 2, 4, 4));
		actions.setBackground(Theme.PANEL);
		JButton ajouter = new JButton("Ajouter");
		ajouter.setBackground(Theme.SUCCESS);
		ajouter.setForeground(java.awt.Color.WHITE);
		ajouter.addActionListener(evenement -> {
			controleur.ajouterCalquePeinture();
			actualiserListeCalques();
		});
		JButton supprimer = new JButton("Supprimer");
		supprimer.setBackground(Theme.DANGER);
		supprimer.setForeground(java.awt.Color.WHITE);
		supprimer.addActionListener(evenement -> {
			int index = obtenirIndexCalqueSelectionne();
			try
			{
				controleur.supprimerCalquePeinture(index);
				actualiserListeCalques();
			}
			catch (IllegalStateException e)
			{
				javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
			}
		});
		actions.add(ajouter);
		actions.add(supprimer);
		panneau.add(actions, BorderLayout.SOUTH);
		return panneau;
	}

	private void actualiserListeCalques()
	{
		panneauCalques.removeAll();
		groupeCalques = new ButtonGroup();
		int actif = trouverIndexCalqueActif();
		for (int i = 0; i < controleur.obtenirNombreCalques(); i++)
		{
			final int indexCalque = i;
			JPanel ligne = new JPanel(new java.awt.BorderLayout(4, 0));
			ligne.setBackground(Theme.PANEL);

			javax.swing.JCheckBox visible = new javax.swing.JCheckBox(
				"", controleur.estCalqueVisible(i));
			visible.setOpaque(false);
			visible.setForeground(Theme.TEXT);
			visible.setToolTipText("Afficher / masquer le calque");
			visible.addActionListener(evenement -> {
				controleur.definirCalqueVisible(indexCalque, visible.isSelected());
				panneauDessin.repaint();
			});
			ligne.add(visible, BorderLayout.WEST);

			JRadioButton boutonCalque = new JRadioButton("Calque " + (i + 1), i == actif);
			boutonCalque.setOpaque(false);
			boutonCalque.setForeground(Theme.TEXT);
			boutonCalque.addActionListener(evenement -> {
				controleur.definirCalquePeinture(indexCalque);
				panneauDessin.repaint();
			});
			groupeCalques.add(boutonCalque);
			ligne.add(boutonCalque, BorderLayout.CENTER);

			JPanel fleches = new JPanel(new java.awt.GridLayout(1, 2, 2, 0));
			fleches.setBackground(Theme.PANEL);
			JButton gauche = new JButton("\u25B2");
			gauche.setBackground(Theme.PANEL_ALT);
			gauche.setForeground(Theme.ACCENT);
			gauche.setMargin(new java.awt.Insets(0, 4, 0, 4));
			gauche.setEnabled(i > 0);
			gauche.addActionListener(evenement -> deplacerCalque(indexCalque, -1));
			JButton droite = new JButton("\u25BC");
			droite.setBackground(Theme.PANEL_ALT);
			droite.setForeground(Theme.ACCENT);
			droite.setMargin(new java.awt.Insets(0, 4, 0, 4));
			droite.setEnabled(i < controleur.obtenirNombreCalques() - 1);
			droite.addActionListener(evenement -> deplacerCalque(indexCalque, 1));
			fleches.add(gauche);
			fleches.add(droite);
			ligne.add(fleches, BorderLayout.EAST);

			panneauCalques.add(ligne);
		}
		panneauCalques.revalidate();
		panneauCalques.repaint();
		panneauDessin.repaint();
	}

	private int obtenirIndexCalqueSelectionne()
	{
		java.util.Enumeration<javax.swing.AbstractButton> boutons = groupeCalques.getElements();
		int index = 0;
		while (boutons.hasMoreElements())
		{
			if (boutons.nextElement().isSelected())
			{
				return index;
			}
			index++;
		}
		return 0;
	}

	private int trouverIndexCalqueActif()
	{
		return controleur.obtenirIndexCalqueActif();
	}

	private void deplacerCalque(int index, int decalage)
	{
		int destination = index + decalage;
		if (destination < 0 || destination >= controleur.obtenirNombreCalques())
		{
			return;
		}
		boolean actifDeplace = index == trouverIndexCalqueActif();
		controleur.changerOrdreCalquePeinture(index, destination);
		if (actifDeplace)
		{
			controleur.definirCalquePeinture(destination);
		}
		actualiserListeCalques();
	}
}

