package Codi.Entitats;

import java.time.LocalDate;

public class Persona {
    protected String nom_persona;
    protected String cognom;
    protected LocalDate data_naixement;
    protected int motivacio;
    protected int sou_anual;
    protected String nomEquip;

    public Persona() {
    }

    public Persona(String nom_persona, String cognom, int motivacio, LocalDate data_naixement, int sou_anual, String nomEquip) {
        this.nom_persona = nom_persona;
        this.cognom = cognom;
        this.motivacio = motivacio;
        this.data_naixement = data_naixement;
        this.sou_anual = sou_anual;
        this.nomEquip = nomEquip;
    }

    public String getNom_persona() {
        return nom_persona;
    }

    public void setNom_persona(String nom_persona) {
        this.nom_persona = nom_persona;
    }

    public String getCognom() {
        return cognom;
    }

    public void setCognom(String cognom) {
        this.cognom = cognom;
    }

    public LocalDate getData_naixement() {
        return data_naixement;
    }

    public void setData_naixement(LocalDate data_naixement) {
        this.data_naixement = data_naixement;
    }

    public int getMotivacio() {
        return motivacio;
    }

    public void setMotivacio(int motivacio) {
        this.motivacio = motivacio;
    }

    public int getSou_anual() {
        return sou_anual;
    }

    public void setSou_anual(int sou_anual) {
        this.sou_anual = sou_anual;
    }

    public String getNomEquip() {
        return nomEquip;
    }

    public void setNomEquip(String nomEquip) {
        this.nomEquip = nomEquip;
    }

    public void entrenar() {
    }

}
