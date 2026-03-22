package Codi.Operacions;

import Codi.Entitats.Equip;

import java.util.Random;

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

    public Partit(Equip equipLocal, Equip equipVisitant) {
        this.equipLocal = equipLocal;
        this.equipVisitant = equipVisitant;

    }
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