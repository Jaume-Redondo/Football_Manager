package Codi.Operacions;

import Codi.Entitats.Entrenador;
import Codi.Entitats.Jugador;
import Codi.Entitats.Persona;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.time.LocalDate;

/**
 * Classe que gestiona el mercat de fitxatges.
 * Permet llegir els jugadors i entrenadors disponibles per ser fitxats des d'un fitxer CSV.
 */
public class Mercat {

    /**
     * Llegeix el fitxer "mercat_fitxatges.csv" i retorna una llista amb tots els jugadors i entrenadors disponibles al mercat.
     * <p>
     * Cada línia del fitxer ha de tenir el següent format:
     * <ul>
     *     <li>Jugadors (J): J;Nom;Cognom;DataNaixement;Motivacio;Sou;Dorsal;Posicio;Qualitat</li>
     *     <li>Entrenadors (E): E;Nom;Cognom;DataNaixement;Motivacio;Sou;TornejosGuanyats;SeleccionadorNacional</li>
     * </ul>
     *
     * @return ArrayList de Persona amb tots els jugadors i entrenadors disponibles al mercat.
     */
    public static ArrayList<Persona> llegirMercat() {
        String nomEquip = "";

        ArrayList<Persona> mercat = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/Informacio/mercat_fitxatges.csv"))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] dades = linea.split(";");

                String nom = dades[1];
                String cognom = dades[2];


                int motivacio = Integer.parseInt(dades[4]);
                int sou_anual = Integer.parseInt(dades[5]);

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate data_naixement = LocalDate.parse(dades[3], formatter);

                if (dades[0].equals("J")) {

                    int dorsal = Integer.parseInt(dades[6]);
                    String posicio = dades[7];
                    int qualitat = Integer.parseInt(dades[8]);

                    Jugador jugador = new Jugador(nom, cognom, motivacio, data_naixement, sou_anual, dorsal, posicio, qualitat,nomEquip);

                    mercat.add(jugador);
                }
                if (dades[0].equals("E")) {

                    int tornejos_guanyats = Integer.parseInt(dades[6]);
                    boolean seleccionador_nacional = Boolean.parseBoolean(dades[7]);

                    Entrenador entrenador = new Entrenador(nom, cognom, motivacio, data_naixement, sou_anual, tornejos_guanyats, seleccionador_nacional,nomEquip);

                    mercat.add(entrenador);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return mercat;
    }
}