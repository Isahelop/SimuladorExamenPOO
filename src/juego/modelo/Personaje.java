package juego.modelo;

import java.util.List;

public abstract class Personaje {
    public static final int VIDA_MAXIMA = 100;
    public static final int VIDA_MINIMA = 0;
    private int salud;
    private String nombre;
    private Inventario inventario;

    public Personaje(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre vacio");
        }
        this.nombre = nombre;
        this.salud = 100;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSalud(){
        return salud;
    }


    public boolean estaDerrotado(){
        return salud == VIDA_MINIMA;
    }

    public void recibirVida(int salud){
        if(salud < 0){
            throw new IllegalArgumentException("Valor negativo");
        }
        this.salud = Math.min(this.salud + salud, VIDA_MAXIMA);
    }

    public void recibirDaño(int cantidad){
        if (cantidad < 0){
            throw new IllegalArgumentException("Valor negativo");
        }
        this.salud = Math.max(salud - cantidad, VIDA_MINIMA);
    }

    public void puedeAtacar(){
        if(estaDerrotado()) throw new IllegalStateException(nombre + "está derrotado");
    }


    public List<Objeto> getInventario(){
        return inventario.getObjetos();
    }

    public void agregarAlInventario(Objeto objeto){
        this.inventario.agregarObjeto(objeto);
    }

    public abstract void atacar(Personaje personaje);
    public abstract int calcularDanio();
}
