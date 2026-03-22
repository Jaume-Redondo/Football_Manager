package Codi.Entitats;

import java.util.ArrayList;

public class Lliga {
    private String nom;
    private int numEquips;
    private ArrayList<Equip> equips;

    public Lliga(String nom, int numEquips) {
        this.nom = nom;
        this.numEquips = numEquips;
        this.equips = new ArrayList<>();
    }

    public void afegirEquip(Equip e) {
        equips.add(e);
    }

    public ArrayList<Equip> getEquips() {
        return equips;
    }

    public String getNom() {
        return nom;
    }
}