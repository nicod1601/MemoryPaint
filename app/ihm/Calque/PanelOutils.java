package app.ihm.Calque;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelOutils extends JPanel
{
	public PanelOutils()
	{
		this.setLayout(new GridLayout(2, 1, 0, 8));

		JPanel choix = new JPanel(new FlowLayout(FlowLayout.LEADING));
		choix.add(new JButton("Choisir couleur"));
		choix.add(new JButton("↩︎"));
		choix.add(new JButton("↪︎"));
		this.add(choix);

		JPanel outils = new JPanel(new GridLayout(1, 3, 4, 0));
		outils.add(new JLabel("Outils"), BorderLayout.CENTER);
		outils.add(new JButton("✐"));
		outils.add(new JButton("Copier"));
		outils.add(new JButton("Coller"));
		this.add(outils);
	}
}
