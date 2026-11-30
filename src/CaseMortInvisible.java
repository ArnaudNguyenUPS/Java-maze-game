public class CaseMortInvisible extends Case {
    public CaseMortInvisible(int x, int y){
        super(x, y);
    }

    public void set_libre(boolean b) {}
    public boolean est_libre() {return true;}
    public boolean get_visibilite() {return true;}
    public String get_nom_lab() {return "";}
}
