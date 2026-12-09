package mastermind.ihm;

import javax.swing.JOptionPane;

public class VerificationPion {

    public static void main(String[] args) {
        PionGraphique pion = new PionGraphique();
        pion.afficher("J");
        JOptionPane.showMessageDialog(null, pion);

        PionGraphique vide = new PionGraphique();
        vide.afficher("");
        JOptionPane.showMessageDialog(null, vide);
    }
}