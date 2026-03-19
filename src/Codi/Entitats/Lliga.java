package Codi.Entitats;

import java.util.Scanner;

public class Lliga {
    private String nom_lliga;
    private int quantitat_equips;

    public Lliga() {
    }

    public Lliga(String nom_lliga, int quantitat_equips) {
        this.nom_lliga = nom_lliga;
        this.quantitat_equips = quantitat_equips;
    }

    public String getNom_lliga() {
        return nom_lliga;
    }

    public void setNom_lliga(String nom_lliga) {
        this.nom_lliga = nom_lliga;
    }

    public int getQuantitat_equips() {
        return quantitat_equips;
    }

    public void setQuantitat_equips(int quantitat_equips) {
        this.quantitat_equips = quantitat_equips;
    }

    public void afegirEquip() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Com es diu l'equip?");
        String nom_equip = sc.nextLine();
        System.out.println("En quin any va ser fundat?");
        int any = sc.nextInt();
        System.out.println("De quina ciutat és l'equip?");
        String ciutat = sc.nextLine();
        System.out.println("Quin és el nom del estadi?");
        String estadi = sc.nextLine();
        System.out.println("Quina és la motivació");
        int motivacio = sc.nextInt();
        System.out.println("Com es diu el president?");
        String nom_president = sc.nextLine();

        Equip equips = new Equip(nom_equip, any, ciutat, estadi, motivacio, nom_president);
        System.out.println("Equip afegit correctament: " + nom_equip);
    }

    public void disputarPartits() {

    }

    public void equipMesGolsFavors() {

    }

    public void equipMesGolsContra() {

    }

    public void mostrarClasificacio() {

    }

}
