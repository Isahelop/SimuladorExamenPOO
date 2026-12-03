package juego.modelo;

public class Mago extends Personaje{

    private static final int VIDA_MAXIMA = 100;
    private static final int VIDA_MINIMA = 0;
    private int poderMagico;
    private int mana;

    public Mago(String nombre, int poderMagico){
        super(nombre);
        this.mana = 50;
        if(poderMagico < 1 || poderMagico > 30){
            throw new IllegalArgumentException("El numero esta fuera del rango de (1-30) ");
        }
        this.poderMagico = poderMagico;
    }

    public void recuperarMana(int n){
        if(n < 0){
            throw new IllegalArgumentException("El numero es negativo");
        }
        mana = Math.min(mana + n, 50);
    }

    @Override
    public void atacar(Personaje personaje) {
        this.mana -= 15;
        personaje.salud = Math.max(personaje.salud - danio, VIDA_MINIMA);

        if(personaje.salud == VIDA_MINIMA){
            personaje.derrotado = true;
            System.out.println("El personaje" + personaje.getNombre() + " ha sido derrotado");
            personaje = null;
        }
        else{
            System.out.println("Vida actual de " + personaje.getNombre() + ": " + personaje.getSalud());
        }
    }

    @Override
    public void calcularDanio() {
        danio = poderMagico * 3;
    }
}
