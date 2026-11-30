import javax.swing.JFrame;

public class Fenetre extends JFrame {
    private PanelLabyrinthe panel;

    public Fenetre(PanelLabyrinthe p){
        super("Redux");
        this.panel = p;
        this.getContentPane().add(this.panel);
        this.pack();
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
