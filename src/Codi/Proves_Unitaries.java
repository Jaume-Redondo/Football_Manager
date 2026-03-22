package Codi;

import Codi.Entitats.Equip;
import Codi.Entitats.Jugador;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class Proves_Unitaries {

    // COMPROVA QUE ES POT AFEGIR UN JUGADOR A UN EQUIP
    @Test
    void testAfegirJugador() {
        Equip equip = new Equip("FC Test", 2000, "Barcelona");
        equip.setJugadors(new ArrayList<>());

        Jugador j = new Jugador(
                "Leo",
                "Messi",
                5,
                LocalDate.of(1987, 6, 24),
                5000000,
                10,
                "DAV",
                95,
                "FC Test"
        );

        equip.afegirJugador(j);

        assertEquals(1, equip.getJugadors().size());
        assertEquals("Leo", equip.getJugadors().get(0).getNom_persona());
        assertTrue(equip.getJugadors().contains(j));
    }

    // COMPROVA QUE EL MÈTODE BUSCAR JUGADOR FUNCIONA
    @Test
    void testBuscarJugador() {
        ArrayList<Jugador> jugadors = new ArrayList<>();

        Jugador j1 = new Jugador(
                "Leo",
                "Messi",
                5,
                LocalDate.of(1987, 6, 24),
                5000000,
                10,
                "DAV",
                95,
                ""
        );

        Jugador j2 = new Jugador(
                "Pedri",
                "González",
                5,
                LocalDate.of(2002, 11, 25),
                3000000,
                8,
                "MIG",
                88,
                ""
        );

        jugadors.add(j1);
        jugadors.add(j2);

        Jugador trobat = Jugador.buscarJugador(jugadors, "Leo");

        assertNotNull(trobat);
        assertEquals("Leo", trobat.getNom_persona());
        assertEquals(10, trobat.getDorsal());
    }

    // COMPROVA QUE EL MÈTODE BUSCAR EQUIP FUNCIONA
    @Test
    void testBuscarEquip() {
        ArrayList<Equip> equips = new ArrayList<>();
        Equip equip = new Equip("FC Test", 2000, "Barcelona");
        equips.add(equip);

        Equip trobat = Equip.buscarEquip(equips, "FC Test");

        assertNotNull(trobat);
        assertEquals("FC Test", trobat.getNom_equip());
        assertEquals("Barcelona", trobat.getCiutat());
    }

    // COMPROVA QUE LA QUALITAT MITJANA DE L'EQUIP ES CALCULA BÉ
    @Test
    void testQualitatMitjanaEquip() {
        Equip equip = new Equip("FC Test", 2000, "Barcelona");
        equip.setJugadors(new ArrayList<>());

        Jugador j1 = new Jugador(
                "Leo",
                "Messi",
                5,
                LocalDate.of(1987, 6, 24),
                5000000,
                10,
                "DAV",
                80,
                "FC Test"
        );

        Jugador j2 = new Jugador(
                "Pedri",
                "González",
                5,
                LocalDate.of(2002, 11, 25),
                3000000,
                8,
                "MIG",
                90,
                "FC Test"
        );

        equip.afegirJugador(j1);
        equip.afegirJugador(j2);

        assertEquals(85.0, equip.qualitatEquip(), 0.01);
        assertTrue(equip.qualitatEquip() > 80);
    }

    // COMPROVA QUE REINICIAR GOLES POSA TOTS ELS VALORS A 0
    @Test
    void testReiniciarGols() {
        Equip equip = new Equip("FC Test", 2000, "Barcelona");
        equip.setPunts(9);
        equip.setGolsFavor(12);
        equip.setGolsContra(5);

        equip.reiniciarGols();

        assertEquals(0, equip.getPunts());
        assertEquals(0, equip.getGolsFavor());
        assertEquals(0, equip.getGolsContra());
    }
}