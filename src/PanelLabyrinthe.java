import javax.swing.*;
import java.awt.*;

public class PanelLabyrinthe extends JPanel {
    private Labyrinthe laby;
    private int hauteur, largeur;
    private Timer timer;
    private Souris souris;

    public PanelLabyrinthe(Labyrinthe lab){
        this.hauteur = lab.get_hauteur();
        this.largeur = lab.get_largeur();
        this.laby = lab;
        this.souris = new Souris(this.laby.get_bille().get_x(), this.laby.get_bille().get_y());
        this.addMouseMotionListener(this.souris);

        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(largeur * Constantes.TAILLE_CASE, hauteur * Constantes.TAILLE_CASE));

        initialiserTimer();
    }

    public void initialiserTimer(){
        //System.out.println("=== DEBUG initialiserTimer() ===");
        Action action = new Action(this);
        this.timer = new Timer(Constantes.TIMER,action);
        this.timer.start();
        //System.out.println("=== FIN DEBUG ===");
    }

    public void DessinerBille(Graphics g,double x,double y){
        int centre_x_pixels = (int)(x*Constantes.TAILLE_CASE);
        int centre_y_pixels = (int)(y*Constantes.TAILLE_CASE);
        g.setColor(new Color(0,0,0,127));
        g.fillOval(centre_y_pixels - Constantes.RAYON_BILLE_PIXELS, centre_x_pixels - Constantes.RAYON_BILLE_PIXELS, (int)(2*Constantes.RAYON_BILLE_PIXELS), (int)(2*Constantes.RAYON_BILLE_PIXELS));
    }

    public void contoursCases(Graphics g){
        g.setColor(Color.DARK_GRAY);

        for(int i=0; i<this.hauteur; i++) {
            for(int j=0; j<this.largeur; j++) {
                g.drawRect(j * Constantes.TAILLE_CASE, i * Constantes.TAILLE_CASE, Constantes.TAILLE_CASE, Constantes.TAILLE_CASE);
            }
        }
    }

    public void afficher_message_gagne(Graphics g) {
        g.setColor(new Color(0, 0, 0, 127)); 
        g.fillRect(0, 0, largeur * Constantes.TAILLE_CASE, hauteur * Constantes.TAILLE_CASE);
        g.setFont(new Font("Arial", Font.BOLD, 72));  
        String message = "GAGNE !";
        FontMetrics fm = g.getFontMetrics();
        int largeur_texte = fm.stringWidth(message);
        int hauteur_texte = fm.getHeight();
        int x = (largeur * Constantes.TAILLE_CASE - largeur_texte) / 2;
        int y = (hauteur * Constantes.TAILLE_CASE) / 2 - hauteur_texte / 4;  
        g.setColor(Color.BLACK);
        g.drawString(message, x + 4, y + 4);
        g.setColor(Color.GREEN);
        g.drawString(message, x, y);
    }

    public void afficher_message_perdu(Graphics g) {
        g.setColor(new Color(0, 0, 0, 127)); 
        g.fillRect(0, 0, largeur * Constantes.TAILLE_CASE, hauteur * Constantes.TAILLE_CASE);
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 72));  
        String message = "PERDU !";
        FontMetrics fm = g.getFontMetrics();
        int largeur_texte = fm.stringWidth(message);
        int hauteur_texte = fm.getHeight();
        int x = (largeur * Constantes.TAILLE_CASE - largeur_texte) / 2;
        int y = (hauteur * Constantes.TAILLE_CASE) / 2 - hauteur_texte / 4;  
        g.setColor(Color.BLACK);
        g.drawString(message, x + 4, y + 4);
        g.setColor(Color.RED);
        g.drawString(message, x, y);
    }

    public boolean bille_recommence(){
        boolean bille_au_depart = (this.laby.get_bille().get_x() == (this.laby.get_depart().get_x() + 0.5)) && (this.laby.get_bille().get_y() == (this.laby.get_depart().get_y() + 0.5));
        if(bille_au_depart && this.souris.get_debut()){
            return true;
        }
        else{
            return false;
        }
    }

    public void change_laby(){
        int x = (int)this.laby.get_bille().get_x(); 
        int y = (int)this.laby.get_bille().get_y();
        boolean dans_passage = (this.laby.get_case(x,y) instanceof Passage) && (this.laby.get_bille().dans_case(x, y));
        if(dans_passage){
            this.laby = new Labyrinthe(this.laby.get_case(x,y).get_nom_lab());
            this.hauteur = this.laby.get_hauteur();
            this.largeur = this.laby.get_largeur();
            setPreferredSize(new Dimension(largeur * Constantes.TAILLE_CASE, hauteur * Constantes.TAILLE_CASE));
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        change_laby();
        for(int i=0; i<this.hauteur; i++) {
            for(int j=0; j<this.largeur; j++) {
                if(this.laby.get_case(i,j) instanceof Mur){
                    g.setColor(Color.BLACK);
                } 
                else if(this.laby.get_case(i,j) instanceof CaseTraversable) {
                    g.setColor(Color.GRAY);
                }
                else if(this.laby.get_case(i,j) instanceof Sortie){
                    g.setColor(Color.GREEN);
                }
                else if(this.laby.get_case(i,j) instanceof CaseMort){
                    g.setColor(Color.RED);
                }
                else if(this.laby.get_case(i,j) instanceof CaseMortInvisible){
                    g.setColor(Color.RED);
                    if(this.souris.get_debut()){
                        g.setColor(Color.GRAY);
                    }
                }
                else if(this.laby.get_case(i,j) instanceof Passage){
                    g.setColor(Color.BLUE);
                }
                g.fillRect(j * Constantes.TAILLE_CASE, i * Constantes.TAILLE_CASE, Constantes.TAILLE_CASE, Constantes.TAILLE_CASE);
            }
        }
        contoursCases(g);
        if(!this.laby.get_fin()){
            if(bille_recommence()){
                this.laby.get_bille().set_coord(this.laby.get_bille().get_x() + 0.001, this.laby.get_bille().get_y() + 0.001);
                this.souris.reset(this.laby.get_bille().get_x(), this.laby.get_bille().get_y());
                System.out.println("debut remis à false");
            }
            DessinerBille(g, this.laby.get_bille().get_x(), this.laby.get_bille().get_y());
        }
        if(this.laby.get_fin()){
            if(this.laby.get_bille().est_mort()){
                afficher_message_perdu(g);
                 DessinerBille(g, this.laby.get_bille().get_x(), this.laby.get_bille().get_y());
            }
            else{
                DessinerBille(g, this.laby.get_sortie().get_x() + 0.5, this.laby.get_sortie().get_y() + 0.5);
                afficher_message_gagne(g);
            }
            this.timer.stop();
        }
    }

    public boolean souris_en_dehors(){
        if(this.souris.get_x()<0 || this.souris.get_x()>this.hauteur){
            return true;
        }
        else if(this.souris.get_y()<0 || this.souris.get_y()>largeur){
            return true;
        }
        else{
            return false;
        }
    }

    public void reset_souris(){
        if(souris_en_dehors()){
            System.out.println("Souris reset !");
            this.souris.reset(this.laby.get_bille().get_x(), this.laby.get_bille().get_y());
        }
    }

    public void mettre_a_jour_lab(){
        //this.souris.print_coord();
        reset_souris();
        if(this.souris.get_debut()){
            //System.out.println("Debut vrai");
            this.laby.mettre_a_jour_bille(Constantes.CONST_SX_SY*this.souris.get_Sx(), Constantes.CONST_SX_SY*this.souris.get_Sy());
            //this.souris.print_sx_sy();
        }
    }

    public Labyrinthe get_lab() {return this.laby;}

    public void change_labyrinthe(Labyrinthe lab){
        this.laby = lab;
        this.hauteur = lab.get_hauteur();
        this.largeur = lab.get_largeur();
        this.souris.change_debut();
    }

}