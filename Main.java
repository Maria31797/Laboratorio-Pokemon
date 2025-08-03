import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Controlador controlador = new Controlador();

        System.out.println("¡¿Listo para el combate Pokémon?!\n");

        Entrenador entrenador1 = controlador.crearEntrenador(scanner, 1);
        Entrenador entrenador2 = controlador.crearEntrenador(scanner, 2);

        int rondasGanadas1 = 0;
        int rondasGanadas2 = 0;

        for (int ronda = 1; ronda <= 4; ronda++) {
            System.out.println("\n--- RONDA " + ronda + " ---");

            Pokemon p1 = controlador.seleccionarPokemonDisponible(scanner, entrenador1);
            Pokemon p2 = controlador.seleccionarPokemonDisponible(scanner, entrenador2);

            System.out.println(entrenador1.getNombre() + " eligió a " + p1.getNombre());
            System.out.println(entrenador2.getNombre() + " eligió a " + p2.getNombre());

            int a1 = controlador.calcularAtaqueTotal(p1, p2);
            int a2 = controlador.calcularAtaqueTotal(p2, p1);

            System.out.println(p1.getNombre() + " ataca con poder: " + a1);
            System.out.println(p2.getNombre() + " ataca con poder: " + a2);

            if (a1 > a2) {
                System.out.println(p1.getNombre() + " Es el ganador");
                rondasGanadas1++;
            } else if (a2 > a1) {
                System.out.println(p2.getNombre() + " Es el ganador");
                rondasGanadas2++;
            } else {
                System.out.println("¡Es un empate!");
            }
        }

        System.out.println("\n--- RESULTADO FINAL ---");
        System.out.println(entrenador1.getNombre() + ": " + rondasGanadas1 + " rondas ganadas.");
        System.out.println(entrenador2.getNombre() + ": " + rondasGanadas2 + " rondas ganadas.");

        if (rondasGanadas1 > rondasGanadas2) {
            System.out.println(entrenador1.getNombre() + " es el ganador");
        } else if (rondasGanadas2 > rondasGanadas1) {
            System.out.println(entrenador2.getNombre() + " es el ganador");
        } else {
            System.out.println("¡El resultado del torneo es un empate!");
        }

        scanner.close();
    }
}


