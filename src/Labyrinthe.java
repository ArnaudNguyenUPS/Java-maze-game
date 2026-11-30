
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class Labyrinthe {

    private int hauteur; // Nombres de tableau dans mon lab
    private int largeur; // Nombres d'éléments dans chaque tableau de mon lab
    private Case[][] lab;
    private Bille bille;
    private boolean fin;
    private Case sortie;
    private Case depart;

    /* Initialisation d'un terrain Ã  partir de la description donnÃ©e par
       un fichier texte. Format du fichier de description :
       - hauteur et largeur sur la premiÃ¨re ligne
       - puis dessin du terrain (un caractÃ¨re == une case) avec le codage
         suivant
         '#' pour un mur
         ' ' (espace) pour une case libre
         'o' pour le premier emplacement de la bille, avant déplacement.
         's' pour la sortie
         'm' pour une case qui tue
         'v' pour une case invisible qui tue
         'n' n un nombre représentant un passage entre le labyrinthe n-1 actuel et le labyrinthe n
    */

    public Labyrinthe(String file){ 
        this.fin = false;
        try {
            Scanner sc = new Scanner(new FileInputStream(file));
            this.hauteur = sc.nextInt();
            this.largeur = sc.nextInt();
            sc.nextLine();
            this.lab = new Case[this.hauteur][this.largeur];
            for (int l=0; l<this.hauteur; l++) {
                String line = sc.nextLine();
                for (int c=0; c<this.largeur; c++) {
                    Case cc;
                    Character ch = line.charAt(c);
                    if(Character.isDigit(ch)){
                        String nom_lab = "Lab" + ch +".txt";
                        System.out.println(nom_lab);
                        cc = new Passage(l,c,nom_lab);
                    }
                    else{
                        switch (ch) {
                        case '#': cc = new Mur(l, c); break;
                        case ' ': cc = new CaseTraversable(l, c); break;
                        case 'o': cc = new CaseTraversable(l, c); this.depart = cc; this.bille = new Bille( l + 0.5  , c + 0.5 ); break;
                        case 's': cc = new Sortie(l, c); this.sortie = cc ; break;
                        case 'm': cc = new CaseMort(l, c); break;
                        case 'v': cc = new CaseMortInvisible(l, c); break;
                        default:  cc = null; break;
                        }
                    }
                    lab[l][c] = cc;

                }
            }
            sc.close();
        }
        catch (IOException e) { e.printStackTrace(); }
    }

    public void rebond_coin(int i, int j, double x, double y){
        double rc = this.bille.rc(i, j);
        double dc_x = (x-i)/rc;
        double dc_y = (y-j)/rc;
        this.bille.set_direction(dc_x, dc_y);
        double v_coin = this.bille.get_vx()*dc_x + this.bille.get_vy()*dc_y;
        this.bille.set_vitesse(this.bille.get_vx() - 2*v_coin*dc_x, this.bille.get_vy() - 2*v_coin*dc_y);   
    }

    public boolean bille_dans_sortie(){
        if(this.sortie == null){
            return false;
        }
        else{
            return this.bille.dans_case(this.sortie.get_x(),this.sortie.get_y());
        }
    }

    public boolean bille_dans_case_mort(){
        boolean case_mort = get_case((int)this.bille.get_x(),(int)this.bille.get_y()) instanceof CaseMort;
        boolean case_mort_invisible = get_case((int)this.bille.get_x(),(int)this.bille.get_y()) instanceof CaseMortInvisible;
        if(case_mort || case_mort_invisible){
            return true;
        }
        else{
            return false;
        }
    }

    public void set_bille_au_depart(){
        this.bille.set_coord(this.depart.get_x() + 0.5, this.depart.get_y() + 0.5);
        this.bille.set_vitesse(0, 0);
        this.bille.set_direction(0, 0);
    }

    public void mettre_a_jour_bille(double sx, double sy){
        this.bille.mettre_a_jour_vitesse(sx, sy);
        if(bille_dans_case_mort()){
            this.bille.perd_vie();
            set_bille_au_depart();
        }
        if(!this.bille.est_mort()){
            double x = this.bille.get_x(); 
            double y = this.bille.get_y();
            int i = (int)(x);
            int j = (int)(y);
            boolean contact_droite = (y+Constantes.RAYON_BILLE > j+1) && (!this.lab[i][j+1].est_libre());
            boolean contact_gauche = (y-Constantes.RAYON_BILLE < j) && (!this.lab[i][j-1].est_libre());   
            boolean contact_bas = (x+Constantes.RAYON_BILLE > i+1) && (!this.lab[i+1][j].est_libre()); 
            boolean contact_haut = (x-Constantes.RAYON_BILLE < i) && (!this.lab[i-1][j].est_libre());
            boolean coin = !((contact_bas || contact_haut) || (contact_gauche || contact_droite));
            if(contact_bas || contact_haut){
                this.bille.set_vitesse(-this.bille.get_vx(), this.bille.get_vy());
                System.out.println("On a un contact en haut ou en bas");
            }
            if(contact_droite || contact_gauche){
                this.bille.set_vitesse(this.bille.get_vx(), -this.bille.get_vy());
                System.out.println("On a un contact à droite ou à gauche");
            } 
            if(coin){ 
                if(this.bille.coin(i,j) && !this.lab[i-1][j-1].est_libre()){ 
                    System.out.println("Contact coin en haut à gauche");
                    rebond_coin(i,j,x,y);
                }
                else if(this.bille.coin(i,j+1) && !this.lab[i-1][j+1].est_libre()){
                    System.out.println("Contact coin en haut à droite");
                    rebond_coin(i,j+1,x,y);
                }
                else if(this.bille.coin(i+1,j) && !this.lab[i+1][j-1].est_libre()){
                    System.out.println("Contact coin en bas à gauche");
                    rebond_coin(i+1,j,x,y);
                }
                else if(this.bille.coin(i+1,j+1) && !this.lab[i+1][j+1].est_libre()){
                    System.out.println("Contact coin en bas à droite");
                    rebond_coin(i+1,j+1,x,y);
                }
                
            }
            //this.bille.frottement();
            this.bille.mettre_a_jour_coord();
            this.bille.mettre_a_jour_dir();
            //this.bille.print_vitesse();
            this.bille.frottement();
            if(bille_dans_sortie()){
                System.out.println("Sortie !!!");
                this.fin = true;
            }
            // this.bille.mettre_a_jour_vitesse(sx, sy);
            //this.bille.print_vitesse_absolue();
            // this.bille.print_coord();
        }
        else{
            this.fin = true;
        }
    }
    
    

    public Case get_case(int x, int y) {return this.lab[x][y];}
    public int get_hauteur() {return this.hauteur;}
    public int get_largeur() {return this.largeur;}
    public Bille get_bille() {return this.bille;}
    public boolean get_fin() {return this.fin;}
    public Case get_sortie() {return this.sortie;}
    public Case get_depart() {return this.depart;}
}

