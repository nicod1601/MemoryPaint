import ihm.*;
import metier.metier;

public class Controleur 
{
    private FrameAccueil frame;
    private metier modele;


    public Controleur()
    {
        frame = new FrameAccueil();
        modele = new metier ("images/test.png");
        modele.decoupage("images/imageTest.png", "images/test_decoupe.png", 460, 30, 739, 302);
    }


    public static void main(String[] args)
    {
        new Controleur();
    }
}
