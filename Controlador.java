import java.util.Scanner;

public class Controlador {

    public Entrenador crearEntrenador(Scanner scanner, int num) {
        System.out.print("Nombre del entrenador " + num + ": ");
        String nombre = scanner.nextLine();
        Entrenador entrenador = new Entrenador();
        entrenador.setNombre(nombre);

        System.out.println("Elige 4 Pokémon para " + nombre + ":");
        int contador = 0;
        while (contador < 4) {
            System.out.println("\nPokémon #" + (contador + 1));
            Pokemon p = crearPokemon(scanner);
            entrenador.agregarPokemon(p);
            contador++;
        }

        return entrenador;
    }

    private Pokemon crearPokemon(Scanner scanner) {
        System.out.print("Nombre del Pokémon: ");
        String nombre = scanner.nextLine();

        System.out.print("Tipo (fuego, agua, planta, electrico): ");
        String tipo = scanner.nextLine().toLowerCase();

        System.out.print("Ataque: ");
        int ataque = Integer.parseInt(scanner.nextLine());

        System.out.print("Defensa: ");
        int defensa = Integer.parseInt(scanner.nextLine());

        System.out.println("Habilidad especial:");
        System.out.print("- Nombre: ");
        String nombreHab = scanner.nextLine();
        System.out.print("- Efecto (ataque, defensa, enemigo): ");
        String efecto = scanner.nextLine().toLowerCase();
        System.out.print("- Valor: ");
        int valor = Integer.parseInt(scanner.nextLine());
        System.out.print("- Probabilidad (0-100): ");
        int prob = Integer.parseInt(scanner.nextLine());

        HabilidadEspecial habilidad = new HabilidadEspecial(nombreHab, efecto, valor, prob);

        return new Pokemon(nombre, tipo, ataque, defensa, habilidad);
    }

    public Pokemon seleccionarPokemonDisponible(Scanner scanner, Entrenador entrenador) {
        while (true) {
            System.out.println("Pokémon disponibles:");
            for (int i = 0; i < 4; i++) {
                if (!entrenador.estaUsado(i)) {
                    System.out.println((i + 1) + ". " + entrenador.getPokemon(i).getNombre());
                }
            }

            System.out.print("Seleccione el número del Pokémon: ");
            int seleccion = Integer.parseInt(scanner.nextLine()) - 1;

            if (seleccion >= 0 && seleccion < 4 && !entrenador.estaUsado(seleccion)) {
                entrenador.marcarUsado(seleccion);
                return entrenador.getPokemon(seleccion);
            }

            System.out.println("Opción no válida. Intentalo otra vez.");
        }
    }

    public int calcularAtaqueTotal(Pokemon atacante, Pokemon defensor) {
        int ataqueBase = atacante.getAtaque();
        int defensaRival = defensor.getDefensa();
        int bonoHabilidad = atacante.activarHabilidad();
        int efectoTipo = calcularEfectividad(atacante.getTipo(), defensor.getTipo());

        return ataqueBase - defensaRival + bonoHabilidad + efectoTipo;
    }

    private int calcularEfectividad(String tipoA, String tipoD) {
        if (tipoA.equals("fuego") && tipoD.equals("planta")) return 20;
        if (tipoA.equals("planta") && tipoD.equals("agua")) return 20;
        if (tipoA.equals("agua") && tipoD.equals("fuego")) return 20;
        if (tipoA.equals("electrico") && tipoD.equals("agua")) return 20;

        if (tipoA.equals("fuego") && tipoD.equals("agua")) return -10;
        if (tipoA.equals("agua") && tipoD.equals("planta")) return -10;
        if (tipoA.equals("planta") && tipoD.equals("fuego")) return -10;

        return 0;
    }
}