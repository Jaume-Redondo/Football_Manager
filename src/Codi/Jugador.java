package Codi;

public class Jugador extends Persona {
    private int dorsal;
    private String posicio;
    private int puntuacio;

    public Jugador(){};

    public Jugador(String nom_persona, String cognom, int motivacio, int data_naixement, int sou_anual, int dorsal, String posicio, int puntuacio) {
        super(nom_persona, cognom, motivacio, data_naixement, sou_anual);
        this.dorsal = dorsal;
        this.posicio = posicio;
        this.puntuacio = puntuacio;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public String getPosicio() {
        return posicio;
    }

    public void setPosicio(String posicio) {
        this.posicio = posicio;
    }

    public int getPuntuacio() {
        return puntuacio;
    }

    public void setPuntuacio(int puntuacio) {
        this.puntuacio = puntuacio;
    }


}
