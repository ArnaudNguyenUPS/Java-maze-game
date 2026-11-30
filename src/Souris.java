import java.awt.event.MouseMotionListener;
import java.awt.event.MouseEvent;

public class Souris implements MouseMotionListener{
    private double x, y;
    private double ancien_x, ancien_y;
    private boolean debut;

    public Souris(double x_bille, double y_bille){
        this.x = x_bille ;
        this.y = y_bille;
        this.ancien_x = x_bille ;
        this.ancien_y = y_bille;
        this.debut = false;
    }

    public void mouseMoved(MouseEvent e) {
        double x = e.getY()/(double)Constantes.TAILLE_CASE; 
        double y = e.getX()/(double)Constantes.TAILLE_CASE;
        if(!this.debut){
            //System.out.printf("(getX : %f, getY : %f)%n", x,y);
            boolean dans_bille = (Math.abs(this.x-x) < 2*Constantes.RAYON_BILLE && Math.abs(this.y-y) < 2*Constantes.RAYON_BILLE);
            if(dans_bille){
                this.debut = true;
                this.ancien_x = this.x;
                this.ancien_y = this.y;
                this.x = x;
                this.y = y;
            }
        }
        if(this.debut){
            this.ancien_x = this.x;
            this.ancien_y = this.y;
            this.x = x;
            this.y = y;
        }   
    }

    public void mouseDragged(MouseEvent e){
        mouseMoved(e);
    }
    
    public double get_Sx(){
        double diff = this.x - this.ancien_x;
        //System.out.printf("SEUIL_MIN = %f%n", Constantes.SEUIL_MIN);
        if(Math.abs(diff) < Constantes.SEUIL_MIN) {
            return 0;
        }
        else{
            return diff;
        }
    }

    public double get_Sy(){
        double diff = this.y - this.ancien_y;
        if(Math.abs(diff) < Constantes.SEUIL_MIN) {
            return 0;
        }
        else{
            return diff;
        }
    }

    public boolean get_debut() { return this.debut;}

    public void print_coord() {
        System.out.printf("(x_souris : %f, y_souris : %f)%n", this.x, this.y);
    }

    public void print_sx_sy(){
        System.out.printf("(sx : %f, sy : %f)%n", get_Sx(), get_Sy());
    }

    public void reset(double x_bille, double y_bille){
        this.x = x_bille ;
        this.y = y_bille;
        this.ancien_x = x_bille ;
        this.ancien_y = y_bille;
        this.debut = false;
    }

    public double get_x() {return this.x;}
    public double get_y() {return this.y;}

    public void change_debut() {this.debut = !this.debut;}
}
