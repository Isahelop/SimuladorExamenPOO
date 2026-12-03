package juego.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private List<Objeto> objetos;

    public Inventario(){
        objetos = new ArrayList<>();
    }

    public void agregarObjeto(Objeto objeto){
        objetos.add(objeto);
    }
    public List<Objeto> getObjetos() {
        return Collections.unmodifiableList(objetos);
    }

    @Override
    public String toString() {
        return "Inventario{" +
                "objetos=" + objetos +
                '}';
    }
}
