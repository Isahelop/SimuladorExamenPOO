package juego.modelo;

import java.util.List;

public abstract class Personaje {
    protected String nombre;
    protected int salud;
    protected int danio;
    protected boolean derrotado;
    private Inventario inventario;
    private static final int VIDA_MAXIMA = 100;

    public Personaje(String nombre) {
        setNombre(nombre);
        this.salud = 100;
        this.derrotado = false;
        inventario = new Inventario();
    }

    public String getNombre() {
        return nombre;
    }

    public int getSalud(){
        return salud;
    }

    private void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException ("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    private void curar(int salud){
        if(salud < 0 || salud > 100){
            throw new IllegalArgumentException("La vida no puede ser igual menor a 0 o mayor a 100");
        }
        this.salud = Math.min(this.salud + salud, VIDA_MAXIMA);
    }

    public List<Objeto> getInventario(){
        return inventario.getObjetos();
    }

    public void agregarAlInventario(Objeto objeto){
        this.inventario.agregarObjeto(objeto);
    }

    public abstract void atacar(Personaje personaje);
    public abstract void calcularDanio();
}
