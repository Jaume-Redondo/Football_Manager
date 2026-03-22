package Codi.Entitats;

import java.util.ArrayList;

/**
 * Classe que representa una lliga de futbol.
 * Conté informació bàsica com el nom de la lliga, el nombre d'equips i la llista d'equips participants.
 */
public class Lliga {
    private String nom;
    private int numEquips;
    private ArrayList<Equip> equips;

    /**
     * Constructor per crear una lliga amb un nom i un nombre màxim d'equips.
     * Inicialitza la llista d'equips com a buida.
     * @param nom Nom de la lliga.
     * @param numEquips Nombre màxim d'equips que poden participar.
     */
    public Lliga(String nom, int numEquips) {
        this.nom = nom;
        this.numEquips = numEquips;
        this.equips = new ArrayList<>();
    }

    /**
     * Afegeix un equip a la lliga.
     * @param e Equip que es vol afegir a la lliga.
     */
    public void afegirEquip(Equip e) {
        equips.add(e);
    }

    /**
     * Retorna la llista d'equips participants a la lliga.
     */
    public ArrayList<Equip> getEquips() {
        return equips;
    }

}