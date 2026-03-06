package Codi;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.Date;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String login = "";
        boolean sortir = true;

        login = tipusLogin(login, sc);

        do {
            menu(login);

            System.out.println("Escull una opcio pel seu número ");
            int opcio = sc.nextInt();

            if (opcio==0) {
                sortir = false;
            }
            if (login.equalsIgnoreCase("admin")) {
                switch (opcio) {
                    case 1:
                        return;
                    case 2:
                        return;
                    case 3:
                        System.out.println("Alta de jugador ");
                        sc.nextLine();
                        System.out.println("Nom del jugador ");
                        String nom = sc.nextLine();
                        System.out.println("Cognom del jugador ");
                        String cognom = sc.nextLine();
                        System.out.println("Dia de naixement del jugador ");
                        int dia = sc.nextInt();
                        System.out.println("Mes de naixement del jugador");
                        int mes = sc.nextInt();
                        System.out.println("Any de naixement del jugador");
                        int any= sc.nextInt();
                        LocalDate data_naixement = LocalDate.of(any,mes,dia);
                        System.out.println("Sou anual (numero sencer)");
                        int sou_anual = sc.nextInt();
                        System.out.println("Dorsal del jugador ");
                        int dorsal = sc.nextInt();
                        System.out.println("Posicio del jugador ");
                        String posicio = sc.nextLine();
                        int motivacio = rand.nextInt(10)+50;
                        int qualitat = rand.nextInt(71)+30;
                        Jugador jugador = new Jugador(nom,cognom,motivacio,data_naixement,sou_anual,dorsal,posicio,qualitat);
                        System.out.println(jugador);

                        return;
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
                        return;
                    case 3:
                        return;
                    case 4:
                        return;
                    case 5:
                        return;
                    case 6:
                        return;
                }
            }

        } while (sortir);
    }



    private static String tipusLogin(String login, Scanner sc) {
        while (!login.equalsIgnoreCase("gestor") && !login.equalsIgnoreCase("admin")) {

            System.out.println("Hola! Escull que tipus d'usuaris vols (admin o gestor)");
            login = sc.nextLine();
        }
        return login;
    }

    private static void menu(String login) {
        System.out.println("Welcome to Politècnics Football Manager:");

        if (login.equalsIgnoreCase("admin")) {
            System.out.println("-------------------------------------------------------");
            System.out.println("1- Veure classificació lliga actual");
            System.out.println("2- Donar d'alta equip");
            System.out.println("3- Donar d'alta jugador/a o entrenador/a");
            System.out.println("4- Consultar dades equip");
            System.out.println("5- Consultar dades jugador/a equip");
            System.out.println("6- Disputar nova lliga");
            System.out.println("7- Realitzar sessió entrenament (del mercat fitxatges)");
            System.out.println("8- Desar dades equips");
            System.out.println("0- Sortir");
            System.out.println("-------------------------------------------------------");

        } else{
            System.out.println("-------------------------------------------------------");
            System.out.println("1- Veure classificació lliga actual");
            System.out.println("2- Gestionar el meu equip");
            System.out.println("3- Consultar dades equip");
            System.out.println("4- Consultar dades jugador/a equip");
            System.out.println("5- Transferir jugador/a");
            System.out.println("6 - Desar dades equips");
            System.out.println("0- Sortir");
            System.out.println("-------------------------------------------------------");

        }
    }


}