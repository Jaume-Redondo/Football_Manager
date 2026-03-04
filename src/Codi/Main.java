package Codi;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String login= "";

        login = tipusLogin(login, sc);

        menu(login);

        System.out.println("Escull una opcio pel seu número ");
        int opcio = sc.nextInt();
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