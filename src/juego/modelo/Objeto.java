package juego.modelo;

public class Objeto {
    private String nombre;

    public Objeto(String nombre){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre vacio");
        }
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return
                "nombre='" + nombre + '\'';
    }
}
