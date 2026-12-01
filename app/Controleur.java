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

    public void decoupage(int x1, int y1, int x2, int y2)
    {
        this.imageTraiter.decoupage(x1, y1, x2, y2);
    }
    public static void main(String[] args) 
    {
        new Controleur();
    }

}