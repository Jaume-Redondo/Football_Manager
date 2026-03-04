package Codi;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Equips {
    private String nom_equip;
    private int any_fundacio;
    private String ciutat;
    private int motivacio;
    private String nom_estadi;
    private String nom_president;
    private ArrayList<Jugador> jugadors;
    private Entrenador entrenador;

    HashMap<String,Integer> taula = new HashMap<>();

    public Equips() {
    }

    public Equips(String nom_equip, int any_fundacio, String ciutat, String nom_estadi, int motivacio, String nom_president) {
        this.nom_equip = nom_equip;
        this.any_fundacio = any_fundacio;
        this.ciutat = ciutat;
        this.nom_estadi = nom_estadi;
        this.motivacio = motivacio;
        this.nom_president = nom_president;
    }

    public String getNom_equip() {
        return nom_equip;
    }

    public void setNom_equip(String nom_equip) {
        this.nom_equip = nom_equip;
    }

    public int getAny_fundacio() {
        return any_fundacio;
    }

    public void setAny_fundacio(int any_fundacio) {
        this.any_fundacio = any_fundacio;
    }

    public String getCiutat() {
        return ciutat;
    }

    public void setCiutat(String ciutat) {
        this.ciutat = ciutat;
    }

    public int getMotivacio() {
        return motivacio;
    }

    public void setMotivacio(int motivacio) {
        this.motivacio = motivacio;
    }

    public String getNom_estadi() {
        return nom_estadi;
    }

    public void setNom_estadi(String nom_estadi) {
        this.nom_estadi = nom_estadi;
    }

    public String getNom_president() {
        return nom_president;
    }

    public void setNom_president(String nom_president) {
        this.nom_president = nom_president;
    }
    
    public double qualitatMitjana(){
        double mitjana = 0;

        for (Jugador jugador: jugadors){
            mitjana += jugador.getPuntuacio();
        }

        return mitjana / jugadors.size();
    }

    public void modificarPresident(String nom_president){
        Scanner sc = new Scanner(System.in);
        System.out.println("Com es diu el nou president?");
        nom_president = sc.nextLine();
    }

    public void destituirEntrenador(){
        // No se puede hacer hasta tener lo de añadir entrenadores por el HashMap

    }
}
