package app.ihm.Calque;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;                            
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import app.Controleur;
import app.metier.partie_2.Outil;
import ihm.style.Theme;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * Panneau de commandes de l'éditeur : outils de dessin, réglages et gestion
 * des calques.
 */
public class PanelOutils extends JPanel implements ActionListener, ChangeListener
{
	private static final long serialVersionUID = 1L;

	private final Controleur ctrl;

	private JButton btnChoixColor;
	private JSpinner taillePinceau;
	private JComboBox<String> listeOutils;

	private JPanel panelListeCalques;                  
	private ButtonGroup groupeCalques;                 

	private JButton btnAjouterCalque;
	private JButton btnSupprimerCalque;

	private JButton btnImporter;
	private JButton btnEnregistrerCalque;

	/**
	 * Construit les commandes et les relie au contrôleur de l'application.
	 */
	public PanelOutils(Controleur controleur)
	{
		this.ctrl = controleur;

		this.setLayout(new BorderLayout(0, 8));
		this.setBackground(Theme.PANEL);

		TitledBorder bordure = BorderFactory.createTitledBorder(
							   BorderFactory.createLineBorder(Theme.BORDER), "Outils");
		bordure.setTitleColor(Theme.TEXT);
		this.setBorder(bordure);

		// Réglages de peinture et choix de l'outil.
		JPanel panelFonction = new JPanel(new GridLayout(2, 1, 0, 8));

		JPanel panneauReglages = new JPanel(new BorderLayout(8, 0));
		panneauReglages.setBackground(Theme.PANEL); 

		this.btnChoixColor = new JButton("Choisir la couleur");
		this.btnChoixColor.setOpaque(true);
		this.afficherCouleur(new Color(this.ctrl.obtenirCouleurPeinture()));  

		JLabel labelTaillePinceau = new JLabel("Taille :");
		labelTaillePinceau.setForeground(Theme.TEXT);

		this.taillePinceau = new JSpinner(
			new SpinnerNumberModel(this.ctrl.obtenirTaillePinceau(), 1, 100, 1));
		this.taillePinceau.setBackground(Theme.PANEL_ALT);
		this.taillePinceau.setForeground(Theme.TEXT);

		JPanel panelTaille = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
		panelTaille.setBackground(Theme.PANEL);
		panelTaille.add(labelTaillePinceau);
		panelTaille.add(this.taillePinceau);

		panneauReglages.add(this.btnChoixColor, BorderLayout.CENTER);
		panneauReglages.add(panelTaille,        BorderLayout.EAST);

		// L'ordre de ces choix doit rester identique à celui de l'enum Outil.
		JPanel panelOptions = new JPanel(new GridLayout(2, 1, 0, 4));
		panelOptions.setBackground(Theme.PANEL);

		this.listeOutils = new JComboBox<>(new String[]
		{
			"Crayon", "Gomme", "Pot de peinture", "Sélection", "Flèche", "Rectangle"
		});

		this.btnImporter          = new JButton("Importer");
		this.btnEnregistrerCalque = new JButton("Enregistrer");

		JPanel panelActions = new JPanel(new GridLayout(1, 2, 8, 0));
		panelActions.setBackground(Theme.PANEL);
		panelActions.add(this.btnImporter);
		panelActions.add(this.btnEnregistrerCalque);

		panelOptions.add(this.listeOutils);
		panelOptions.add(panelActions);

		panelFonction.add(panneauReglages);
		panelFonction.add(panelOptions);


		// Liste et commandes des calques.
		JPanel panelCalqueActif = new JPanel(new BorderLayout(8, 8));
		panelCalqueActif.setBorder(BorderFactory.createTitledBorder("Calque actif"));

		JLabel lblVue = new JLabel("Vue", SwingConstants.CENTER);
		lblVue.setPreferredSize(LigneCalque.COL_VUE);

		JPanel entete = new JPanel(new BorderLayout(8, 0));
		entete.setOpaque(false);
		entete.add(lblVue, BorderLayout.WEST);

		this.groupeCalques     = new ButtonGroup();
		this.panelListeCalques = new JPanel(new GridLayout(0, 1, 0, 4));
		this.panelListeCalques.setOpaque(false);

		this.actualiserListeCalques();

		// Le conteneur conserve la hauteur naturelle de la liste dans le viewport,
		// ce qui permet au JScrollPane de faire défiler les calques excédentaires.
		JPanel conteneurListe = new JPanel(new BorderLayout());
		conteneurListe.setOpaque(false);
		conteneurListe.add(this.panelListeCalques, BorderLayout.NORTH);

		JScrollPane defilementCalques = new JScrollPane(conteneurListe);
		defilementCalques.setBorder(BorderFactory.createEmptyBorder());
		defilementCalques.setOpaque(false);
		defilementCalques.getViewport().setOpaque(false);
		defilementCalques.getVerticalScrollBar().setUnitIncrement(16);

		JPanel panelAjSup = new JPanel(new GridLayout(1, 2, 8, 0));
		this.btnAjouterCalque = new JButton("Ajouter");
		this.btnSupprimerCalque = new JButton("Supprimer");
		panelAjSup.add(this.btnAjouterCalque);
		panelAjSup.add(this.btnSupprimerCalque);

		panelCalqueActif.add(entete,           BorderLayout.NORTH);
		panelCalqueActif.add(defilementCalques, BorderLayout.CENTER);
		panelCalqueActif.add(panelAjSup,       BorderLayout.SOUTH);

		this.add(panelFonction,    BorderLayout.NORTH);
		this.add(panelCalqueActif, BorderLayout.CENTER);



		// Branche les commandes de l'interface à leurs gestionnaires.
		this.btnChoixColor       .addActionListener(this);
		this.btnImporter         .addActionListener(this);
		this.btnEnregistrerCalque.addActionListener(this);
		this.listeOutils         .addActionListener(this);
		this.btnAjouterCalque    .addActionListener(this);
		this.btnSupprimerCalque  .addActionListener(this);
		this.taillePinceau       .addChangeListener(this);

	}

	/**
	 * Distribue les actions des boutons, outils et commandes de calques.
	 */
	public void actionPerformed(ActionEvent event)
	{
		if (event.getSource() == this.btnChoixColor)        { this.choisirCouleur();    }
		if (event.getSource() == this.btnImporter)          { this.importerImage();     }
		if (event.getSource() == this.btnEnregistrerCalque) { this.enregistrerCalque(); }
		if (event.getSource() == this.listeOutils)          { this.changerOutil();      }

		if (event.getSource() == this.btnAjouterCalque)
		{
			this.ctrl.ajouterCalquePeinture();
			this.actualiserListeCalques();
		}

		if (event.getSource() == this.btnSupprimerCalque && this.ctrl.obtenirNombreCalques() > 1)
		{
			this.ctrl.supprimerCalquePeinture(this.ctrl.obtenirIndexCalqueActif());
			this.actualiserListeCalques();
		}

		// Les commandes d'une ligne sont traitées selon le calque correspondant.
		for (int i = 0; i < this.panelListeCalques.getComponentCount(); i++)
		{
			LigneCalque ligne = (LigneCalque) this.panelListeCalques.getComponent(i);

			if (event.getSource() == ligne.radActif)
			{
				this.ctrl.definirCalquePeinture(i);
			}
			else if (event.getSource() == ligne.chkVisible)
			{
				this.ctrl.definirCalqueVisible(i, ligne.chkVisible.isSelected());
			}
			else if (event.getSource() == ligne.btnHaut)
			{
				this.ctrl.changerOrdreCalquePeinture(i, i - 1);
				this.actualiserListeCalques();
				break;
			}
			else if (event.getSource() == ligne.btnBas)
			{
				this.ctrl.changerOrdreCalquePeinture(i, i + 1);
				this.actualiserListeCalques();
				break;
			}
		}

		if (this.getTopLevelAncestor() != null) { this.getTopLevelAncestor().repaint(); }
	}

	/** Reconstruit la liste et synchronise ses commandes avec l'état du modèle. */
	private void actualiserListeCalques()
	{
		this.panelListeCalques.removeAll();
		this.groupeCalques = new ButtonGroup();

		int nb = this.ctrl.obtenirNombreCalques();

		for (int i = 0; i < nb; i++)
		{
			LigneCalque ligne = new LigneCalque(this.ctrl.obtenirNomCalque(i));

			ligne.chkVisible.setSelected(this.ctrl.estCalqueVisible(i));
			ligne.radActif  .setSelected(i == this.ctrl.obtenirIndexCalqueActif());
			ligne.sliderOpacite.setValue(this.ctrl.obtenirOpaciteCalque(i));
			ligne.lblOpacite.setText(ligne.sliderOpacite.getValue() + "%");
			ligne.btnHaut   .setEnabled(i > 0);
			ligne.btnBas    .setEnabled(i < nb - 1);

			ligne.chkVisible.addActionListener(this);
			ligne.radActif  .addActionListener(this);
			ligne.sliderOpacite.addChangeListener(this);
			ligne.btnHaut   .addActionListener(this);
			ligne.btnBas    .addActionListener(this);

			this.groupeCalques.add(ligne.radActif);
			this.panelListeCalques.add(ligne);
		}

		this.panelListeCalques.revalidate();
		this.panelListeCalques.repaint();
	}

	/** Transmet au contrôleur les changements de valeur du sélecteur de taille. */
	public void stateChanged(ChangeEvent event)
	{
		if (event.getSource() == this.taillePinceau)
		{
			this.definirTaillePinceau();
			return;
		}

		for (int i = 0; i < this.panelListeCalques.getComponentCount(); i++)
		{
			LigneCalque ligne = (LigneCalque) this.panelListeCalques.getComponent(i);
			if (event.getSource() == ligne.sliderOpacite)
			{
				int opacite = ligne.sliderOpacite.getValue();
				ligne.lblOpacite.setText(opacite + "%");
				this.ctrl.definirOpaciteCalque(i, opacite);
				if (this.getTopLevelAncestor() != null)
				{
					this.getTopLevelAncestor().repaint();
				}
				return;
			}
		}
	}

	/** Applique la taille actuellement sélectionnée au pinceau. */
	public void definirTaillePinceau()
	{
		this.ctrl.definirTaillePinceau((Integer) this.taillePinceau.getValue());
	}

	/** Ouvre le sélecteur de couleur et applique le choix au pinceau. */
	private void choisirCouleur()
	{
		Color actuelle = new Color(this.ctrl.obtenirCouleurPeinture(), true);
		Color choisie  = JColorChooser.showDialog(this, "Choisir la couleur", actuelle);

		if (choisie == null) { return; }

		this.ctrl.definirCouleurPeinture(choisie.getRGB());
		this.afficherCouleur(choisie);
	}

	/** Met à jour le bouton et choisit un texte lisible selon la luminosité. */
	private void afficherCouleur(Color couleur)
	{
		Color fond = new Color(couleur.getRGB());
		double luminosite = 0.299 * fond.getRed() + 0.587 * fond.getGreen() + 0.114 * fond.getBlue();

		this.btnChoixColor.setBackground(fond);
		this.btnChoixColor.setForeground(luminosite > 150 ? Theme.TEXT : Color.WHITE);
	}

	/** Demande un fichier image puis importe son contenu dans le calque actif. */
	private void importerImage()
	{
		File dossierImages = new File("images");

		JFileChooser choixFichier = new JFileChooser(dossierImages.isDirectory() ? dossierImages : null);
		choixFichier.setDialogTitle("Importer une image");
		choixFichier.setAcceptAllFileFilterUsed(false);
		choixFichier.setFileFilter(new FileNameExtensionFilter(
			"Images (PNG, JPEG, GIF, BMP)", "png", "jpg", "jpeg", "gif", "bmp"));

		if (choixFichier.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) { return; }

		try
		{
			if (!this.ctrl.importerImagePeinture(choixFichier.getSelectedFile()))
			{
				JOptionPane.showMessageDialog(
					this,
					"Le fichier selectionne n'est pas une image prise en charge.",
					"Import impossible",
					JOptionPane.ERROR_MESSAGE);
				return;
			}

			if (this.getTopLevelAncestor() != null)
			{
				this.getTopLevelAncestor().repaint();
			}

			JOptionPane.showMessageDialog(
				this,
				"L'image a été ajustée à la taille du calque actif.",
				"Image importee",
				JOptionPane.INFORMATION_MESSAGE);
		}
		catch (IOException exception)
		{
			JOptionPane.showMessageDialog(
				this,
				"Impossible de lire l'image : " + exception.getMessage(),
				"Erreur d'import",
				JOptionPane.ERROR_MESSAGE);
		}
	}

	/** Convertit le choix affiché en outil métier correspondant. */
	private void changerOutil()
	{
		this.ctrl.definirOutilPeinture(Outil.values()[this.listeOutils.getSelectedIndex()]);
	}

	/** Enregistre le calque actif au format PNG à l'emplacement choisi. */
	private void enregistrerCalque()
	{
		File dossierImages = new File("images");
		JFileChooser choixFichier = new JFileChooser(dossierImages.isDirectory() ? dossierImages : null);
		choixFichier.setDialogTitle("Enregistrer le calque");
		choixFichier.setAcceptAllFileFilterUsed(false);
		choixFichier.setFileFilter(new FileNameExtensionFilter("Images PNG", "png"));
		choixFichier.setSelectedFile(new File("calque_" + this.ctrl.obtenirNomCalque(this.ctrl.obtenirIndexCalqueActif()) + ".png"));

		if (choixFichier.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) { return; }

		try
		{
			File fichier = choixFichier.getSelectedFile();
			String chemin = fichier.getAbsolutePath();
			
			if (!chemin.toLowerCase().endsWith(".png"))
			{
				chemin += ".png";
			}

			if (this.ctrl.enregistrerCalquePeinture(this.ctrl.obtenirIndexCalqueActif(), chemin))
			{
				JOptionPane.showMessageDialog(
					this,
					"Le calque a été enregistré avec succès.",
					"Enregistrement réussi",
					JOptionPane.INFORMATION_MESSAGE);
			}
			else
			{
				JOptionPane.showMessageDialog(
					this,
					"Erreur lors de l'enregistrement du calque.",
					"Enregistrement échoué",
					JOptionPane.ERROR_MESSAGE);
			}
		}
		catch (IOException exception)
		{
			JOptionPane.showMessageDialog(
				this,
				"Impossible d'enregistrer le calque : " + exception.getMessage(),
				"Erreur d'enregistrement",
				JOptionPane.ERROR_MESSAGE);
		}
	}

	/** Ligne de gestion d'un calque : visibilité, sélection, opacité et ordre. */
	private static class LigneCalque extends JPanel
	{
		private static final long serialVersionUID = 1L;
		private static final Dimension COL_VUE = new Dimension(40, 26);

		private final JCheckBox    chkVisible;
		private final JRadioButton radActif;
		private final JSlider      sliderOpacite;
		private final JLabel       lblOpacite;
		private final JButton      btnHaut;
		private final JButton      btnBas;

		/**
		 * Crée les commandes associées au calque portant le nom indiqué.
		 */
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

			this.sliderOpacite = new JSlider(0, 100, 100);
			this.sliderOpacite.setOpaque(false);
			this.sliderOpacite.setPreferredSize(new Dimension(95, 22));
			this.lblOpacite = new JLabel("100%");
			this.lblOpacite.setPreferredSize(new Dimension(38, 22));
			JPanel reglageOpacite = new JPanel(new BorderLayout(4, 0));
			reglageOpacite.setOpaque(false);
			reglageOpacite.add(new JLabel("Opacité"), BorderLayout.WEST);
			reglageOpacite.add(this.sliderOpacite, BorderLayout.CENTER);
			reglageOpacite.add(this.lblOpacite, BorderLayout.EAST);

			JPanel details = new JPanel(new BorderLayout(0, 2));
			details.setOpaque(false);
			details.add(this.radActif, BorderLayout.NORTH);
			details.add(reglageOpacite, BorderLayout.SOUTH);

			this.btnHaut = new JButton("▲");
			this.btnBas  = new JButton("▼");

			JPanel fleches = new JPanel(new FlowLayout(FlowLayout.RIGHT, 2, 0));
			fleches.setOpaque(false);
			fleches.add(this.btnHaut);
			fleches.add(this.btnBas);

			this.add(this.chkVisible, BorderLayout.WEST);
			this.add(details,         BorderLayout.CENTER);
			this.add(fleches,         BorderLayout.EAST);
		}
	}
}