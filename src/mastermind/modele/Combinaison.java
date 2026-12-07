/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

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

    public String getCode() {
        return code;
    }
}
