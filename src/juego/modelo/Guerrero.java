package juego.modelo;

public class Guerrero extends Personaje{

    private static final int VIDA_MAXIMA = 100;
    private static final int VIDA_MINIMA = 0;
    private int fuerza;

    public Guerrero (String nombre, int fuerza){
        super(nombre);
        if(fuerza < 1 || fuerza > 50  ){
            throw new IllegalArgumentException("La fuerza no esta en el rango de 1 - 50");
        }
        this.fuerza = fuerza;
    }

    @Override
    public void atacar(Personaje p) {
        p.salud = Math.max(p.salud - danio, VIDA_MINIMA);
        if(p.salud == VIDA_MINIMA){
            p.derrotado = true;
            System.out.println("El personaje" + p.getNombre() + "ha sido derrotado");
            p = null;
        }
        else{
            System.out.println("Vida actual de " + p.getNombre() + ": " + p.getSalud());
        }
    }

    @Override
    public void calcularDanio() {
        danio = fuerza*2;
    }
}
