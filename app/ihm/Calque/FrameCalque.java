package app.ihm.Calque;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import app.ihm.FrameAccueil;

public class FrameCalque extends JFrame
{
	private final FrameAccueil frameAccueil;

	public FrameCalque(FrameAccueil frameAccueil)
	{
		this.frameAccueil = frameAccueil;
		this.setTitle("Calques");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout(12, 12));
		this.setMinimumSize(new Dimension(900, 600));

		this.add(new PanelDessin(), BorderLayout.CENTER);

		JPanel panneauDroit = new JPanel(new BorderLayout(8, 12));
		panneauDroit.setPreferredSize(new Dimension(300, 0));
		panneauDroit.add(new PanelOutils(), BorderLayout.NORTH);
		panneauDroit.add(creerPanelCalques(), BorderLayout.CENTER);
		this.add(panneauDroit, BorderLayout.EAST);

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

	private JPanel creerPanelCalques()
	{
		JPanel panneau = new JPanel(new BorderLayout(8, 8));
		panneau.setBorder(BorderFactory.createTitledBorder("Tableaux des calques"));

		JPanel calques = new JPanel(new java.awt.GridLayout(0, 1, 0, 8));
		for (int i = 1; i <= 3; i++)
		{
			JLabel apercu = new JLabel("Calque " + i, SwingConstants.CENTER);
			apercu.setOpaque(true);
			apercu.setBackground(new Color(115, 177, 88));
			apercu.setPreferredSize(new Dimension(220, 90));
			calques.add(apercu);
		}

		panneau.add(calques, BorderLayout.NORTH);
		return panneau;
	}
}

