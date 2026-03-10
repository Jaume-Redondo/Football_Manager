package Codi;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Equips {
    private String nom_equip;
    private int any_fundacio;
    private String ciutat;
    private int motivacio;
    private String nom_estadi;
    private String nom_president;
    private ArrayList<Jugador> jugadors;
    private Entrenador entrenador;

    public Equips(){}

    public Equips(String nom_equip, int any_fundacio, String ciutat, String nom_estadi, int motivacio, String nom_president) {
        this.nom_equip = nom_equip;
        this.any_fundacio = any_fundacio;
        this.ciutat = ciutat;
        this.nom_estadi = nom_estadi;
        this.motivacio = motivacio;
        this.nom_president = nom_president;
        jugadors = new ArrayList<>();
        entrenador = new Entrenador();
    }

    public String getNom_equip() {
        return nom_equip;
    }

    public void setNom_equip(String nom_equip) {
        this.nom_equip = nom_equip;
    }

    public int getAny_fundacio() {
        return any_fundacio;
    }

    public void setAny_fundacio(int any_fundacio) {
        this.any_fundacio = any_fundacio;
    }

    public String getCiutat() {
        return ciutat;
    }

    public void setCiutat(String ciutat) {
        this.ciutat = ciutat;
    }

    public int getMotivacio() {
        return motivacio;
    }

    public void setMotivacio(int motivacio) {
        this.motivacio = motivacio;
    }

    public String getNom_estadi() {
        return nom_estadi;
    }

    public void setNom_estadi(String nom_estadi) {
        this.nom_estadi = nom_estadi;
    }

    public String getNom_president() {
        return nom_president;
    }

    public void setNom_president(String nom_president) {
        this.nom_president = nom_president;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public double qualitatMitjana(){
        double mitjana = 0;

        for (Jugador jugador: jugadors){
            mitjana += jugador.getQualitat();
        }

        return mitjana / jugadors.size();
    }

    public void modificarPresident(String nom_president){
        Scanner sc = new Scanner(System.in);
        System.out.println("Com es diu el nou president?");
        nom_president = sc.nextLine();
        setNom_president(nom_president);
    }

    public void destituirEntrenador(){
        String mercat_entrenador = "E"+";"+ getEntrenador().nom_persona+";"+getEntrenador().data_naixement+";"+getEntrenador().motivacio+
                ";"+getEntrenador().sou_anual+";"+getEntrenador().getTornejos_guanyats()+";"+getEntrenador().isSeleccionador_nacional();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv", true))) {
            bw.write(mercat_entrenador);
            bw.newLine();
        } catch (IOException _) {
        }

        setEntrenador(null);

    }

    public void fitxarPersona(){
        Scanner sc = new Scanner(System.in);
        String resposta="";
        String tipusPersona="";
        while (!resposta.equalsIgnoreCase("entrenador") && !resposta.equalsIgnoreCase("jugador")) {
            System.out.println("Vols fitxar a un entrenador o a un jugador?");
            resposta = sc.nextLine();
        }
        if (resposta.equalsIgnoreCase("entrenador")) {
            tipusPersona = "E";
        } else {
            tipusPersona = "J";
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader("mercado.txt"));
            String linea;
            int contador = 1;

            while ((linea = br.readLine()) != null) {
                String[] personas = linea.split(";");
                if (personas[0].equals(tipusPersona)) {

                    System.out.println(contador + ". " + personas[1] + " " + personas[2] + " " + personas[7] + " " + " |Qualitat: " + personas[8]+ " " +
                            " |Data Naixement: " + personas[3] + " |Preu: " + personas[5]);
                    contador++;
                }

            }
            br.close();
            System.out.println("Escriu el nom de la persona que vols fitxar:");
            int nom = sc.nextInt();
            System.out.println("Has fitxat a: " + nom);

        } catch (IOException e) {
            System.out.println("Error al leer el archivo");
        }
    }

    public static void carregarEquips() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("equips.csv"));
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] equip = linea.split(";");
            Equips e = new Equips(equip[0], Integer.parseInt(equip[1]), equip[2], equip[3], Integer.parseInt(equip[4]), equip[5]);
        }
        br.close();
    }

    public void agregarJugador(Jugador jugador) {
        jugadors.add(jugador);
    }

    public static void cargarJugadores(ArrayList<String> jugadors, ArrayList<Equips> equips) {
        for (String linea : jugadors) {
            String[] dades = linea.split(";");
            String nomEquip = dades[0];
            String nom = dades[1];
            String cognom = dades[2];
            int numero = Integer.parseInt(dades[3]);
            String dataNaixement = dades[4];
            int salari = Integer.parseInt(dades[5]);
            int dorsal = Integer.parseInt(dades[6]);
            String posicio = dades[7];
            int valoracio = Integer.parseInt(dades[8]);

            Jugador jugador = new Jugador(nom, cognom, numero, dataNaixement, salari, dorsal, posicio, valoracio);

            boolean agregat = false;
            for (Equips e : equips) {
                if (e.nom_equip.equals(nomEquip)) {
                    e.agregarJugador(jugador);
                    agregat = true;
                }
            }
            if (!agregat) {
                System.out.println("Equipo no encontrado para jugador: " + nom + " " + cognom);
            }
        }
    }

    public void mostrarJugadores() {
        System.out.println("Jugadores de " + nom_equip + ":");
        for (Jugador j : jugadors) {
            System.out.println(j.nom_persona + " " + j.cognom + " - " + j.getPosicio());
        }
    }


}
