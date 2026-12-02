package app.ihm.Calque;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;                             // MODIF : ajouté
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;                        // MODIF : ajouté
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;                     // MODIF : ajouté
import app.Controleur;
import ihm.style.Theme;
import javax.swing.border.TitledBorder;

public class PanelOutils extends JPanel
{
	private static final long serialVersionUID = 1L;

	private final Controleur ctrl;

	private JButton btnChoixColor;
	private JSpinner taillePinceau;
	private JComboBox<String> listeOutils;

	private JPanel panelListeCalques;                  // MODIF : contient les lignes de calques
	private ButtonGroup groupeCalques;                 // MODIF : un seul rond coché à la fois

	private JButton btnAjouterCalque;
	private JButton btnSupprimerCalque;

	public PanelOutils(Controleur controleur)
	{
		this.ctrl = controleur;

		this.setLayout(new BorderLayout(0, 8));
		this.setBackground(Theme.PANEL);

		TitledBorder bordure = BorderFactory.createTitledBorder(
							   BorderFactory.createLineBorder(Theme.BORDER), "Outils");
		bordure.setTitleColor(Theme.TEXT);
		this.setBorder(bordure);

		///// Partie Nord
		JPanel panelFonction = new JPanel(new GridLayout(2, 1, 0, 8));

		//Panneau Outils 
		JPanel panneauReglages = new JPanel(new BorderLayout(8, 0));
		panneauReglages.setBackground(Theme.PANEL);

		this.btnChoixColor = new JButton("Choisir la couleur");
		this.btnChoixColor.setOpaque(true);
		this.btnChoixColor.setBackground(Theme.ACCENT);
		this.btnChoixColor.setForeground(Theme.TEXT);

		JLabel labelTaillePinceau = new JLabel("Taille :");
		labelTaillePinceau.setForeground(Theme.TEXT);

		this.taillePinceau = new JSpinner( new SpinnerNumberModel(1, 1, 100, 1));
		this.taillePinceau.setBackground(Theme.PANEL_ALT);
		this.taillePinceau.setForeground(Theme.TEXT);

		JPanel panelTaille = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
		panelTaille.setBackground(Theme.PANEL);
		panelTaille.add(labelTaillePinceau);
		panelTaille.add(this.taillePinceau);

		panneauReglages.add(this.btnChoixColor, BorderLayout.CENTER);
		panneauReglages.add(panelTaille,        BorderLayout.EAST);

		//Options Outils
		JPanel panelOptions = new JPanel(new BorderLayout());
		panelOptions.setBackground(Theme.PANEL);

		this.listeOutils = new JComboBox<>(new String[]
		{
			"Crayon", "Gomme", "Pot de peinture", "Sélection"
		});

		panelOptions.add(this.listeOutils, BorderLayout.CENTER);

		panelFonction.add(panneauReglages);
		panelFonction.add(panelOptions);


		/////Partie Calques actifs
		JPanel panelCalqueActif = new JPanel(new BorderLayout(8, 8));
		panelCalqueActif.setBorder(BorderFactory.createTitledBorder("Calque actif"));

		// MODIF : titre de la colonne des cases (même largeur que la colonne des cases)
		JLabel lblVue = new JLabel("Vue", SwingConstants.CENTER);
		lblVue.setPreferredSize(LigneCalque.COL_VUE);

		JPanel entete = new JPanel(new BorderLayout(8, 0));
		entete.setOpaque(false);
		entete.add(lblVue, BorderLayout.WEST);

		// MODIF : la liste des lignes de calques
		this.groupeCalques     = new ButtonGroup();
		this.panelListeCalques = new JPanel(new GridLayout(0, 1, 0, 4));
		this.panelListeCalques.setOpaque(false);

		for (int i = 1; i <= 3; i++) { this.ajouterLigneCalque("Calque " + i); }

		((LigneCalque) this.panelListeCalques.getComponent(0)).radActif.setSelected(true);
		this.majFleches();

		JPanel panelHaut = new JPanel(new BorderLayout(0, 4));
		panelHaut.setOpaque(false);
		panelHaut.add(entete,                BorderLayout.NORTH);
		panelHaut.add(this.panelListeCalques, BorderLayout.CENTER);

		JPanel panelAjSup = new JPanel(new GridLayout(1, 2, 8, 0));
		this.btnAjouterCalque = new JButton("Ajouter");
		this.btnSupprimerCalque = new JButton("Supprimer");
		panelAjSup.add(this.btnAjouterCalque);
		panelAjSup.add(this.btnSupprimerCalque);

		panelCalqueActif.add(panelHaut,  BorderLayout.NORTH);
		panelCalqueActif.add(panelAjSup, BorderLayout.SOUTH);

		this.add(panelFonction,    BorderLayout.NORTH);
		this.add(panelCalqueActif, BorderLayout.CENTER);
	}

	// MODIF : méthodes pour gérer les lignes de calques

	/** Crée une ligne de calque, la met dans le groupe de ronds et branche ses flèches. */
	private void ajouterLigneCalque(String nom)
	{
		LigneCalque ligne = new LigneCalque(nom);

		this.groupeCalques.add(ligne.radActif);
		this.panelListeCalques.add(ligne);

		ligne.btnHaut.addActionListener(e -> this.deplacerLigne(ligne, -1));
		ligne.btnBas .addActionListener(e -> this.deplacerLigne(ligne, +1));
	}

	/** Déplace une ligne d'un cran vers le haut (-1) ou le bas (+1). */
	private void deplacerLigne(LigneCalque ligne, int delta)
	{
		int index = this.panelListeCalques.getComponentZOrder(ligne);
		int cible = index + delta;

		if (cible < 0 || cible >= this.panelListeCalques.getComponentCount()) { return; }

		this.panelListeCalques.setComponentZOrder(ligne, cible);
		this.majFleches();
		this.panelListeCalques.revalidate();
		this.panelListeCalques.repaint();
		// TODO : réordonner aussi les calques côté métier (this.ctrl)
	}

	/** Grise ▲ sur la première ligne et ▼ sur la dernière. */
	private void majFleches()
	{
		int nb = this.panelListeCalques.getComponentCount();

		for (int i = 0; i < nb; i++)
		{
			LigneCalque ligne = (LigneCalque) this.panelListeCalques.getComponent(i);
			ligne.btnHaut.setEnabled(i > 0);
			ligne.btnBas .setEnabled(i < nb - 1);
		}
	}

	/** Une ligne : [case Vue] (o) nom  [▲][▼] */
	private static class LigneCalque extends JPanel
	{
		private static final long serialVersionUID = 1L;
		private static final Dimension COL_VUE = new Dimension(40, 26);

		private final JCheckBox    chkVisible;
		private final JRadioButton radActif;
		private final JButton      btnHaut;
		private final JButton      btnBas;

		LigneCalque(String nom)
		{
			this.setLayout(new BorderLayout(8, 0));
			this.setOpaque(false);

			this.chkVisible = new JCheckBox();
			this.chkVisible.setSelected(true);
			this.chkVisible.setOpaque(false);
			this.chkVisible.setHorizontalAlignment(SwingConstants.CENTER);
			this.chkVisible.setPreferredSize(COL_VUE);

			this.radActif = new JRadioButton(nom);
			this.radActif.setOpaque(false);

			this.btnHaut = new JButton("▲");
			this.btnBas  = new JButton("▼");

			JPanel fleches = new JPanel(new FlowLayout(FlowLayout.RIGHT, 2, 0));
			fleches.setOpaque(false);
			fleches.add(this.btnHaut);
			fleches.add(this.btnBas);

			this.add(this.chkVisible, BorderLayout.WEST);
			this.add(this.radActif,   BorderLayout.CENTER);
			this.add(fleches,         BorderLayout.EAST);
		}
	}
}