package app;

import java.io.File;

import app.ihm.FrameAccueil;
import app.metier.ImageTraiter;

public class Controleur 
{
    
    private FrameAccueil frameAccueil;
    private ImageTraiter imageTraiter;

    public Controleur() 
    {
        this.frameAccueil = new FrameAccueil(this);
        this.imageTraiter = new ImageTraiter();
    }


    public void setImage(File file)
    {
        this.imageTraiter = new ImageTraiter(file.getAbsolutePath());
    }
    public static void main(String[] args) 
    {
        new Controleur();
    }

}