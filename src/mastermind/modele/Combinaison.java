package mastermind.modele;

import java.util.Random;

public class Combinaison {

    public static final String COULEURS = "RBVJOM";

    private final String code;

    public Combinaison(String code) {
        this.code = code;
    }

    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (COULEURS.indexOf(s.charAt(i)) < 0) {
                return false;
            }
        }
        return true;
    }

    

    

    public String getCode() {
        return code;
    }

    public String couleurA(int position) {
        return String.valueOf(code.charAt(position));
    }

    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replace(" ", "").toUpperCase();
    }

    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (COULEURS.indexOf(s.charAt(i)) < 0) {
                return false;
            }
        }
        return true;
    }

    public static Combinaison tirer(Random hasard) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append(COULEURS.charAt(hasard.nextInt(COULEURS.length())));
        }
        return new Combinaison(sb.toString());
    }
}
