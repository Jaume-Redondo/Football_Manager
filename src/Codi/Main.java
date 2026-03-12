package Codi;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        ArrayList<Equip> equipsInicials = Equip.carregarEquips();
        ArrayList<Jugador> jugadorsInicials = Equip.carregarJugadors();
        boolean existeixEquip;
        boolean existeixJugador;
        String nom_equip;
        String nom_jugador;
        Equip.afegirJugadorsEquips(jugadorsInicials, equipsInicials, Equip.obtenirFitxerJugadors());
        Scanner sc = new Scanner(System.in);
        String login = "";
        boolean sortir = true;

        ArrayList<Persona> mercat = Mercat.llegirMercat();

        login = tipusLogin(login);

        do {
            menu(login);
            int opcio = sc.nextInt();

            if (opcio == 0) {
                sortir = false;
            }
            if (login.equalsIgnoreCase("admin")) {
                switch (opcio) {
                    case 1:
                        return;
                    case 2:
                        altaEquip(equipsInicials);
                    case 3:
                        altaPersona();
                    case 4:
                        return;
                    case 5:
                        return;
                    case 6:
                        return;
                    case 7:
                        return;
                    case 8:
                        return;
                }
            } else {
                switch (opcio) {
                    case 1:
                        return;
                    case 2:
                        submenuManager();
                        opcio = sc.nextInt();
                        switch (opcio) {
                            case 1:
                                return;
                            case 2:
                                return;
                            case 3:
                                return;
                            case 4:
                                return;
                        }
                        ;
                        return;
                    case 3:
                        do {
                            System.out.println("Quin equip vols consultar?");
                            sc.nextLine();
                            nom_equip = sc.nextLine();
                            existeixEquip = false;

                            for (Equip e : equipsInicials) {
                                if (nom_equip.equalsIgnoreCase(e.getNom_equip())) {
                                    System.out.println(e.toString());
                                    existeixEquip = true;
                                }
                            }

                            if (!existeixEquip) {
                                System.out.println("No s'ha trobat l'equip \"" + nom_equip + "\". Torna-ho a intentar.");
                            }

                        } while (!existeixEquip);
                        ;
                    case 4:
                        System.out.println("De quin equip és el jugador que vols consultar?");
                        sc.nextLine();
                        nom_equip = sc.nextLine();

                        do {
                            existeixEquip = false;

                            for (Equip e : equipsInicials) {

                                if (nom_equip.equalsIgnoreCase(e.getNom_equip())) {
                                    existeixEquip = true;

                                    System.out.println("Jugadors del club " + e.getNom_equip());
                                    for (Jugador j : e.getJugadors()) {
                                        System.out.println(j.getNom_persona());
                                    }

                                    do {
                                        System.out.println("Quin jugador vols consultar?");
                                        nom_jugador = sc.nextLine();
                                        existeixJugador = false;

                                        for (Jugador j : e.getJugadors()) {
                                            if (nom_jugador.equalsIgnoreCase(j.getNom_persona())) {
                                                existeixJugador = true;
                                                System.out.println(j.toString());
                                            }
                                        }

                                        if (!existeixJugador) {
                                            System.out.println("No s'ha trobat el jugador. Torna-ho a intentar.");
                                        }

                                    } while (!existeixJugador);
                                }
                            }

                            if (!existeixEquip) {
                                System.out.println("No s'ha trobat l'equip \"" + nom_equip + "\". Torna-ho a intentar.");
                                nom_equip = sc.nextLine();
                            }

                        } while (!existeixEquip);
                    case 5:
                        return;
                    case 6:
                        return;
                }
            }

        } while (!sortir);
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


    private static String tipusLogin(String login) {
        Scanner sc = new Scanner(System.in);
        while (!login.equalsIgnoreCase("gestor") && !login.equalsIgnoreCase("admin")) {

            System.out.println("Hola! Escull que tipus d'usuaris vols (admin o gestor)");
            login = sc.nextLine();
        }
        return login;
    }

    private static void menu(String login) {
        System.out.println("Welcome to Politècnics Football Manager:");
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
            System.out.println("0- Sortir");
            System.out.println("-------------------------------------------------------");

        } else {
            System.out.println("2- Gestionar el meu equip");
            System.out.println("3- Consultar dades equip");
            System.out.println("4- Consultar dades jugador/a equip");
            System.out.println("5- Transferir jugador/a");
            System.out.println("6 - Desar dades equips");
            System.out.println("0- Sortir");
            System.out.println("-------------------------------------------------------");

        }
        System.out.println("Escull una opcio pel seu número ");
    }

    private static void altaPersona() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String opcio = "";

        while (!opcio.equalsIgnoreCase("jugador") && !opcio.equalsIgnoreCase("entrenador")) {

            System.out.println("Vols donar d'alta un jugador o un entrenador? ");
            opcio = sc.nextLine();
        }
        opcio = opcio.toLowerCase();

        System.out.println("Nom " + opcio);
        String nom = sc.nextLine();
        System.out.println("Cognom " + opcio);
        String cognom = sc.nextLine();
        System.out.println("Dia de naixement " + opcio);
        int dia = sc.nextInt();
        System.out.println("Mes de naixement " + opcio);
        int mes = sc.nextInt();
        System.out.println("Any de naixement " + opcio);
        int any = sc.nextInt();
        LocalDate data = LocalDate.of(any, mes, dia);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data_naixement = LocalDate.parse(data.format(formatter));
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

            Jugador jugador = new Jugador(nom, cognom, motivacio, data_naixement, sou_anual, dorsal, posicio, qualitat);

            String mercat_jugador = "J" + ";" + nom + ";" + cognom + ";" + data_naixement + ";" + motivacio + ";" + sou_anual + ";" + dorsal + ";" + posicio + ";" + qualitat;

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
                    seleccionador_nacional = true;
                } else {
                    System.out.println("Aquesta no es una opció valida");
                }
            }

            Entrenador entrenador = new Entrenador(nom, cognom, motivacio, data_naixement, sou_anual, tornejos_guanyats, seleccionador_nacional);

            String mercat_entrenador = "E" + ";" + nom + ";" + cognom + ";" + data_naixement + ";" + sou_anual + ";" + tornejos_guanyats + ";" + seleccionador_nacional;

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/Informacio/mercat_fitxatges.csv", true))) {
                bw.newLine();
                bw.write(mercat_entrenador);
            } catch (IOException _) {
            }
        }
    }

    private static void altaEquip(ArrayList<Equip> equips) {
        Scanner sc = new Scanner(System.in);
        String nom_equip;
        boolean existeix;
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
                    System.out.println("Aquest equip ja existeix ");
                    existeix = true;
                    break;
                }
            }

        } while (existeix);

        System.out.println("Any de fundació ");
        int any = sc.nextInt();
        sc.nextLine();
        System.out.println("Nom de la ciutat ");
        String nom_ciutat = sc.nextLine();

        System.out.println("Vols posar el nom de l'estadi? (S/N) ");
        do {
            String opcio_estadi = sc.nextLine();
            if (opcio_estadi.equalsIgnoreCase("S")) {
                System.out.println("Nom de l'estadi ");
                estadi = sc.nextLine();
                estadiX = true;
                break;
            } else if (sc.nextLine().equalsIgnoreCase("N")) {
                estadiX = false;
                break;
            } else {
                System.out.println("Opcio estadi no vàlida, escriu S o N");
            }
        } while (true);
        System.out.println("Vols posar el nom del president (S/N) ");
        do {
            String opcio_president = sc.nextLine();
            if (opcio_president.equalsIgnoreCase("S")) {
                System.out.println("Nom del president ");
                president = sc.nextLine();
                presidentX = true;
            } else if (opcio_president.equalsIgnoreCase("N")) {
                presidentX = false;
                break;
            } else {
                System.out.println("Opcio estadi no vàlida, escriu S o N");
            }
        } while (true);

        Equip nouEquip;

        String estadiFinal = estadiX ? estadi : null;
        String presidentFinal = presidentX ? president : null;

        nouEquip = new Equip(nom_equip, any, nom_ciutat, estadiFinal, presidentFinal);


        equips.add(nouEquip);

        System.out.println("Equip creat correctament!");
    }

}