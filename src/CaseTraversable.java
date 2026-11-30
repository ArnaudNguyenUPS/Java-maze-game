public class CaseTraversable extends Case{
    private boolean libre;

    public CaseTraversable(int x, int y){
        super(x, y);
        this.libre = true;
    }

    public boolean est_libre() {return this.libre;}
    public void set_libre(boolean b) {this.libre = b;}
    public boolean get_visibilite() {return true;}
    public String get_nom_lab() {return "";}
}
