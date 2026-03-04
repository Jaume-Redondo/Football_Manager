package Codi;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Mercat {


    String[] mercat = carregarMercat();

    private static String[] carregarMercat() {
        ArrayList<String> carregarMercat = new ArrayList<String>();

        String[] llistaMercat = carregarMercat();
        int i = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("src/Informacio/mercat_fitxatges.csv"))) {
            String linea;
            while ((linea = br.readLine()) != null && i < llistaMercat.length) {
                llistaMercat[i] = linea;
                i++;
            }
        } catch (IOException e) {
            System.out.println("Error en llegir el fitxer: " + e.getMessage());
        }
        return llistaMercat;

    }
}
