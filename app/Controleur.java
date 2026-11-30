package app;

import app.ihm.FrameAccueil;
import app.metier.metier;

public class Controleur 
{
    
    private FrameAccueil frameAccueil;
    private metier metier;

    public Controleur() 
    {
        this.frameAccueil = new FrameAccueil(this);
        this.metier = new metier();
    }

    public static void main(String[] args) 
    {
        new Controleur();
    }

}