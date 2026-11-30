public class Sortie extends Case {
    public Sortie(int x, int y){
        super(x,y);
    }

    public boolean est_libre(){
        return true;
    }

    public void set_libre(boolean libre){};
    public boolean get_visibilite() {return true;}
    public String get_nom_lab() {return "";}
}
