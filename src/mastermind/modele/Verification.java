/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import static mastermind.modele.Combinaison.COULEURS;

/**
 *
 * @author mstar
 */
public class Verification {

    public static void main(String[] args) {
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));
        System.out.println(Combinaison.estValide("r b r v"));
    }

    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return null;
    }
}
