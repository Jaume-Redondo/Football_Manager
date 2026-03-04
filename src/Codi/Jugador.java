package Codi;

import java.util.Random;

public class Jugador extends Persona {
    private int dorsal;
    private String posicio;
    private int puntuacio;

    public Jugador() {}

    public Jugador (String nom_persona, String cognom, int motivacio, int data_naixement, int sou_anual, int dorsal, String posicio, int puntuacio) {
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

    public void canviarDePosicio(){
        Random rand = new Random();
        int numero = rand.nextInt(100);
        if(numero<5){
            String posicioActual = this.getPosicio();
            String novaPosicio = "";
            do {
                int pos = rand.nextInt(4);
                switch(numero){
                    case 0:
                        this.setPosicio("POR");
                        break;
                    case 1:
                        this.setPosicio("DEF");
                        break;
                    case 2:
                        this.setPosicio("MIG");
                        break;
                    case 3:
                        this.setPosicio("DAV");
                        break;
                }
            }while(posicioActual.equals(novaPosicio));
            this.setPosicio(novaPosicio);
            this.setPuntuacio(this.getPuntuacio()+1);
            System.out.println("Canvi de posició! Ara juga de " + this.getPosicio() + " i la seva qualitat augmenta a " + this.getPuntuacio() );
        }
    }

}
