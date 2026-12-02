package app.ihm.Calque;

import app.Controleur;
import app.ihm.FrameAccueil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import ihm.style.Theme;

public class FrameCalque extends JFrame
{
	private static final long serialVersionUID = 1L;

	private final FrameAccueil frame;
	private final Controleur ctrl;
	
	
	/*private ButtonGroup groupeCalques;


	private PanelApercuCalques panelApercuCalques;
	private PanelOutils panelOutils;
	private PanelDessin panelDessin;
	private final JPanel listePanelCalques;
	private final PanelDessin panneauDessin;*/

	private PanelOutils panelOutils;

	public FrameCalque(Controleur ctrl, FrameAccueil frame)
	{


		this.frame = frame;
		this.ctrl = ctrl;
		this.setTitle("Peinture - Gestion des calques");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new GridLayout(1, 3, 8, 0));
		this.getContentPane().setBackground(Theme.BACKGROUND);
		this.setLocationRelativeTo(frame);
		this.setMinimumSize(new Dimension(900, 600));
		this.setSize(1280, 760);


		
		//this.panelDessin = new PanelDessin(ctrl);
		//this.listePanelCalques = new JPanel(new GridLayout(1, 1, 0, 8));

		this.panelOutils = new PanelOutils(ctrl);

		

		//this.add(this.panelDessin, BorderLayout.CENTER);
		//this.add(this.listePanelCalques, BorderLayout.EAST);
		this.add(new JPanel());
		this.add(new JPanel());
		this.add(this.panelOutils);

		
		
		//this.ajouterEcouteurFermeture();
	}

	/*private JPanel creerZoneOutils()
	{
		JPanel panneauDroit = new JPanel(new BorderLayout(8, 12));
		panneauDroit.setBackground(Theme.BACKGROUND);
		panneauDroit.setPreferredSize(new Dimension(300, 0));
		panneauDroit.add(
			new PanelOutils(this.ctrl, this.panelDessin::repaint),
			BorderLayout.NORTH);
		panneauDroit.add(this.creerPanelCalques(), BorderLayout.CENTER);

		JScrollPane defilementApercu = new JScrollPane(
			new PanelApercuCalques(this.ctrl));
		defilementApercu.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
		defilementApercu.setBackground(Theme.PANEL);
		defilementApercu.getViewport().setBackground(Theme.PANEL);
		defilementApercu.setPreferredSize(new Dimension(190, 0));
		defilementApercu.getVerticalScrollBar().setUnitIncrement(16);

		JPanel zoneEst = new JPanel(new BorderLayout(8, 0));
		zoneEst.setBackground(Theme.BACKGROUND);
		zoneEst.add(defilementApercu, BorderLayout.WEST);
		zoneEst.add(panneauDroit, BorderLayout.CENTER);
		return zoneEst;
	}

	private JPanel creerPanelCalques()
	{
		JPanel panneau = new JPanel(new BorderLayout(8, 8));
		panneau.setBackground(Theme.PANEL);

		javax.swing.border.TitledBorder bordure = BorderFactory.createTitledBorder(
			BorderFactory.createLineBorder(Theme.BORDER), "Calque actif");
		bordure.setTitleColor(Theme.TEXT);
		panneau.setBorder(bordure);

		this.listePanelCalques.setBackground(Theme.PANEL);
		this.actualiserListeCalques();
		panneau.add(this.listePanelCalques, BorderLayout.NORTH);
		panneau.add(this.creerPanneauActions(), BorderLayout.SOUTH);
		return panneau;
	}

	private JPanel creerPanneauActions()
	{
		JPanel actions = new JPanel(new GridLayout(1, 2, 4, 4));
		actions.setBackground(Theme.PANEL);

		JButton ajouter = new JButton("Ajouter");
		ajouter.setBackground(Theme.SUCCESS);
		ajouter.setForeground(Color.WHITE);
		ajouter.addActionListener(event -> this.ajouterCalque());

		JButton supprimer = new JButton("Supprimer");
		supprimer.setBackground(Theme.DANGER);
		supprimer.setForeground(Color.WHITE);
		supprimer.addActionListener(event -> this.supprimerCalque());

		actions.add(ajouter);
		actions.add(supprimer);
		return actions;
	}

	private void ajouterCalque()
	{
		this.controleur.ajouterCalquePeinture();
		this.actualiserListeCalques();
	}

	private void supprimerCalque()
	{
		try
		{
			this.controleur.supprimerCalquePeinture(
				this.obtenirIndexCalqueSelectionne());
			this.actualiserListeCalques();
		}
		catch (IllegalStateException exception)
		{
			JOptionPane.showMessageDialog(this, exception.getMessage());
		}
	}

	private void actualiserListeCalques()
	{
		this.listePanelCalques.removeAll();
		this.groupeCalques = new ButtonGroup();

		int indexActif = this.controleur.obtenirIndexCalqueActif();
		for (int index = 0;
			index < this.controleur.obtenirNombreCalques();
			index++)
		{
			this.listePanelCalques.add(this.creerLigneCalque(index, indexActif));
		}

		this.listePanelCalques.revalidate();
		this.listePanelCalques.repaint();
		this.panneauDessin.repaint();
	}

	private JPanel creerLigneCalque(int index, int indexActif)
	{
		JPanel ligne = new JPanel(new BorderLayout(4, 0));
		ligne.setBackground(Theme.PANEL);

		JCheckBox visible = new JCheckBox(
			"", this.controleur.estCalqueVisible(index));
		visible.setOpaque(false);
		visible.setForeground(Theme.TEXT);
		visible.setToolTipText("Afficher / masquer le calque");
		visible.addActionListener(event -> {
			this.controleur.definirCalqueVisible(index, visible.isSelected());
			this.panneauDessin.repaint();
		});
		ligne.add(visible, BorderLayout.WEST);

		JRadioButton boutonCalque = new JRadioButton(
			"Calque " + (index + 1), index == indexActif);
		boutonCalque.setOpaque(false);
		boutonCalque.setForeground(Theme.TEXT);
		boutonCalque.addActionListener(event -> {
			this.controleur.definirCalquePeinture(index);
			this.panneauDessin.repaint();
		});
		this.groupeCalques.add(boutonCalque);
		ligne.add(boutonCalque, BorderLayout.CENTER);

		JPanel fleches = new JPanel(new GridLayout(1, 2, 2, 0));
		fleches.setBackground(Theme.PANEL);
		fleches.add(this.creerBoutonDeplacement(
			"\u25B2", index, -1, index > 0));
		fleches.add(this.creerBoutonDeplacement(
			"\u25BC", index, 1,
			index < this.controleur.obtenirNombreCalques() - 1));
		ligne.add(fleches, BorderLayout.EAST);

		return ligne;
	}

	private JButton creerBoutonDeplacement(
		String symbole, int index, int decalage, boolean actif)
	{
		JButton bouton = new JButton(symbole);
		bouton.setBackground(Theme.PANEL_ALT);
		bouton.setForeground(Theme.ACCENT);
		bouton.setMargin(new Insets(0, 4, 0, 4));
		bouton.setEnabled(actif);
		bouton.addActionListener(
			event -> this.deplacerCalque(index, decalage));
		return bouton;
	}

	private int obtenirIndexCalqueSelectionne()
	{
		java.util.Enumeration<javax.swing.AbstractButton> boutons =
			this.groupeCalques.getElements();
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

	private void deplacerCalque(int index, int decalage)
	{
		int destination = index + decalage;
		if (destination < 0
			|| destination >= this.controleur.obtenirNombreCalques())
		{
			return;
		}

		boolean actifDeplace = index
			== this.controleur.obtenirIndexCalqueActif();
		this.controleur.changerOrdreCalquePeinture(index, destination);
		if (actifDeplace)
		{
			this.controleur.definirCalquePeinture(destination);
		}
		this.actualiserListeCalques();
	}

	private void ajouterEcouteurFermeture()
	{
		this.addWindowListener(new WindowAdapter()
		{
			@Override
			public void windowClosed(WindowEvent evenement)
			{
				if (FrameCalque.this.frameAccueil != null)
				{
					FrameCalque.this.frameAccueil.setVisible(true);
				}
			}
		});
	}*/
}
