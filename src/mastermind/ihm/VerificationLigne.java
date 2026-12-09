package mastermind.ihm;

import java.awt.GridLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Resultat;

public class VerificationLigne {

    public static void main(String[] args) {
        Essai essai = new Essai(new Combinaison("JJOO"), new Resultat(0, 0));

        LigneGraphique ligne1 = new LigneGraphique(1);
        LigneGraphique ligne2 = new LigneGraphique(2);
        ligne1.afficher(essai);
        ligne2.afficher(null);

        JPanel panneau = new JPanel(new GridLayout(2, 1, 0, 3));
        panneau.add(ligne1);
        panneau.add(ligne2);
        JOptionPane.showMessageDialog(null, panneau);
    }
}