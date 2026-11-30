public abstract class Case {
    private int x;
    private int y;

    public Case(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int get_x() {return this.x;}
    public int get_y() {return this.y;}
    public abstract boolean est_libre();
    public abstract void set_libre(boolean libre);
    public abstract boolean get_visibilite(); 
    public abstract String get_nom_lab();
}

