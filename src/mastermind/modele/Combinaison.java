/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import static mastermind.modele.Verification.normaliser;

/**
 *
 * @author mstar
 */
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
    
}
