package Codi.Entitats;

import java.util.ArrayList;
import java.util.Random;
import java.time.LocalDate;

/**
 * Classe que representa un jugador de futbol.
 * Conté informació bàsica com nom, cognoms, motivació, data de naixement, sou anual, dorsal, posició i qualitat.
 * Hereta de la classe Persona.
 */
public class Jugador extends Persona {
    private int dorsal;
    private String posicio;
    private int qualitat;

    public Jugador() {
    }

    /**
     * Constructor complet per crear un jugador amb totes les dades necessàries.
     * @param nom_persona Nom del jugador.
     * @param cognom Cognom del jugador.
     * @param motivacio Valor de motivació del jugador.
     * @param data_naixement Data de naixement.
     * @param sou_anual Sou anual del jugador.
     * @param dorsal Dorsal del jugador.
     * @param posicio Posició en la que juga.
     * @param qualitat Qualitat del jugador.
     * @param nomEquip Nom de l'equip al qual pertany.
     */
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

    /**
     * Retorna una representació en forma de String de totes les dades del jugador.
     */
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

    /**
     * Mètode que simula l'entrenament del jugador.
     * Actualment, pot provocar un canvi de posició aleatori.
     */
    @Override
    public void entrenar() {
        canviarDePosicio();
    }

    /**
     * Probabilísticament canvia la posició del jugador i incrementa la seva qualitat.
     * La probabilitat és del 5%.
     * Mostra un missatge a la consola quan es produeix el canvi.
     */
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

    /**
     * Cerca un jugador dins d'una llista pel seu nom.
     * @param jugadors Llista de jugadors.
     * @param nom_jugador Nom del jugador a cercar.
     * @return Jugador si existeix, o null si no es troba.
     */
    public static Jugador buscarJugador(ArrayList<Jugador> jugadors, String nom_jugador) {

        for (Jugador j : jugadors) {

            if (nom_jugador.equalsIgnoreCase(j.getNom_persona())) {
                return j;
            }
        }
        return null;
    }
}
