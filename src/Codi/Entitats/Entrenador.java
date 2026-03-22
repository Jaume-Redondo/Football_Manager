package Codi.Entitats;

import java.time.LocalDate;

/**
 * Classe que representa un entrenador de futbol.
 * Hereda de la classe Persona i afegeix informació específica d'entrenadors,
 * com els tornejos guanyats i si és seleccionador nacional.
 */

public class Entrenador extends Persona {

    private int tornejos_guanyats;

    private boolean seleccionador_nacional;

    /**
     * Constructor buit per defecte.
     */
    public Entrenador() {
    }

    /**
     * Constructor principal de l'entrenador.
     * * @param nom_persona Nom de l'entrenador.
     * * @param cognom Cognom de l'entrenador.
     * * @param motivacio Nivell de motivació inicial.
     * * @param data_naixement Data de naixement de l'entrenador.
     * * @param sou_anual Sou anual de l'entrenador.
     * * @param tornejos_guanyats Número de tornejos guanyats.
     * * @param seleccionador_nacional Certifica si és seleccionador nacional.
     * * @param nomEquip Nom de l'equip on actualment treballa l'entrenador.
     */
    public Entrenador(String nom_persona, String cognom, int motivacio, LocalDate data_naixement, int sou_anual, int tornejos_guanyats, boolean seleccionador_nacional,String nomEquip) {
        super(nom_persona, cognom, motivacio, data_naixement, sou_anual,nomEquip);
        this.tornejos_guanyats = tornejos_guanyats;
        this.seleccionador_nacional = seleccionador_nacional;
    }

    public int getTornejos_guanyats() {
        return tornejos_guanyats;
    }

    public void setTornejos_guanyats(int tornejos_guanyats) {
        this.tornejos_guanyats = tornejos_guanyats;
    }

    public boolean isSeleccionador_nacional() {
        return seleccionador_nacional;
    }

    public void setSeleccionador_nacional(boolean seleccionador_nacional) {
        this.seleccionador_nacional = seleccionador_nacional;
    }

    /**
     * Retorna una representació en forma de cadena de l'entrenador.
     * Inclou nom, cognom, data de naixement, motivació, sou anual,
     * tornejos guanyats i si és seleccionador nacional.
     * * @return Informació completa de l'entrenador en format String.
     */
    @Override
    public String toString() {
        return "Entrenador: " +
                "Nom = " + nom_persona +
                ", Cognom = " + cognom +
                ", Data de naixement = " + data_naixement +
                ", Motivació = " + motivacio +
                ", Sou anual = " + sou_anual +
                ", Tornejos guanyats = " + tornejos_guanyats +
                ", Es selecionador nacional? = " + seleccionador_nacional;
    }

    @Override
    public void entrenar() {
        incrementarSou();
    }

    /**
     * Mètode que simula l'entrenament de l'entrenador.
     * Augmenta el sou anual amb un increment del 0.5%.
     */
    public void incrementarSou() {
        this.sou_anual = (int) (sou_anual + (sou_anual * (0.5 / 100)));
        System.out.println("Sou anual de " + this.nom_persona + " es de " + sou_anual);
    }
}
