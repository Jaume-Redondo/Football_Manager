package Codi.Entitats;

import java.time.LocalDate;

/**
 * Classe base que representa una persona dins del sistema.
 * Pot ser un jugador o un entrenador.
 * Conté informació bàsica com nom, cognom, data de naixement, motivació,
 * sou anual i el nom de l'equip al qual està assignat.
 */
public class Persona {
    protected String nom_persona;
    protected String cognom;
    protected LocalDate data_naixement;
    protected int motivacio;
    protected int sou_anual;
    protected String nomEquip;

    /**
     * Constructor per defecte de la classe Persona.
     */
    public Persona() {
    }

    /**
     * Constructor que inicialitza tots els atributs d'una persona.
     *
     * @param nom_persona Nom de la persona.
     * @param cognom Cognom de la persona.
     * @param motivacio Valor de motivació de la persona (0-100).
     * @param data_naixement Data de naixement de la persona.
     * @param sou_anual Sou anual de la persona.
     * @param nomEquip Nom de l'equip al qual està assignada la persona.
     */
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

    /**
     * Mètode que simula una sessió d'entrenament per a la persona.
     * <p>
     * Aquest mètode està pensat per ser sobreescrit per les subclasses (Jugador i Entrenador)
     * i definir com afecta l'entrenament a motivació, posició o sou.
     */
    public void entrenar() {
    }

}
