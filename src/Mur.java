public class Mur extends Case {

    public Mur(int x, int y) {
        super(x, y);
    }
    public boolean est_libre() {return false;} 
    public void set_libre(boolean libre){}
    public boolean get_visibilite() {return true;}
    public String get_nom_lab() {return "";}
}
