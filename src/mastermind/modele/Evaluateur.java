/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.Arrays;

/**
 *
 * @author maxim
 */
public class Evaluateur {

    public static void evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;
        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        for (int i = 0; i < 4; i++) {
            char s = secret.COULEURS.charAt(i);
            char p = proposition.COULEURS.charAt(i);

            if (s == p) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;
                resteProposition[Combinaison.COULEURS.indexOf(p)]++;
            }
        }
        
    }
}
