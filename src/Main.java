
public class Main {
    public static void main(String[] args){
        String fichier = "Lab2.txt";
        Fenetre jeu = new Fenetre(new PanelLabyrinthe(new Labyrinthe(fichier)));
    }
}