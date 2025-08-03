import java.util.Random;

public class HabilidadEspecial {
    private String nombre;
    private String efecto;
    private int valor;
    private int probabilidad;

    public HabilidadEspecial(String nombre, String efecto, int valor, int probabilidad) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.valor = valor;
        this.probabilidad = probabilidad;
    }

    public int activar() {
        Random random = new Random();
        int chance = random.nextInt(100);
        if (chance < probabilidad) {
            if (efecto.equals("ataque")) return valor;
            if (efecto.equals("enemigo")) return -valor;
        }
        return 0;
    }
}