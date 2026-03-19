package Codi.Entitats;

import java.time.LocalDate;

public class Entrenador extends Persona {
    private int tornejos_guanyats;
    private boolean seleccionador_nacional;

    public Entrenador() {
    }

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

    public void incrementarSou() {
        this.sou_anual = (int) (sou_anual + (sou_anual * (0.5 / 100)));
        System.out.println("Sou anual de " + this.nom_persona + " es de " + sou_anual);
    }
}
