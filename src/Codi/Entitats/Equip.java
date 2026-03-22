package Codi.Entitats;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Classe abstracta que defineix les dades bàsiques d'una persona al sistema (nom, edat, sou).
 * Serveix de base per a Jugadors i Entrenadors.
 */

public class Equip {
    private String nom_equip;

    private int any_fundacio;

    private String ciutat;

    private String nom_estadi;

    private String nom_president;

    private int qualitatEquip;

    private int motivacioEquip;

    private int punts;

    private int golsFavor;

    private int golsContra;

    private ArrayList<Jugador> jugadors;

    private Entrenador entrenador;

    /**
     * Constructor per defecte. Inicialitza la llista de jugadors i un entrenador buit.
     */
    public Equip() {
        this.jugadors = new ArrayList<>();
        this.entrenador = new Entrenador();
    }

    /**
     * Constructor amb nom, any de fundació i ciutat.
     * @param nom_equip Nom de l'equip
     * @param any_fundacio Any de fundació
     * @param ciutat Ciutat del club
     */
    public Equip(String nom_equip, int any_fundacio, String ciutat) {
        this(nom_equip, any_fundacio, ciutat, null, null);
    }

    /**
     * Constructor amb nom, any de fundació, ciutat i nom de l'estadi.
     */
    public Equip(String nom_equip, int any_fundacio, String ciutat, String nom_estadi) {
        this(nom_equip, any_fundacio, ciutat, nom_estadi, null);
    }

    /**
     * Constructor complet amb nom, any, ciutat, estadi i president.
     */
    public Equip(String nom_equip, int any_fundacio, String ciutat, String nom_estadi, String nom_president) {
        this.nom_equip = nom_equip;
        this.any_fundacio = any_fundacio;
        this.ciutat = ciutat;
        this.nom_estadi = nom_estadi;
        this.nom_president = nom_president;
    }

    /**
     * Constructor amb nom, any, ciutat, estadi, motivació i president.
     * Inicialitza la llista de jugadors i l'entrenador.
     */
    public Equip(String nom_equip, int any_fundacio, String ciutat, String nom_estadi, int motivacio, String nom_president) {
        this.nom_equip = nom_equip;
        this.any_fundacio = any_fundacio;
        this.ciutat = ciutat;
        this.nom_estadi = nom_estadi;
        this.motivacioEquip = motivacio;
        this.nom_president = nom_president;
        jugadors = new ArrayList<>();
        entrenador = new Entrenador();
    }

    public ArrayList<Jugador> getJugadors() { return jugadors; }

    public void setJugadors(ArrayList<Jugador> jugadors) { this.jugadors = jugadors; }

    public Entrenador getEntrenador() { return entrenador; }

    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }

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

    public int getQualitatEquip() {
        return qualitatEquip;
    }

    public void setQualitatEquip(int qualitatEquip) {
        this.qualitatEquip = qualitatEquip;
    }

    public int getMotivacioEquip() {
        return motivacioEquip;
    }

    public void setMotivacioEquip(int motivacioEquip) {
        this.motivacioEquip = motivacioEquip;
    }

    public int getPunts() {
        return punts;
    }

    public void setPunts(int punts) {
        this.punts = punts;
    }

    public int getGolsFavor() {
        return golsFavor;
    }

    public void setGolsFavor(int golsFavor) {
        this.golsFavor = golsFavor;
    }

    public int getGolsContra() {
        return golsContra;
    }

    public void setGolsContra(int golsContra) {
        this.golsContra = golsContra;
    }

    /**
     * Calcula la qualitat mitjana de l'equip a partir dels jugadors.
     * @return mitjana de la qualitat dels jugadors, 0 si no hi ha jugadors.
     */
    public double qualitatEquip() {
        if (jugadors.isEmpty()) return 0;
        double mitjana = 0;
        for (Jugador jugador : jugadors) {
            mitjana += jugador.getQualitat();
        }
        return mitjana / jugadors.size();
    }

    /**
     * Calcula la motivació mitjana de l'equip a partir dels jugadors.
     * @return mitjana de la motivació dels jugadors, 0 si no hi ha jugadors.
     */
    public double motivacioEquip() {
        if (jugadors.isEmpty()) return 0;
        double mitjana = 0;
        for (Jugador jugador : jugadors) {
            mitjana += jugador.getMotivacio();
        }
        return mitjana / jugadors.size();
    }

    /**
     * Reinicia els punts i els gols de l'equip.
     */
    public void reiniciarGols() {
        punts=0;
        golsFavor=0;
        golsContra=0;
    }

    /**
     * Permet modificar el president de l'equip a través de la consola.
     */
    public void modificarPresident() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Com es diu el nou president/a de l'equip?");
        String nouPresident = sc.nextLine().trim();

        if (nouPresident.isEmpty()) {
            System.out.println("No s'ha introduït cap nom. Operació cancel·lada.");
            return;
        }

        if (this.nom_president == null || this.nom_president.isEmpty()) {

            this.nom_president = nouPresident;
            System.out.println("S'ha assignat " + nouPresident + " com a president/a de l'equip.");
        } else if (this.nom_president.equalsIgnoreCase(nouPresident)) {

            System.out.println("Atenció: El president/a introduït ja era el mateix: " + this.nom_president);
        } else {

            System.out.println("El president/a anterior era: " + this.nom_president);
            this.nom_president = nouPresident;
            System.out.println("S'ha actualitzat el president/a a: " + this.nom_president);
        }
    }

    /**
     * Destitueix l'entrenador d'un equip i l'afegeix al mercat de fitxatges.
     * @param equipsInicials Llista amb tots els equips.
     * @param entrenadorsInicials Llista amb tots els entrenadors.
     * @param personesMercat Llista amb totes les persones disponibles al mercat.
     */
    public static void destituirEntrenador(ArrayList<Equip> equipsInicials, ArrayList<Entrenador> entrenadorsInicials, ArrayList<Persona> personesMercat) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introdueix el nom de l'equip del qual vols destituir l'entrenador/a:");
        String nomEquip = sc.nextLine();

        Equip equip = Equip.buscarEquip(equipsInicials, nomEquip);
        if (equip == null) {
            System.out.println("No s'ha trobat l'equip \"" + nomEquip + "\".");
            return;
        }

        Entrenador entrenador = equip.getEntrenador();
        if (entrenador == null) {
            System.out.println("Aquest equip no té entrenador/a assignat/a.");
            return;
        }

        System.out.println("Segur que vols destituir l'entrenador/a " + entrenador.getNom_persona() + "? (S/N)");
        String resposta = sc.nextLine();
        if (!resposta.equalsIgnoreCase("S")) {
            System.out.println("Operació cancel·lada.");
            return;
        }

        equip.setEntrenador(null);

        entrenadorsInicials.remove(entrenador);

        // Marcar que ja no té equip
        entrenador.setNomEquip("");

        if (!personesMercat.contains(entrenador)) {
            personesMercat.add(entrenador);
        }

        System.out.println("Entrenador/a " + entrenador.getNom_persona() + " destituït/da correctament i afegit/da al mercat de fitxatges.");
    }

    /**
     * Afegeix un jugador a l'equip.
     * @param jugador Jugador a afegir.
     */
    public void afegirJugador(Jugador jugador) {
        jugadors.add(jugador);
    }

    /**
     * Afegeix un entrenador a l'equip.
     * @param entrenador Entrenador a assignar.
     */
    public void afegirEntrenador(Entrenador entrenador) {
        this.entrenador= entrenador;
    }

    /**
     * Carrega els equips des d'un fitxer CSV.
     * @return llista d'equips carregats.
     * @throws IOException si hi ha un error en la lectura.
     */
    public static ArrayList<Equip> carregarEquips() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("src/Informacio/equips.csv"));
        ArrayList<Equip> equips = new ArrayList<>();
        String linea;

        while ((linea = br.readLine()) != null) {
            String[] dades = linea.split(";");
            Equip e = new Equip(dades[0], Integer.parseInt(dades[1]), dades[2], dades[3], Integer.parseInt(dades[4]), dades[5]);
            equips.add(e);
        }
        br.close();
        return equips;
    }

    /**
     * Carrega els jugadors des d'un fitxer CSV.
     * @return llista de jugadors carregats.
     * @throws IOException si hi ha un error en la lectura.
     */
    public static ArrayList<Jugador> carregarJugadors() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("src/Informacio/jugadors_equips.csv"));
        ArrayList<Jugador> jugadors = new ArrayList<>();
        String linea;


        while ((linea = br.readLine()) != null) {
            String[] dades = linea.split(";");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNaixement = LocalDate.parse(dades[3], formatter);
            Jugador j = new Jugador(dades[0], dades[1], Integer.parseInt(dades[2]), dataNaixement,
                    Integer.parseInt(dades[4]), Integer.parseInt(dades[5]), dades[6], Integer.parseInt(dades[7]),dades[8]);
            jugadors.add(j);
        }
        br.close();
        return jugadors;
    }

    /**
     * Carrega els entrenadors des d'un fitxer CSV.
     * @return llista d'entrenadors carregats.
     * @throws IOException si hi ha un error en la lectura.
     */
    public static ArrayList<Entrenador> carregarEntrenadors() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("src/Informacio/entrenadors_equips.csv"));
        ArrayList<Entrenador> entrenadors = new ArrayList<>();
        String linea;

        while ((linea = br.readLine()) != null) {
            String[] dades = linea.split(";");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNaixement = LocalDate.parse(dades[3], formatter);
            Entrenador e = new Entrenador(dades[0], dades[1], Integer.parseInt(dades[2]), dataNaixement,
                    Integer.parseInt(dades[4]), Integer.parseInt(dades[5]),Boolean.parseBoolean(dades[6]),dades[7]);
            entrenadors.add(e);
        }
        br.close();
        return entrenadors;
    }

    /**
     * Assigna els jugadors als seus respectius equips a partir del fitxer CSV.
     * @param jugadors Llista on es guardaran els jugadors.
     * @param equips Llista d'equips existents.
     * @param fitxerJugadors Fitxer CSV amb la informació dels jugadors.
     * @throws IOException si hi ha un error en la lectura.
     */
    public static void afegirJugadorsEquips(ArrayList<Jugador> jugadors, ArrayList<Equip> equips, String fitxerJugadors) throws IOException {
        jugadors.clear();

        for (Equip e : equips) {
            e.getJugadors().clear();
        }

        BufferedReader br = new BufferedReader(new FileReader(fitxerJugadors));
        String linea;

        while ((linea = br.readLine()) != null) {
            String[] dades = linea.split(";");

            String nomEquip = dades[8];
            String nom = dades[0];
            String cognom = dades[1];
            int motivacio = Integer.parseInt(dades[2]);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNaixement = LocalDate.parse(dades[3], formatter);
            int sou_anual = Integer.parseInt(dades[4]);
            int dorsal = Integer.parseInt(dades[5]);
            String posicio = dades[6];
            int qualitat = Integer.parseInt(dades[7]);

            Jugador jugador = new Jugador(nom, cognom, motivacio, dataNaixement, sou_anual, dorsal, posicio, qualitat, nomEquip);

            boolean agregat = false;
            for (Equip e : equips) {
                if (e.nom_equip.equals(nomEquip)) {
                    e.afegirJugador(jugador);
                    agregat = true;
                    break;
                }
            }
            if (!agregat) {
                System.out.println("Equip no trobat per jugador: " + nom + " " + cognom);
            }
            jugadors.add(jugador);
        }
        br.close();
    }

    /**
     * Assigna els entrenadors als seus respectius equips a partir del fitxer CSV.
     * @param entrenadors Llista on es guardaran els entrenadors.
     * @param equips Llista d'equips existents.
     * @param fitxerEntrenadors Fitxer CSV amb la informació dels entrenadors.
     * @throws IOException si hi ha un error en la lectura.
     */
    public static void afegirEntrenadorsEquips(ArrayList<Entrenador> entrenadors, ArrayList<Equip> equips, String fitxerEntrenadors) throws IOException {
        entrenadors.clear();

        for (Equip e : equips) {
            e.setEntrenador(null);
        }

        BufferedReader br = new BufferedReader(new FileReader(fitxerEntrenadors));
        String linea;

        while ((linea = br.readLine()) != null) {
            String[] dades = linea.split(";");

            String nomEquip = dades[7];
            String nom = dades[0];
            String cognom = dades[1];
            int motivacio = Integer.parseInt(dades[2]);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNaixement = LocalDate.parse(dades[3], formatter);
            int sou_anual = Integer.parseInt(dades[4]);
            int tornejos_guanyats = Integer.parseInt(dades[5]);
            boolean seleccionador_nacional= Boolean.parseBoolean(dades[6]);

            Entrenador entrenador = new Entrenador(nom, cognom, motivacio, dataNaixement, sou_anual, tornejos_guanyats, seleccionador_nacional, nomEquip);

            boolean agregat = false;
            for (Equip e : equips) {
                if (e.nom_equip.equals(nomEquip)) {
                    e.afegirEntrenador(entrenador);
                    agregat = true;
                    break;
                }
            }
            if (!agregat) {
                System.out.println("Equip no trobat per entrenador: " + nom + " " + cognom);
            }
            entrenadors.add(entrenador);
        }
        br.close();
    }

    /**
     * Retorna el nom del fitxer CSV amb els jugadors.
     */
    public static String obtenirFitxerJugadors() {
        return "src/Informacio/jugadors_equips.csv";
    }

    /**
     * Retorna el nom del fitxer CSV amb els entrenadors.
     */
    public static String obtenirFitxerEntrenadors() {
        return "src/Informacio/entrenadors_equips.csv";
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nom equip: ").append(nom_equip).append("\n");
        sb.append("Any fundació: ").append(any_fundacio).append("\n");
        sb.append("Ciutat: ").append(ciutat).append("\n");
        sb.append("Motivació: ").append(motivacioEquip).append("\n");
        sb.append("Nom estadi: ").append(nom_estadi).append("\n");
        sb.append("Nom president: ").append(nom_president).append("\n");
        sb.append("Jugadors: ");

        for (int i = 0; i < jugadors.size(); i++) {
            sb.append(jugadors.get(i).getNom_persona());
            if (i < jugadors.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /**
     * Busca un equip dins d'una llista per nom.
     * @param equips Llista d'equips
     * @param nom_equip Nom de l'equip a cercar
     * @return Equip si existeix, null si no
     */

    public static Equip buscarEquip(ArrayList<Equip> equips, String nom_equip) {

        for (Equip e : equips) {

            if (nom_equip.equalsIgnoreCase(e.getNom_equip())) {
                return e;
            }
        }
        return null;
    }

    /**
     * Permet que l'usuari seleccioni un equip existent per consola.
     * @param equips Llista d'equips
     * @return Equip seleccionat
     */

    public static Equip equipJugador(ArrayList<Equip> equips) {
        Scanner sc = new Scanner(System.in);
        Equip equipBuscat = null;

        do {
            System.out.println("Escriu el nom de l'equip");
            String nom_equip = sc.nextLine();
            equipBuscat = buscarEquip(equips, nom_equip);
            if (equipBuscat == null) {
                System.out.println("Aquest equip no existeix. Torna-ho a provar.");
            }
        } while (equipBuscat == null);

        return equipBuscat;
    }

}