package app.ihm.Calque;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JToggleButton;
import javax.swing.SpinnerNumberModel;
import javax.swing.JColorChooser;
import app.Controleur;
import app.metier.partie_2.Outil;
import ihm.style.Theme;

public class PanelOutils extends JPanel
{
	private static final long serialVersionUID = 1L;

	public PanelOutils(Controleur controleur, Runnable actualiserDessin)
	{
		setLayout(new GridLayout(0, 1, 0, 8));
		setBackground(Theme.PANEL);
		javax.swing.border.TitledBorder bordure = BorderFactory.createTitledBorder(
			BorderFactory.createLineBorder(Theme.BORDER), "Outils");
		bordure.setTitleColor(Theme.TEXT);
		setBorder(bordure);

		JPanel reglages = new JPanel(new FlowLayout(FlowLayout.LEADING));
		reglages.setBackground(Theme.PANEL);
		JButton boutonCouleur = new JButton("Choisir la couleur");
		boutonCouleur.setBackground(new Color(controleur.obtenirCouleurPeinture(), true));
		boutonCouleur.setForeground(Theme.TEXT);
		boutonCouleur.addActionListener(evenement -> {
			Color couleur = JColorChooser.showDialog(
				this, "Choisir la couleur du crayon", boutonCouleur.getBackground());
			if (couleur != null)
			{
				controleur.definirCouleurPeinture(couleur.getRGB());
				boutonCouleur.setBackground(couleur);
				actualiserDessin.run();
			}
		});
		reglages.add(boutonCouleur);

		JLabel etiquetteTaille = new JLabel("Taille :");
		etiquetteTaille.setForeground(Theme.TEXT);
		reglages.add(etiquetteTaille);
		JSpinner taillePinceau = new JSpinner(new SpinnerNumberModel(
			controleur.obtenirTaillePinceau(), 1, 100, 1));
		taillePinceau.setBackground(Theme.PANEL_ALT);
		taillePinceau.setForeground(Theme.TEXT);
		taillePinceau.addChangeListener(evenement -> {
			controleur.definirTaillePinceau((Integer) taillePinceau.getValue());
			actualiserDessin.run();
		});
		reglages.add(taillePinceau);
		add(reglages);

		JPanel outils = new JPanel(new GridLayout(0, 2, 4, 4));
		outils.setBackground(Theme.PANEL);
		ButtonGroup groupeOutils = new ButtonGroup();
		ajouterBoutonOutil(outils, groupeOutils, controleur, actualiserDessin,
			"Crayon", Outil.CRAYON, true);
		ajouterBoutonOutil(outils, groupeOutils, controleur, actualiserDessin,
			"Gomme", Outil.GOMME, false);
		ajouterBoutonOutil(outils, groupeOutils, controleur, actualiserDessin,
			"Pot de peinture", Outil.POT_DE_PEINTURE, false);
		ajouterBoutonOutil(outils, groupeOutils, controleur, actualiserDessin,
			"Sélection", Outil.SELECTION, false);
		add(outils);
	}

	private void ajouterBoutonOutil(
		JPanel panneau,
		ButtonGroup groupe,
		Controleur controleur,
		Runnable actualiserDessin,
		String nom,
		Outil outil,
		boolean selectionne)
	{
		JToggleButton bouton = new JToggleButton(nom, selectionne);
		bouton.setOpaque(true);
		bouton.setBackground(selectionne ? Theme.ACCENT : Theme.PANEL_ALT);
		bouton.setForeground(selectionne ? Color.WHITE : Theme.TEXT);
		bouton.addChangeListener(evenement -> {
			boolean actif = bouton.isSelected();
			bouton.setBackground(actif ? Theme.ACCENT : Theme.PANEL_ALT);
			bouton.setForeground(actif ? Color.WHITE : Theme.TEXT);
		});
		if (outil == Outil.SELECTION)
		{
			bouton.setToolTipText("Glisser pour copier, puis cliquer pour coller.");
		}
		bouton.addActionListener(evenement -> {
			controleur.definirOutilPeinture(outil);
			actualiserDessin.run();
		});
		groupe.add(bouton);
		panneau.add(bouton);
	}
}
