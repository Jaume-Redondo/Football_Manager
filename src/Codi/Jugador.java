package Codi;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.time.LocalDate;

public class Jugador extends Persona {
    private int dorsal;
    private String posicio;
    private int qualitat;

    public Jugador() {
    }

    public Jugador(String nom_persona, String cognom, int motivacio, LocalDate data_naixement, int sou_anual, int dorsal, String posicio, int qualitat,String nomEquip) {
        super(nom_persona, cognom, motivacio, data_naixement, sou_anual,nomEquip);
        this.dorsal = dorsal;
        this.posicio = posicio;
        this.qualitat = qualitat;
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

    public int getQualitat() {
        return qualitat;
    }

    public void setQualitat(int qualitat) {
        this.qualitat = qualitat;
    }


    @Override
    public String toString() {
        return "Jugador:\n" +
                "  Nom: " + nom_persona + "\n" +
                "  Cognom: " + cognom + "\n" +
                "  Data de naixement: " + data_naixement + "\n" +
                "  Motivació: " + motivacio + "\n" +
                "  Sou anual: " + sou_anual + "\n" +
                "  Dorsal: " + dorsal + "\n" +
                "  Posició: " + posicio + "\n" +
                "  Qualitat: " + qualitat;
    }

    @Override
    public void entrenar() {
        canviarDePosicio();
    }

    public void canviarDePosicio() {
        Random rand = new Random();
        int numero = rand.nextInt(100);

        if (numero < 5) {
            String posicioActual = this.getPosicio();
            String novaPosicio;

            do {
                int pos = rand.nextInt(4);
                switch (pos) {
                    case 0:
                        novaPosicio = ("POR");
                        break;
                    case 1:
                        novaPosicio = ("DEF");
                        break;
                    case 2:
                        novaPosicio = ("MIG");
                        break;
                    case 3:
                        novaPosicio = ("DAV");
                        break;
                    default:
                        novaPosicio = posicioActual;
                }
            } while (posicioActual.equals(novaPosicio));

            this.setPosicio(novaPosicio);

            this.setQualitat(this.getQualitat() + 1);

            System.out.println("Canvi de posició! Ara " +this.getNom_persona()+" "+this.getCognom()+ " juga de " + this.getPosicio() + " i la seva qualitat augmenta a " + this.getQualitat());
        }
    }

    public static Jugador buscarJugador(ArrayList<Jugador> jugadors, String nom_jugador) {

        for (Jugador j : jugadors) {

            if (nom_jugador.equalsIgnoreCase(j.getNom_persona())) {
                return j;
            }
        }
        return null;
    }
}
