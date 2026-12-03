package juego.modelo;

public class Guerrero extends Personaje {
    private static final int FUERZA_MAXIMA = 50;
    private static final int FUERZA_MINIMA = 1;
    private int fuerza;

    public Guerrero(String nombre, int fuerza) {
        super(nombre);
        if (fuerza < FUERZA_MINIMA || fuerza > FUERZA_MAXIMA) {
            throw new IllegalArgumentException("La fuerza no esta en el rango de 1 - 50");
        }
        this.fuerza = fuerza;
    }

    @Override
    public void atacar(Personaje p) {
        puedeAtacar();
        p.recibirDaño(calcularDanio());

    }

    @Override
    public int calcularDanio() {
        return fuerza * 2;
    }
}
