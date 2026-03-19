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

        // Fuerza del equipo = media de calidad + media de motivación + factor aleatorio 0-10
        double forçaLocal = equipLocal.qualitatEquip() + equipLocal.motivacioEquip() + rand.nextInt(3);
        double forçaVisitant = equipVisitant.qualitatEquip() + equipVisitant.motivacioEquip() + rand.nextInt(3);

        // Goles proporcionales a la fuerza
        golsLocal = (int)Math.round(forçaLocal / 10);    // ajusta divisor según quieras más/menos goles
        golsVisitant = (int)Math.round(forçaVisitant / 10);

        // Asegurarse de que siempre haya un mínimo de 0 goles
        golsLocal = Math.max(0, golsLocal);
        golsVisitant = Math.max(0, golsVisitant);

        // Actualizar estadísticas en Equip
        equipLocal.setGolsFavor(equipLocal.getGolsFavor() + golsLocal);
        equipLocal.setGolsContra(equipLocal.getGolsContra() + golsVisitant);
        equipVisitant.setGolsFavor(equipVisitant.getGolsFavor() + golsVisitant);
        equipVisitant.setGolsContra(equipVisitant.getGolsContra() + golsLocal);

        // Puntos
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