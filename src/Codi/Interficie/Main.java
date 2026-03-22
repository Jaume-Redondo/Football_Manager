package Codi.Interficie;

import Codi.Entitats.Entrenador;
import Codi.Entitats.Equip;
import Codi.Entitats.Jugador;
import Codi.Entitats.Persona;
import Codi.Operacions.Mercat;
import Codi.Operacions.Partit;
import Codi.Entitats.Lliga;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import static Codi.Entitats.Equip.destituirEntrenador;

/**
 * Classe principal del programa Politècnics Football Manager.
 * Gestiona el menú principal, la càrrega de dades i les operacions
 * entre equips, jugadors i entrenadors.
 * * @author Jaume Redondo - Marc Diaz
 * @version 1.0
 */
public class Main {

    /**
     * Punt d'entrada del programa. Inicialitza les dades des dels fitxers
     * i gestiona el bucle principal segons el tipus d'usuari (admin o gestor).
     */
    public static void main(String[] args) throws IOException {

        ArrayList<Equip> equipsInicials = Equip.carregarEquips();
        ArrayList<Jugador> jugadorsInicials = Equip.carregarJugadors();
        ArrayList<Entrenador> entrenadorsInicials = Equip.carregarEntrenadors();
        ArrayList<Persona> personesMercat = Mercat.llegirMercat();
        Equip.afegirJugadorsEquips(jugadorsInicials, equipsInicials, Equip.obtenirFitxerJugadors());
        Equip.afegirEntrenadorsEquips(entrenadorsInicials, equipsInicials, Equip.obtenirFitxerEntrenadors());

        Scanner sc = new Scanner(System.in);
        String login = "";
        boolean sortir = true;


        login = tipusLogin(login);

        System.out.println("Welcome to Politècnics Football Manager:");

        do {
            menu(login);
            int opcio = sc.nextInt();

            if (opcio == 0) {
                sortir = false;
            }

            if (login.equalsIgnoreCase("admin")) {
                switch (opcio) {
                    case 1:
                        classificacioLligaActual(equipsInicials);
                        break;
                    case 2:
                        altaEquip(equipsInicials);
                        break;
                    case 3:
                        altaPersona(personesMercat);
                        break;
                    case 4:
                        consultarDadesEquips(equipsInicials);
                        break;
                    case 5:
                        consultarDadesJugador(equipsInicials,jugadorsInicials);
                        break;
                    case 6:
                        disputarNovaLliga(equipsInicials);
                        break;
                    case 7:
                        entrenarMercat(personesMercat);
                        break;
                    case 8:
                        desarDadesEquips(equipsInicials, jugadorsInicials, entrenadorsInicials,personesMercat);
                        break;
                    case 9:
                        disputarLliga(equipsInicials);
                        break;
                }
            } else {
                switch (opcio) {
                    case 1:
                        classificacioLligaActual(equipsInicials);
                        break;
                    case 2:
                        submenuManager();
                        opcio = sc.nextInt();
                        switch (opcio) {
                            case 1:
                                donarBaixaEquip(equipsInicials,jugadorsInicials,entrenadorsInicials,personesMercat);
                                break;
                            case 2:
                                modificarPresident(equipsInicials);
                                break;
                            case 3:
                                destituirEntrenador(equipsInicials, entrenadorsInicials, personesMercat);
                                break;
                            case 4:
                                //falta
                                fitxarPersona(equipsInicials,jugadorsInicials,entrenadorsInicials,personesMercat);
                                break;
                        }
                        break;
                    case 3:
                        consultarDadesEquips(equipsInicials);
                        break;
                    case 4:
                        consultarDadesJugador(equipsInicials, jugadorsInicials);
                        break;
                    case 5:
                        transferirJugador(equipsInicials, jugadorsInicials);
                        break;
                    case 6:
                        desarDadesEquips(equipsInicials, jugadorsInicials, entrenadorsInicials,personesMercat);
                        break;
                    case 7:
                        disputarLliga(equipsInicials);
                        break;
                }
            }
        } while (sortir);
    }


    /**
     * Permet moure un jugador d'un equip a un altre de la lliga.
     * * @param equipsInicials Llista de tots els equips disponibles.
     * @param jugadorsInicials Llista de tots els jugadors del sistema.
     */
    private static void transferirJugador(ArrayList<Equip> equipsInicials, ArrayList<Jugador> jugadorsInicials) {
        Scanner sc = new Scanner(System.in);
        System.out.println("De quin equip és el jugador que vols transferir?");
        String nom_equip = sc.nextLine();
        boolean existeixEquip;
        boolean existeixSegonEquip;
        boolean existeixJugador;

        do {
            existeixEquip = false;
            for (Equip e : equipsInicials) {

                if (nom_equip.equalsIgnoreCase(e.getNom_equip())) {
                    existeixEquip = true;

                    System.out.println("Jugadors del club " + e.getNom_equip() + ":");
                    for (Jugador j : e.getJugadors()) {
                        System.out.println(j.getNom_persona());
                    }

                    do {
                        System.out.println("Quin jugador vols transferir?");
                        String nom_jugador = sc.nextLine();
                        existeixJugador = false;
                        Jugador jugadorTransferir = null;
                        Equip equipDesti = null;

                        for (Jugador j : e.getJugadors()) {
                            if (nom_jugador.equalsIgnoreCase(j.getNom_persona())) {
                                existeixJugador = true;
                                jugadorTransferir = j;

                                do {
                                    System.out.println("A quin equip el vols transferir?");
                                    String nomSegonEquip = sc.nextLine();
                                    existeixSegonEquip = false;

                                    for (Equip equip : equipsInicials) {

                                        if (nomSegonEquip.equalsIgnoreCase(equip.getNom_equip())) {
                                            existeixSegonEquip = true;
                                            equipDesti = equip;
                                        }
                                    }

                                    if (!existeixSegonEquip) {
                                        System.out.println("No s'ha trobat l'equip \"" + nomSegonEquip + "\". Torna-ho a intentar.");
                                    }

                                } while (!existeixSegonEquip);
                            }
                        }

                        if (jugadorTransferir != null) {
                            e.getJugadors().remove(jugadorTransferir);
                            equipDesti.getJugadors().add(jugadorTransferir);
                            jugadorTransferir.setNomEquip((equipDesti.getNom_equip()));
                        }

                        if (!existeixJugador) {
                            System.out.println("No s'ha trobat al Jugador \"" + nom_jugador + "\". Torna-ho a intentar.");
                        }

                    } while (!existeixJugador);
                }
            }

            if (!existeixEquip) {
                System.out.println("No s'ha trobat l'equip \"" + nom_equip + "\". Torna-ho a intentar.");
                nom_equip = sc.nextLine();
            }

        } while (!existeixEquip);
    }

    /**
     * Pregunta a l'usuari quin tipus d'accés vol (admin o gestor).
     * * @param login Cadena buida per omplir.
     * @return El tipus de login escollit ("admin" o "gestor").
     */
    private static String tipusLogin(String login) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hola! Escull que tipus d'usuaris vols (admin o gestor)");
        while (true) {
            login = sc.nextLine();
            if (login.equalsIgnoreCase("gestor") || login.equalsIgnoreCase("admin")) {
                return login;
            }
            System.out.println("Opció no vàlida. Escriu admin o gestor");
        }
    }

    /**
     * Mostra per pantalla les opcions del menú principal segons el rol de l'usuari.
     * * @param login El rol de l'usuari actual.
     */
    private static void menu(String login) {
        System.out.println("Menú inicial:");
        System.out.println("-------------------------------------------------------");
        System.out.println("1- Veure classificació lliga actual");

        if (login.equalsIgnoreCase("admin")) {
            System.out.println("2- Donar d'alta equip");
            System.out.println("3- Donar d'alta jugador/a o entrenador/a");
            System.out.println("4- Consultar dades equip");
            System.out.println("5- Consultar dades jugador/a equip");
            System.out.println("6- Disputar nova lliga");
            System.out.println("7- Realitzar sessió entrenament (del mercat fitxatges)");
            System.out.println("8- Desar dades equips");
            System.out.println("9- Disputar partits ");
            System.out.println("0- Sortir");
            System.out.println("-------------------------------------------------------");

        } else {
            System.out.println("2- Gestionar el meu equip");
            System.out.println("3- Consultar dades equip");
            System.out.println("4- Consultar dades jugador/a equip");
            System.out.println("5- Transferir jugador/a");
            System.out.println("6- Desar dades equips");
            System.out.println("7- Disputar partits ");
            System.out.println("0- Sortir");
            System.out.println("-------------------------------------------------------");

        }
        System.out.println("Escull una opcio pel seu número ");
    }

    /**
     * Mostra el submenú específic per a la gestió d'un equip (Manager).
     */
    private static void submenuManager() {
        System.out.println("Team Manager:");
        System.out.println("-------------------------------------------------------");
        System.out.println("1- Donar de baixa l'equip");
        System.out.println("2- Modificar president/a");
        System.out.println("3- Destituir entrenador/a");
        System.out.println("4- Fitxar jugador/a o entrenador/a");
        System.out.println("0- Sortir");
        System.out.println("-------------------------------------------------------");
        System.out.println("Escull una opcio pel seu número ");
    }

    /**
     * Mostra la taula de classificació ordenada per punts i diferència de gols.
     * * @param equips La llista d'equips a classificar.
     */
    private static void classificacioLligaActual(ArrayList<Equip> equips) {
        // Ordenar por puntos descendentes, si empate por goles a favor - goles en contra
        equips.sort((e1, e2) -> {
            int cmp = Integer.compare(e2.getPunts(), e1.getPunts());
            if (cmp != 0) return cmp;
            int gd1 = e1.getGolsFavor() - e1.getGolsContra();
            int gd2 = e2.getGolsFavor() - e2.getGolsContra();
            return Integer.compare(gd2, gd1); // desempate por diferencia de goles
        });

        System.out.println("CLASSIFICACIÓ DE LA LLIGA:");
        System.out.printf("%-20s %-6s %-6s %-6s %-6s\n", "Equip", "Punts", "GF", "GC", "GD");
        for (Equip e : equips) {
            int gd = e.getGolsFavor() - e.getGolsContra();
            System.out.printf("%-20s %-6d %-6d %-6d %-6d\n", e.getNom_equip(), e.getPunts(),
                    e.getGolsFavor(), e.getGolsContra(), gd);
        }
    }

    /**
     * Formulari per crear un nou equip i afegir-lo a la llista global.
     * * @param equips Llista on s'afegirà el nou equip.
     */
    private static void altaEquip(ArrayList<Equip> equips) {
        Scanner sc = new Scanner(System.in);
        String nom_equip;
        int any = 0;
        boolean existeix;
        boolean valid = false;
        boolean estadiX = true;
        boolean presidentX = true;
        String estadi = "";
        String president = "";

        do {
            existeix = false;

            System.out.println("Nom complet de l'equip: ");
            nom_equip = sc.nextLine();

            for (Equip e : equips) {
                if (nom_equip.equalsIgnoreCase(e.getNom_equip())) {
                    System.out.println("Aquest equip ja existeix  \n");
                    existeix = true;
                    break;
                }
            }

        } while (existeix);

        while (!valid) {
            System.out.println("Any de fundació: ");
            String input = sc.nextLine();
            try {
                any = Integer.parseInt(input);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Escriu un número");
            }
        }

        System.out.println("Nom de la ciutat ");
        String nom_ciutat = sc.nextLine();

        System.out.println("Vols posar el nom de l'estadi? (S/N) ");
        do {
            String opcio_estadi = sc.nextLine();
            if (opcio_estadi.equalsIgnoreCase("S")) {
                System.out.println("Nom de l'estadi ");
                estadi = sc.nextLine();
                break;
            } else if (opcio_estadi.equalsIgnoreCase("N")) {
                estadiX = false;
                break;
            } else {
                System.out.println("Opció no vàlida, escriu S o N");
            }
        } while (true);

        System.out.println("Vols posar el nom del president (S/N) ");
        do {
            String opcio_president = sc.nextLine();
            if (opcio_president.equalsIgnoreCase("S")) {
                System.out.println("Nom del president ");
                president = sc.nextLine();
                break;
            } else if (opcio_president.equalsIgnoreCase("N")) {
                presidentX = false;
                break;
            } else {
                System.out.println("Opció no vàlida, escriu S o N");
            }
        } while (true);

        Equip nouEquip;

        String estadiFinal = estadiX ? estadi : null;
        String presidentFinal = presidentX ? president : null;

        nouEquip = new Equip(nom_equip, any, nom_ciutat, estadiFinal, presidentFinal);

        equips.add(nouEquip);

        System.out.println("Equip creat correctament! \n");
    }

    /**
     * Crea un nou Jugador o Entrenador, el guarda al mercat i l'escriu al fitxer CSV.
     * * @param personesMercat Llista de persones que no tenen equip.
     */
    private static void altaPersona(ArrayList<Persona> personesMercat) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        LocalDate data = null;
        LocalDate data_naixement;
        boolean valid = false;
        int anyActual = LocalDate.now().getYear();
        int anyMinim = anyActual - 16;
        String posicio= "";
        String opcio = "";
        boolean seleccionador_nacional;
        String nomEquip = "";

        while (!opcio.equalsIgnoreCase("jugador") && !opcio.equalsIgnoreCase("entrenador")) {

            System.out.println("Vols donar d'alta un jugador o un entrenador? ");
            opcio = sc.nextLine();
        }
        opcio = opcio.toLowerCase();

        System.out.println("Nom " + opcio);
        String nom = sc.nextLine();
        System.out.println("Cognom " + opcio);
        String cognom = sc.nextLine();

        while (data == null) {
            int dia = 0;
            int mes = 0;
            int any = 0;

            while (!valid) {
                System.out.println("Dia de naixement " + opcio);
                String input = sc.nextLine();
                try {
                    dia = Integer.parseInt(input);
                    if (dia >= 1 && dia <= 31) {
                        valid = true;
                    } else {
                        System.out.println("El dia ha de ser entre 1 i 31");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Escriu un número");
                }
            }
            valid = false;

            while (!valid) {
                System.out.println("Mes de naixement " + opcio);
                String input = sc.nextLine();
                try {
                    mes = Integer.parseInt(input);
                    if (mes >= 1 && mes <= 12) {
                        valid = true;
                    } else {
                        System.out.println("Escriu un número vàlid per al mes");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Escriu un número");
                }
            }
            valid = false;

            while (!valid) {
                System.out.println("Any de naixement " + opcio);
                String input = sc.nextLine();
                try {
                    any = Integer.parseInt(input);
                    if (any <= anyMinim && any >= 1900) {
                        valid = true;
                    } else if (any > anyMinim) {
                        System.out.println("El jugador ha de tenir mínim 16 anys");
                    } else {
                        System.out.println("Escriu un any vàlid (1900 o més recent)");
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Escriu un número");
                }
            }

            valid = false;

            try {

                data = LocalDate.of(any, mes, dia);
            } catch (DateTimeException e) {
                System.out.println("Data no vàlida. Has posat una combinació que no pot ser possible");
            }

        }
        data_naixement = data;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Sou anual (numero sencer)");
        int sou_anual = sc.nextInt();
        int motivacio = 5;

        if (opcio.equalsIgnoreCase("jugador")) {
            System.out.println("Dorsal jugador ");
            int dorsal = sc.nextInt();
            sc.nextLine();

            while (!posicio.equalsIgnoreCase("POR") &&
                   !posicio.equalsIgnoreCase("DEF") &&
                   !posicio.equalsIgnoreCase("MIG") &&
                   !posicio.equalsIgnoreCase("DAV")) {

                System.out.println("Posició jugador (POR, DEF, MIG, DAV) ");
                posicio = sc.nextLine();
            }
            posicio = posicio.toUpperCase();

            int qualitat = rand.nextInt(71) + 30;

            Jugador j = new Jugador(nom, cognom, motivacio, data_naixement, sou_anual, dorsal, posicio, qualitat, nomEquip);

            personesMercat.add(j);

            String mercat_jugador = "J" + ";" + nom + ";" + cognom + ";" + data_naixement.format(formatter) + ";" + motivacio + ";" + sou_anual + ";" + dorsal + ";" + posicio + ";" + qualitat;

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv", true))) {
                bw.newLine();
                bw.write(mercat_jugador);
            } catch (IOException _) {
            }

        } else {
            System.out.println("Quants tornejos ha guanyat?");
            int tornejos_guanyats = sc.nextInt();


            String resposta;
            do {
                System.out.println("Es seleccionador nacional? (S/N)");
                resposta = sc.nextLine();
                if (resposta.equalsIgnoreCase("S")) {
                    seleccionador_nacional = true;
                    break;
                } else if (resposta.equalsIgnoreCase("N")) {
                    seleccionador_nacional = false;
                    break;
                } else {
                    System.out.println("Aquesta no es una opció valida");
                }
            } while (true);

            Entrenador e = new Entrenador(nom, cognom, motivacio, data_naixement, sou_anual, tornejos_guanyats, seleccionador_nacional, nomEquip);

            personesMercat.add(e);

            String mercat_entrenador = "E" + ";" + nom + ";" + cognom + ";" + data_naixement.format(formatter) + ";" + sou_anual + ";" + tornejos_guanyats + ";" + seleccionador_nacional;

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv", true))) {
                bw.newLine();
                bw.write(mercat_entrenador);
            } catch (IOException _) {
            }
        }
    }

    /**
     * Busca i mostra la informació detallada d'un jugador d'un equip concret.
     * * @param equipsInicials Llista d'equips per buscar.
     * @param jugadorsInicials Llista de jugadors per obtenir les dades.
     */
    private static void consultarDadesJugador(ArrayList<Equip> equipsInicials, ArrayList<Jugador> jugadorsInicials) {
        Scanner sc = new Scanner(System.in);

        Equip equipJugador = Equip.equipJugador(equipsInicials);
        System.out.println("Has seleccionat l'equip: " + equipJugador.getNom_equip());

        System.out.println("Jugadors del club " + equipJugador.getNom_equip() + ":");
        for (Jugador j : equipJugador.getJugadors()) {
            System.out.println(j.getNom_persona());
        }

        Jugador jugadorBuscat = null;
        do {
            System.out.println("Quin jugador vols consultar?");
            String nom_jugador = sc.nextLine();
            jugadorBuscat = Jugador.buscarJugador(jugadorsInicials, nom_jugador);
            if (jugadorBuscat == null) {
                System.out.println("Aquest jugador no existeix. Torna-ho a provar.");
            }
        } while (jugadorBuscat == null);

        System.out.println(jugadorBuscat.toString());
        System.out.println("\n");
    }

    /**
     * Mostra tota la informació d'un equip (estadi, president, etc.).
     * * @param equipsInicials Llista d'equips on buscar.
     */
    private static void consultarDadesEquips(ArrayList<Equip> equipsInicials) {
        Scanner sc = new Scanner(System.in);
        String nom_equip;
        boolean existeixEquip;

        do {
            System.out.println("Quin equip vols consultar?");
            nom_equip = sc.nextLine();
            existeixEquip = false;

            for (Equip e : equipsInicials) {
                if (nom_equip.equalsIgnoreCase(e.getNom_equip())) {
                    System.out.println(e.toString());
                    existeixEquip = true;
                }
            }
            System.out.println("\n");

            if (!existeixEquip) {
                System.out.println("No s'ha trobat l'equip \"" + nom_equip + "\". Torna-ho a intentar.");
            }

        } while (!existeixEquip);
    }

    /**
     * Crea una nova lliga, afegeix equips i simula tots els partits entre ells.
     * * @param equipsInicials Equips disponibles per participar-hi.
     */
    private static void disputarNovaLliga(ArrayList<Equip> equipsInicials) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nom de la nova lliga:");
        String nomLliga = sc.nextLine();

        System.out.println("Quants equips participen?");
        int numEquips = sc.nextInt();
        sc.nextLine();

        if (numEquips > equipsInicials.size()) {
            System.out.println("No hi ha tants equips disponibles.");
            return;
        }

        Lliga lliga = new Lliga(nomLliga, numEquips);

        while (lliga.getEquips().size() < numEquips) {
            System.out.println("Introdueix el nom d'un equip:");
            String nomEquip = sc.nextLine();

            Equip e = Equip.buscarEquip(equipsInicials, nomEquip);

            if (e == null) {
                System.out.println("Equip no trobat.");
                continue;
            }

            if (lliga.getEquips().contains(e)) {
                System.out.println("Aquest equip ja està afegit.");
                continue;
            }

            lliga.afegirEquip(e);
            System.out.println("Equip afegit!");
        }

        for (Equip e : lliga.getEquips()) {
            e.reiniciarGols();
        }

        System.out.println("\n--- DISPUTANT LLIGA ---\n");

        ArrayList<Equip> equips = lliga.getEquips();

        for (int i = 0; i < equips.size(); i++) {
            for (int j = i + 1; j < equips.size(); j++) {

                Partit p = new Partit(equips.get(i), equips.get(j));
                p.disputar();
            }
        }

        System.out.println("\n--- CLASSIFICACIÓ FINAL ---\n");
        classificacioLligaActual(equips);
    }

    /**
     * Millora les estadístiques de les persones que estan al mercat de fitxatges.
     * * @param personesMercat Llista de persones lliures.
     */
    private static void entrenarMercat(ArrayList<Persona> personesMercat) {
        for (Persona p : personesMercat) {
            p.entrenar();
        }
    }

    /**
     * Guarda l'estat actual de jugadors, entrenadors, equips i mercat als fitxers CSV corresponents.
     * * @param equipsInicials Llista d'equips.
     * @param jugadorsInicials Llista de jugadors.
     * @param entrenadorsInicials Llista d'entrenadors.
     * @param personesMercat Llista de persones al mercat.
     */
    private static void desarDadesEquips(ArrayList<Equip> equipsInicials, ArrayList<Jugador> jugadorsInicials, ArrayList<Entrenador> entrenadorsInicials, ArrayList<Persona> personesMercat) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/jugadors_equips.csv"))) {
            for (Jugador j : jugadorsInicials) {
                String lineaJugador = j.getNom_persona() + ";" + j.getCognom() + ";" + j.getMotivacio() + ";" +
                        j.getData_naixement().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ";" +
                        j.getSou_anual() + ";" + j.getDorsal() + ";" + j.getPosicio() + ";" + j.getQualitat() + ";" + j.getNomEquip();
                bw.write(lineaJugador);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/entrenadors_equips.csv"))) {
            for (Entrenador ent : entrenadorsInicials) {
                String lineaEntrenador = ent.getNom_persona() + ";" + ent.getCognom() + ";" + ent.getMotivacio() + ";" +
                        ent.getData_naixement().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ";" +
                        ent.getSou_anual() + ";" + ent.getTornejos_guanyats() + ";" +
                        ent.isSeleccionador_nacional() + ";" + ent.getNomEquip();
                bw.write(lineaEntrenador);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/equips.csv"))) {
            for (Equip equ : equipsInicials) {
                String lineaEquip = equ.getNom_equip() + ";" + equ.getAny_fundacio() + ";" + equ.getCiutat() + ";" +
                        equ.getNom_estadi() + ";" + equ.getMotivacioEquip() + ";" + equ.getNom_president();
                bw.write(lineaEquip);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        for (Jugador j : jugadorsInicials) {
            if (j.getNomEquip().equalsIgnoreCase("") && !personesMercat.contains(j)) {
                personesMercat.add(j);
            }
        }

        for (Entrenador e : entrenadorsInicials) {
            if (e.getNomEquip().equalsIgnoreCase("") && !personesMercat.contains(e)) {
                personesMercat.add(e);
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv"))) {
            for (Persona p : personesMercat) {
                if (p instanceof Jugador) {
                    Jugador j = (Jugador) p;
                    bw.write("J;" + j.getNom_persona() + ";" + j.getCognom() + ";" + j.getMotivacio() + ";" +
                            j.getData_naixement().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ";" +
                            j.getSou_anual() + ";" + j.getDorsal() + ";" + j.getPosicio() + ";" + j.getQualitat() + ";" +
                            j.getNomEquip());
                    bw.newLine();
                } else if (p instanceof Entrenador) {
                    Entrenador e = (Entrenador) p;
                    bw.write("E;" + e.getNom_persona() + ";" + e.getCognom() + ";" + e.getMotivacio() + ";" +
                            e.getData_naixement().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ";" +
                            e.getSou_anual() + ";" + e.getTornejos_guanyats() + ";" + e.isSeleccionador_nacional() + ";" +
                            e.getNomEquip());
                    bw.newLine();
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        System.out.println("Dades desades correctament!");
    }

    /**
     * Elimina un equip del sistema i mou tots els seus integrants al mercat de fitxatges.
     * * @param equipsInicials Llista d'equips.
     * @param jugadorsInicials Llista de jugadors.
     * @param entrenadorsInicials Llista d'entrenadors.
     * @param personesMercat Llista del mercat on aniran els membres de l'equip eliminat.
     */
    private static void donarBaixaEquip(ArrayList<Equip> equipsInicials,ArrayList<Jugador> jugadorsInicials,ArrayList<Entrenador> entrenadorsInicials, ArrayList<Persona> personesMercat) {

        Scanner sc = new Scanner(System.in);
            System.out.println("Introdueix el nom de l'equip a donar de baixa:");
            String nomEquip = sc.nextLine();

            Equip equipAEliminar = null;

            for (Equip e : equipsInicials) {
                if (e.getNom_equip().equalsIgnoreCase(nomEquip)) {
                    System.out.println("Segur que vols eliminar " + nomEquip + "? (S/N)");
                    String resposta = sc.nextLine();
                    if (resposta.equalsIgnoreCase("S")) {
                        equipAEliminar = e;
                    } else {
                        System.out.println("Operació cancel·lada.");
                    }
                    break;
                }
            }

            if (equipAEliminar != null) {

                ArrayList<Jugador> jugadorsTemp = new ArrayList<>(equipAEliminar.getJugadors());

                for (Jugador j : jugadorsTemp) {
                    j.setNomEquip("");
                    personesMercat.add(j);
                    jugadorsInicials.remove(j);

                    System.out.println("Jugador " + j.getNom_persona() + " mogut al mercat.");
                }

                Entrenador en = equipAEliminar.getEntrenador();
                if (en != null) {
                    en.setNomEquip("");
                    personesMercat.add(en);
                    entrenadorsInicials.remove(en);

                    System.out.println("Entrenador " + en.getNom_persona() + " mogut al mercat.");
                }

                equipAEliminar.getJugadors().clear();
                equipAEliminar.setEntrenador(null);

                equipsInicials.remove(equipAEliminar);

                System.out.println("Equip " + nomEquip + " eliminat correctament.");

            } else {
                System.out.println("No s'ha trobat l'equip o operació cancel·lada.");
            }
        }

    /**
     * Permet canviar el nom del president d'un equip seleccionat.
     * * @param equipsInicials Llista d'equips.
     */
    private static void modificarPresident(ArrayList<Equip> equipsInicials) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introdueix el nom de l'equip del qual vols modificar el president/a:");
        String nomEquip = sc.nextLine();

        Equip equipSeleccionat = Equip.buscarEquip(equipsInicials, nomEquip);

        if (equipSeleccionat != null) {
            equipSeleccionat.modificarPresident();
        } else {
            System.out.println("No s'ha trobat l'equip \"" + nomEquip + "\".");
        }
    }

    /**
     * Gestiona el procés de fitxar algú del mercat per incorporar-lo a un equip.
     * * @param equipsInicials Llista d'equips.
     * @param jugadorsInicials Llista de jugadors.
     * @param entrenadorsInicials Llista d'entrenadors.
     * @param personesMercat Llista del mercat d'on sortirà la persona.
     */
    private static void fitxarPersona(ArrayList<Equip> equipsInicials,ArrayList<Jugador> jugadorsInicials,ArrayList<Entrenador> entrenadorsInicials,ArrayList<Persona> personesMercat)  {

        Scanner sc = new Scanner(System.in);

        System.out.println("Vols fitxar un jugador o un entrenador? (J/E)");
        String tipus = sc.nextLine();

        boolean esJugador = tipus.equalsIgnoreCase("J");
        boolean esEntrenador = tipus.equalsIgnoreCase("E");

        if (!esJugador && !esEntrenador) {
            System.out.println("Opció no vàlida.");
            return;
        }

        ArrayList<Persona> disponibles = new ArrayList<>();

        System.out.println("Persones disponibles al mercat:");
        for (Persona p : personesMercat) {
            if ((esJugador && p instanceof Jugador) ||
                    (esEntrenador && p instanceof Entrenador)) {

                System.out.println("- " + p.getNom_persona());
                disponibles.add(p);
            }
        }

        if (disponibles.isEmpty()) {
            System.out.println("No hi ha persones disponibles d'aquest tipus.");
            return;
        }

        System.out.println("Qui vols fitxar?");
        String nomSeleccionat = sc.nextLine();

        Persona seleccionat = null;
        for (Persona p : disponibles) {
            if (p.getNom_persona().equalsIgnoreCase(nomSeleccionat)) {
                seleccionat = p;
                break;
            }
        }

        if (seleccionat == null) {
            System.out.println("No s'ha trobat la persona.");
            return;
        }

        System.out.println("A quin equip el vols afegir?");
        String nomEquip = sc.nextLine();

        Equip equip = Equip.buscarEquip(equipsInicials, nomEquip);
        if (equip == null) {
            System.out.println("No s'ha trobat l'equip.");
            return;
        }

        seleccionat.setNomEquip(equip.getNom_equip());

        if (seleccionat instanceof Jugador) {
            Jugador j = (Jugador) seleccionat;
            equip.afegirJugador(j);
            jugadorsInicials.add(j);
        } else {
            Entrenador e = (Entrenador) seleccionat;

            if (equip.getEntrenador() != null) {
                System.out.println("Aquest equip ja té entrenador.");
                return;
            }

            equip.setEntrenador(e);
            entrenadorsInicials.add(e);
        }

        personesMercat.remove(seleccionat);

        System.out.println("Fitxatge realitzat correctament!");
    }

    /**
     * Simula la disputa d'una lliga completa amb els equips que ja tenen dades carregades.
     * * @param equipsInicials Llista d'equips que jugaran els partits.
     */
    public static void disputarLliga(ArrayList<Equip> equips) {
        for (int i = 0; i < equips.size(); i++) {
            for (int j = i + 1; j < equips.size(); j++) {
                Partit partit = new Partit(equips.get(i), equips.get(j));
                partit.disputar();
            }
        }
    }

}