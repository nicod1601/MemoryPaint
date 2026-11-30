package app.ihm.Calque;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelDessin extends JPanel
{
	public PanelDessin()
	{
		this.setLayout(new BorderLayout());
		this.setBackground(new Color(255, 255, 255));
		this.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255), 3)); // couleur blanche pour le contour
		this.setPreferredSize(new Dimension(850, 580));
		this.add(new JLabel("Dessin"), BorderLayout.CENTER);// Haut au centre
	}
}
