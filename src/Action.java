import java.awt.event.*;

public class Action implements ActionListener{
    private PanelLabyrinthe panel;

    public Action(PanelLabyrinthe panel) {this.panel = panel;}

    @Override
    public void actionPerformed(ActionEvent e){
        //System.out.println("actionPerformed appelé !");
        this.panel.mettre_a_jour_lab();
        this.panel.repaint();
    }
}
