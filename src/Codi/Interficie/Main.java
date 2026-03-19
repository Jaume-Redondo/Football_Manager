package Codi.Interficie;

import Codi.Entitats.Entrenador;
import Codi.Entitats.Equip;
import Codi.Entitats.Jugador;
import Codi.Entitats.Persona;
import Codi.Operacions.Mercat;
import Codi.Operacions.Partit;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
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

        System.out.println("Jugadors inicials: " + jugadorsInicials.size());
        for (Jugador j : jugadorsInicials) {
            System.out.println(j.getNom_persona());
        }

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
                        consultarDadesJugador(equipsInicials, jugadorsInicials);
                        break;
                    case 6:
                        disputarNovaLliga();
                        break;
                    case 7:
                        entrenarMercat(personesMercat);
                        break;
                    case 8:
                        desarDadesEquips(equipsInicials, jugadorsInicials, entrenadorsInicials);
                        break;
                    case 9:
                        disputarLliga(equipsInicials);
                        break;
                }
            } else {
                switch (opcio) {
                    case 1:
                        //falta
                        classificacioLligaActual(equipsInicials);
                        break;
                    case 2:
                        submenuManager();
                        opcio = sc.nextInt();
                        switch (opcio) {
                            case 1:
                                //falta
                                donarBaixaEquip(equipsInicials,personesMercat);
                                break;
                            case 2:
                                modificarPresident(equipsInicials);
                                break;
                            case 3:
                                //falta
                                destituirEntrenador();
                                break;
                            case 4:
                                //falta
                                fitxarPersona(personesMercat);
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
                        //falta
                        desarDadesEquips(equipsInicials, jugadorsInicials, entrenadorsInicials);
                        break;
                    case 7:
                        disputarLliga(equipsInicials);
                        break;
                }
            }
        } while (sortir);
    }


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

    private static void altaPersona(ArrayList<Persona> personesMercat) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        LocalDate data = null;
        LocalDate data_naixement;
        boolean valid = false;
        int anyActual = LocalDate.now().getYear();
        int anyMinim = anyActual - 16;
        String opcio = "";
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
            System.out.println("Posició jugador (POR, DEF, MIG, DAV) ");
            String posicio = sc.nextLine();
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
            System.out.println("Es seleccionador nacional? (S/N)");
            boolean seleccionador_nacional = false;
            while (!opcio.equalsIgnoreCase("S") && !(opcio.equalsIgnoreCase("N"))) {
                if (sc.nextLine().equalsIgnoreCase("S")) {
                    seleccionador_nacional = true;
                } else if (sc.nextLine().equalsIgnoreCase("N")) {
                    seleccionador_nacional = false;
                } else {
                    System.out.println("Aquesta no es una opció valida");
                }
            }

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

    private static void consultarDadesEquips(ArrayList<Equip> equipsInicials) {
        Scanner sc = new Scanner(System.in);
        String nom_equip;
        boolean existeixEquip;

        do {
            System.out.println("Quin equip vols consultar?");
            nom_equip = sc.nextLine();
            existeixEquip = false;

            //Buscar equipo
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

    private static void disputarNovaLliga() {
    }

    private static void entrenarMercat(ArrayList<Persona> personesMercat) {
        for (Persona p : personesMercat) {
            p.entrenar();
        }
    }

    private static void desarDadesEquips(ArrayList<Equip> equipsInicials, ArrayList<Jugador> jugadorsInicials, ArrayList<Entrenador> entrenadorsInicials) {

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

        System.out.println("Dades desades correctament!");
    }

    // ESTO ES UNA MIERDA, ARREGLALO LUEGO
    private static void donarBaixaEquip(ArrayList<Equip> equipsInicials,ArrayList<Persona> personesMercat) {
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

                for (Jugador j : equipAEliminar.getJugadors()) {
                    j.setNomEquip("Mercat");
                    personesMercat.add(j);

                    String linea = "J;" + j.getNom_persona() + ";" + j.getCognom() + ";" +
                            j.getData_naixement() + ";" + j.getMotivacio() + ";" +
                            j.getSou_anual() + ";" + j.getDorsal() + ";" +
                            j.getPosicio() + ";" + j.getQualitat();

                    try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv", true))) {
                        bw.newLine();
                        bw.write(linea);
                    } catch (IOException ex) {
                        System.out.println("Error escribiendo jugador en mercat.csv: " + ex.getMessage());
                    }
                    System.out.println("Jugador " + j.getNom_persona() + " afegit al mercat CSV.");
                }

                Entrenador en = equipAEliminar.getEntrenador();
                if (en != null) {
                    String linea = "E;" + en.getNom_persona() + ";" + en.getCognom() + ";" +
                            en.getData_naixement() + ";" + en.getSou_anual() + ";" +
                            en.getTornejos_guanyats() + ";" + en.isSeleccionador_nacional();
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv", true))) {
                        bw.newLine();
                        bw.write(linea);
          }catch (IOException ex) {
                            System.out.println("Error escribiendo entrenador en mercat.csv: " + ex.getMessage());
                        }
                    System.out.println("Entrenador " + en.getNom_persona() + " afegit al mercat CSV.");
                }


                equipAEliminar.getJugadors().clear();
                equipAEliminar.setEntrenador(null);

                equipsInicials.remove(equipAEliminar);
                System.out.println("Equip " + nomEquip + " eliminat correctament.");

                try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/equips.csv"))) {
                    for (Equip e : equipsInicials) {
                        String linea = e.getNom_equip() + ";" +
                                e.getAny_fundacio() + ";" +
                                e.getCiutat() + ";" +
                                (e.getNom_estadi() != null ? e.getNom_estadi() : "") + ";" +
                                e.getMotivacioEquip() + ";" +
                                (e.getNom_president() != null ? e.getNom_president() : "");
                        bw.write(linea);
                        bw.newLine();
                    }
                } catch (IOException ex) {
                    System.out.println("Error actualizando equips.csv: " + ex.getMessage());
                }
            } else {
                System.out.println("No s'ha trobat l'equip o operació cancel·lada.");
            }
        }

    private static void modificarPresident(ArrayList<Equip> equipsInicials) {

    }

    private static void destituirEntrenador() {
    }

    private static void fitxarPersona(ArrayList<Persona> personesMercat) {
    }

    public static void disputarLliga(ArrayList<Equip> equips) {
        for (int i = 0; i < equips.size(); i++) {
            for (int j = i + 1; j < equips.size(); j++) {
                Partit partit = new Partit(equips.get(i), equips.get(j));
                partit.disputar();
            }
        }
    }

}