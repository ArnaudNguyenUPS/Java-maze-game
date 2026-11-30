public class Passage extends Case {
    private String nom_lab;

    public Passage(int x, int y, String nom_lab){
        super(x,y);
        this.nom_lab = nom_lab;
    }

    public boolean est_libre() {return true;}
    public void set_libre(boolean libre){};
    public boolean get_visibilite() {return true;}
    public String get_nom_lab() {return this.nom_lab;}
}
