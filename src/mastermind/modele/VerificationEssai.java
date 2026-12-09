package mastermind.modele;

import java.util.ArrayList;

public class VerificationEssai {

    public static void main(String[] args) {
        ArrayList<Essai> essais = new ArrayList<>();
        essais.add(new Essai(new Combinaison("JJOO"), new Resultat(0, 0)));
        essais.add(new Essai(new Combinaison("RRRR"), new Resultat(2, 0)));
        essais.add(new Essai(new Combinaison("BRRR"), new Resultat(1, 2)));

        // Relire la deuxième ligne
        Essai e = essais.get(1);
        System.out.println(e.getProposition().getCode() + " / "
                + e.getResultat().getBienPlaces() + " / "
                + e.getResultat().getMalPlaces());

        // Parcourir les dix lignes
        for (int i = 0; i < 10; i++) {
            if (i < essais.size()) {
                Essai x = essais.get(i);
                System.out.println((i + 1) + " " + x.getProposition().getCode()
                        + " " + x.getResultat().getBienPlaces()
                        + " " + x.getResultat().getMalPlaces());
            } else {
                System.out.println((i + 1) + " . . . . - -");
            }
        }
    }
}