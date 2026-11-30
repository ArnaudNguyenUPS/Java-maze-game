public class Bille {
    private double x, y;      
    private double vx, vy;
    private double dx, dy;
    private int nb_vies;    

    public Bille(double x, double y) {
        this.x = x;
        this.y = y;
        this.vx = 0;
        this.vy = 0;
        this.dx = 0;
        this.dy = 0;
        this.nb_vies = 2;
    }

    public void mettre_a_jour_coord() {
        this.x += this.vx; 
        this.y += this.vy;
    }
    public void mettre_a_jour_dir(){
        if(this.vx != 0 && this.vy !=0){
            this.dx = this.vx/Math.sqrt(this.vx*this.vx + this.vy*this.vy);
            this.dy = this.vy/Math.sqrt(this.vx*this.vx + this.vy*this.vy);
        }
        else {
            this.dx = 0;
            this.dy = 0;
        }
    }

    public double get_x() {return this.x;}
    public double get_y() {return this.y;}
    public double get_vx() {return this.vx;}
    public double get_vy() {return this.vy;}
    public double get_dx() {return this.dx;}
    public double get_dy() {return this.dy;}
    public int get_nb_vies() {return this.nb_vies;}
    public boolean est_mort() {return this.nb_vies <= 0;}

    public void set_coord(double x, double y) {this.x = x; this.y = y;}
    public void set_vitesse(double vx, double vy) {this.vx = vx; this.vy = vy;}
    public void set_direction(double dx, double dy) {this.dx = dx; this.dy = dy;}
    public void set_nb_vies(int n) {this.nb_vies =n;}
    public void perd_vie() {this.nb_vies -= 1;}

    public void print_coord(){
        System.out.printf("(%f,%f)%n", this.x, this.y);
    }

    public void print_vitesse(){
        System.out.printf("(vx : %f, vy : %f)%n", this.vx, this.vy);
    }

    
    public boolean coin(int i,int j){
        return (Math.sqrt((this.x-i)*(this.x-i) + (this.y-j)*(this.y-j))<Constantes.RAYON_BILLE);
    }

    public double vitesse(){
        return Math.sqrt((this.vx)*(this.vx) + (this.vy)*(this.vy));
    }

    public double vitesse_arg(double new_vx, double new_vy){
        return Math.sqrt((new_vx)*(new_vx) + (new_vy)*(new_vy));
    }

    public double rc(int u, int v) { return Math.sqrt((this.x-u)*(this.x-u) + (this.y-v)*(this.y-v)); }

    public void mettre_a_jour_vitesse(double sx, double sy) {
        double new_vx = this.vx + sx*Constantes.FACT_ACC;
        double new_vy = this.vy + sy*Constantes.FACT_ACC;
        double new_v = vitesse_arg(new_vx,new_vy);
        if(new_v > 0.2) {
            double facteur = 0.2 / new_v; 
            new_vx *= facteur; 
            new_vy *= facteur; 
        }
        this.vx = new_vx;
        this.vy = new_vy;
    }

    public void frottement(){
        double v = vitesse();
        if(v <= Constantes.FACT_FRI){
            this.vx = 0;
            this.vy = 0;
        }
        else{
            double facteur = 1 - Constantes.FACT_FRI / v;
            this.vx *= facteur;
            this.vy *= facteur;
        }
    }

    public boolean dans_case(int x_case, int y_case){
        boolean x_dans_case = (this.x - Constantes.RAYON_BILLE > x_case) && (this.x + Constantes.RAYON_BILLE < x_case + 1);
        boolean y_dans_case = (this.y - Constantes.RAYON_BILLE > y_case) && (this.y + Constantes.RAYON_BILLE < y_case + 1);
        return (x_dans_case && y_dans_case);
    }

    public void print_vitesse_absolue(){
        System.out.printf("v : %f%n", vitesse());
    }

}

