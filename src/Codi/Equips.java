package Codi;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Equips {
    private String nom_equip;
    private int any_fundacio;
    private String ciutat;
    private int motivacio;
    private String nom_estadi;
    private String nom_president;
    private ArrayList<Jugador> jugadors;
    private Entrenador entrenador;

    public Equips(){}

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

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public double qualitatMitjana(){
        double mitjana = 0;

        for (Jugador jugador: jugadors){
            mitjana += jugador.getQualitat();
        }

        return mitjana / jugadors.size();
    }

    public void modificarPresident(String nom_president){
        Scanner sc = new Scanner(System.in);
        System.out.println("Com es diu el nou president?");
        nom_president = sc.nextLine();
        setNom_president(nom_president);
    }

    public void destituirEntrenador(){
        String mercat_entrenador = "E"+";"+ getEntrenador().nom_persona+";"+getEntrenador().data_naixement+";"+getEntrenador().motivacio+";"+getEntrenador().sou_anual+";"+getEntrenador().getTornejos_guanyats()+";"+getEntrenador().isSeleccionador_nacional();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv", true))) {
            bw.write(mercat_entrenador);
            bw.newLine();
        } catch (IOException _) {
        }

        setEntrenador(null);

    }

    public void fitxarPersona(){

    }
}
