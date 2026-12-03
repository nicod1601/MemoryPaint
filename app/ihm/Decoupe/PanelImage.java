package app.ihm.Decoupe;

import javax.swing.*;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import ihm.style.Theme;


/** Affiche l'image source et convertit le tracé de souris en zone de découpe. */
public class PanelImage extends JPanel implements MouseListener, MouseMotionListener
{
    private BufferedImage image;

    private int imgX;
    private int imgY;
    private int imgW;
    private int imgH;

    private boolean modeContour;
    private Point debut;
    private Point fin;
    private Rectangle selection;


    private final FrameDecoupe frame;

    
    /** Initialise l'aperçu et les écouteurs utilisés pour tracer une sélection. */
    public PanelImage(FrameDecoupe frame)
    {
        this.frame = frame;
        this.setBackground(Theme.EDITOR_BG);

        this.image = null;
        this.modeContour = false;
        this.debut = null;
        this.fin = null;
        this.selection = null;

        this.imgX = -1;
        this.imgY = -1;
        this.imgW = -1;
        this.imgH = -1;

        this.addMouseListener(this);
        this.addMouseMotionListener(this);
    }
    
    
    /** Remplace l'image affichée et demande son rafraîchissement. */
    public void setImage(BufferedImage image)
    {
        this.image = image;
        this.repaint();

    }

    protected void paintComponent(Graphics graphics)
    {
        super.paintComponent(graphics);

        if (this.image == null || this.getWidth() <= 0 || this.getHeight() <= 0)
        {
            return;
        }

        double scale = Math.min((double) this.getWidth()  / this.image.getWidth(),
                                (double) this.getHeight() / this.image.getHeight());

        int width  = Math.max(1, (int) Math.round(this.image.getWidth()  * scale));
        int height = Math.max(1, (int) Math.round(this.image.getHeight() * scale));
        int x = (this.getWidth()  - width)  / 2;
        int y = (this.getHeight() - height) / 2;

        // Ces dimensions servent à convertir les clics du panneau en pixels source.
        this.imgX = x; this.imgY = y; this.imgW = width; this.imgH = height;

        Graphics2D g2 = (Graphics2D) graphics.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                            RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(this.image, x, y, width, height, null);

        // Affiche la sélection en cours au-dessus de l'image.
        if (this.debut != null && this.fin != null)
        {
            g2.setColor(Theme.ACCENT);
            g2.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
                                         10f, new float[]{6f, 4f}, 0f));
            g2.drawRect(Math.min(this.debut.x, this.fin.x),
                        Math.min(this.debut.y, this.fin.y),
                        Math.abs(this.fin.x - this.debut.x),
                        Math.abs(this.fin.y - this.debut.y));
        }

        g2.dispose();
    }


    public void mouseClicked(MouseEvent e) {}
    /** Démarre une sélection uniquement lorsque le mode contour est actif. */
    public void mousePressed(MouseEvent e)
    {
        if(!modeContour  || this.image == null){return;}

        debut =e.getPoint();
        fin = debut;
        selection = null;
        repaint();
    }

    /** Met à jour le coin courant pendant le déplacement de la souris. */
    public void mouseDragged(MouseEvent e)
    {
        if(debut == null){return;}

        fin = e.getPoint();
        repaint();
    }
    public void mouseMoved(MouseEvent e) {}

    /** Convertit les extrémités en pixels source et lance la découpe. */
    public void mouseReleased(MouseEvent e)
    {
        if(debut == null){return;}

        Point a = versImage(debut);
        Point b = versImage(fin);

        if(a == null || b == null){return;}
        if(a.equals(new Point(0, 0)) && b.equals(new Point(0, 0))){return;}

        Rectangle rect = new Rectangle(Math.min(a.x, b.x), Math.min(a.y, b.y),
                                     Math.abs(b.x - a.x), Math.abs(b.y - a.y));
        
        selection = (rect.width > 0 && rect.height > 0) ? rect : null;


        File result = this.frame.decoupage(a.x, a.y, b.x, b.y);
        this.frame.ajouterListeDecoupe(result);

        debut = null;
        fin = null;
        repaint();
    }
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}



    /** Convertit un point du panneau vers les coordonnées bornées de l'image. */
    private Point versImage(Point p)
    {
        int ix = (int) ((p.x - this.imgX) * (double) this.image.getWidth()  / this.imgW);
        int iy = (int) ((p.y - this.imgY) * (double) this.image.getHeight() / this.imgH);

        ix = Math.max(0, Math.min(this.image.getWidth()  - 1, ix));
        iy = Math.max(0, Math.min(this.image.getHeight() - 1, iy));
        return new Point(ix, iy);
    }


    /** Retourne l'image actuellement affichée. */
    public BufferedImage getImage()
    {
        return this.image;
    }

    /** Active le curseur de sélection ou restaure le curseur normal. */
    public void setModeContour(boolean actif)
    {

        System.out.println("Mode Contoure");

        this.modeContour = actif;

        if (actif)
            this.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
        else
            this.setCursor(Cursor.getDefaultCursor());
    }

    
}
