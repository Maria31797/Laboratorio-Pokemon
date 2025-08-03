public class Entrenador {
    private String nombre;
    private Pokemon p1, p2, p3, p4;
    private boolean u1 = false, u2 = false, u3 = false, u4 = false;

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarPokemon(Pokemon p) {
        if (p1 == null) p1 = p;
        else if (p2 == null) p2 = p;
        else if (p3 == null) p3 = p;
        else if (p4 == null) p4 = p;
    }

    public Pokemon getPokemon(int i) {
        if (i == 0) return p1;
        if (i == 1) return p2;
        if (i == 2) return p3;
        return p4;
    }

    public boolean estaUsado(int i) {
        if (i == 0) return u1;
        if (i == 1) return u2;
        if (i == 2) return u3;
        return u4;
    }

    public void marcarUsado(int i) {
        if (i == 0) u1 = true;
        else if (i == 1) u2 = true;
        else if (i == 2) u3 = true;
        else if (i == 3) u4 = true;
    }
}
