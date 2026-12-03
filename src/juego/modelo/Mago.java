package juego.modelo;

public class Mago extends Personaje {

    private static final int COSTO_HECHIZO = 15;
    private static final int PODER_MAGICO_MAXIMO = 30;
    private static final int PODER_MAGICO_MINIMO = 1;
    private int poderMagico;
    private int mana;

    public Mago(String nombre, int poderMagico) {
        super(nombre);
        this.mana = 50;
        if (poderMagico < PODER_MAGICO_MINIMO || PODER_MAGICO_MAXIMO > 30) {
            throw new IllegalArgumentException("El numero esta fuera del rango de (1-30) ");
        }
        this.poderMagico = poderMagico;
    }

    public void recuperarMana(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El numero es negativo");
        }
        mana = Math.min(mana + n, 50);
    }

    public int getMana(){
        return mana;
    }

    @Override
    public void atacar(Personaje personaje) {
        if(mana < COSTO_HECHIZO){
            throw new IllegalStateException("Mana insuficiente");
        }
        mana -= COSTO_HECHIZO;
        personaje.recibirDaño(calcularDanio());

    }

    @Override
    public int calcularDanio() {
        return poderMagico * 3;
    }
}
