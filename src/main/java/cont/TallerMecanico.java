package cont;

import java.util.Scanner;

public class TallerMecanico {

    public static void main(String[] args) {
        tallerMecanico();
    }

    public static void tallerMecanico() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenido al Taller Mecánico");

        System.out.print("¿El auto arranca? (s/n): ");
        String arrancado = sc.nextLine().toLowerCase();

        System.out.print("¿Las luces del tablero funcionan? (s/n): ");
        String luces = sc.nextLine().toLowerCase();

        System.out.print("¿El auto se apaga al acelerar? (s/n): ");
        String apagado = sc.nextLine().toLowerCase();

        System.out.print("¿Sale humo blanco del escape? (s/n): ");
        String humow = sc.nextLine().toLowerCase();

        System.out.print("¿Sale humo negro del escape? (s/n): ");
        String humob = sc.nextLine().toLowerCase();

        // Generamos un "código de diagnóstico"
        String codigo = "";

        if (arrancado.equals("n") && luces.equals("n")) {
            codigo = "BATERIA";
        } else if (arrancado.equals("n") && luces.equals("s")) {
            codigo = "ARRANQUE";
        } else if (arrancado.equals("s") && apagado.equals("s")) {
            codigo = "COMBUSTIBLE";
        } else if (humob.equals("s")) {
            codigo = "HUMONEGRO";
        } else if (humow.equals("s")) {
            codigo = "HUMOBLANCO";
        } else {
            codigo = "DESCONOCIDO";
        }

        switch (codigo) {
            case "BATERIA":
                System.out.println("Posible causa: batería descargada.");
                break;
            case "ARRANQUE":
                System.out.println("Posible causa: motor de arranque dañado.");
                break;
            case "COMBUSTIBLE":
                System.out.println("Posible causa: problema en el suministro de combustible.");
                break;
            case "HUMONEGRO":
                System.out.println("Posible causa: mezcla rica de combustible.");
                break;
            case "HUMOBLANCO":
                System.out.println("Posible causa: falla en la junta de culata.");
                break;
            default:
                System.out.println("No hay una posible causa, contáctese con un asesor.");
        }

        sc.close();
    }
}
