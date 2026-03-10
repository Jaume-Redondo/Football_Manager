package Codi;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Mercat {

    public static ArrayList<Persona> llegirMercat() {

        ArrayList<Persona> mercat = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/Informacio/mercat_fitxatges.csv"))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] dades = linea.split(";");

                String nom = dades[1];
                String cognom = dades[2];
                int motivacio = Integer.parseInt(dades[4]);
                int sou_anual = Integer.parseInt(dades[5]);

                String[] data_pro = dades[3].split("/");
                int dia = Integer.parseInt(data_pro[0]);
                int mes = Integer.parseInt(data_pro[1]);
                int any = Integer.parseInt(data_pro[2]);
                LocalDate data = LocalDate.of(any,mes,dia);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String data_naixement = data.format(formatter);

                if (dades[0].equals("J")) {

                    int dorsal = Integer.parseInt(dades[6]);
                    String posicio = dades[7];
                    int qualitat = Integer.parseInt(dades[8]);

                    Jugador jugador = new Jugador (nom,cognom,motivacio,data_naixement,sou_anual,dorsal,posicio,qualitat);

                    mercat.add(jugador);
                }
                if (dades[0].equals("E")) {

                    int tornejos_guanyats = Integer.parseInt(dades[6]);
                    boolean seleccionador_nacional = Boolean.parseBoolean(dades[7]);

                    Entrenador entrenador = new Entrenador(nom,cognom,motivacio,data_naixement,sou_anual,tornejos_guanyats,seleccionador_nacional);

                    mercat.add(entrenador);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return mercat;
    }
}