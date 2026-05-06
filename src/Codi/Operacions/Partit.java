package Codi.Operacions;

import Codi.Entitats.Equip;

import java.util.Random;

// hola
// Adios
/**
 * Classe que representa un partit de futbol entre dos equips.
 * Gestiona els gols i actualitza els punts i estadístiques dels equips participants.
 */
public class Partit {
    private Equip equipLocal;
    private Equip equipVisitant;
    private int golsLocal;

    private int golsVisitant;

    public int getGolsLocal() {
        return golsLocal;
    }

    public void setGolsLocal(int golsLocal) {
        this.golsLocal = golsLocal;
    }

    public int getGolsVisitant() {
        return golsVisitant;
    }

    public void setGolsVisitant(int golsVisitant) {
        this.golsVisitant = golsVisitant;
    }

    /**
     * Constructor que crea un partit amb l'equip local i l'equip visitant.
     *
     * @param equipLocal    Equip que juga com a local.
     * @param equipVisitant Equip que juga com a visitant.
     */
    public Partit(Equip equipLocal, Equip equipVisitant) {
        this.equipLocal = equipLocal;
        this.equipVisitant = equipVisitant;

    }

    /**
     * Simula el partit entre els dos equips.
     * Calcula la força de cada equip combinant la qualitat dels jugadors i la motivació de l'equip.
     * Assigna els gols a cada equip de manera aleatòria en funció de la força relativa.
     * Actualitza els punts i els gols a favor i en contra dels equips.
     * Mostra el resultat del partit per consola.
     */
    public void disputar() {
        Random rand = new Random();

        double forçaLocal = equipLocal.qualitatEquip() * 0.6 + equipLocal.motivacioEquip() * 0.4;
        double forçaVisitant = equipVisitant.qualitatEquip() * 0.6 + equipVisitant.motivacioEquip() * 0.4;

        double forçaTotal = forçaLocal + forçaVisitant;

        double ratioLocal = forçaLocal / forçaTotal;
        double ratioVisitant = forçaVisitant / forçaTotal;

        int maxGols = 6;
        golsLocal = (int)Math.round(ratioLocal * maxGols * (0.8 + rand.nextDouble() * 0.4));
        golsVisitant = (int)Math.round(ratioVisitant * maxGols * (0.8 + rand.nextDouble() * 0.4));

        equipLocal.setGolsFavor(equipLocal.getGolsFavor() + golsLocal);
        equipLocal.setGolsContra(equipLocal.getGolsContra() + golsVisitant);
        equipVisitant.setGolsFavor(equipVisitant.getGolsFavor() + golsVisitant);
        equipVisitant.setGolsContra(equipVisitant.getGolsContra() + golsLocal);

        if (golsLocal > golsVisitant) {
            equipLocal.setPunts(equipLocal.getPunts() + 3);
        } else if (golsLocal < golsVisitant) {
            equipVisitant.setPunts(equipVisitant.getPunts() + 3);
        } else {
            equipLocal.setPunts(equipLocal.getPunts() + 1);
            equipVisitant.setPunts(equipVisitant.getPunts() + 1);
        }

        System.out.println("Resultat: " + equipLocal.getNom_equip() + " " + golsLocal +
                " - " + golsVisitant + " " + equipVisitant.getNom_equip());
    }
}