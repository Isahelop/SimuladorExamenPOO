import juego.modelo.Guerrero;
import juego.modelo.Mago;
import juego.modelo.Objeto;
import juego.modelo.Personaje;

public class Main{
    public static void main(String[] args){
        Guerrero thor = new Guerrero("thor", 25);
        Mago merlin = new Mago("Merlin",10);

        thor.atacar(merlin);
        System.out.println(merlin.getSalud());

        merlin.atacar(thor);
        System.out.println(merlin.getMana());

        thor.atacar(merlin);
        System.out.println("[Válido] Guerrero fuerza 20 ataca -> Esperado: 60 | Obtenido: " + merlin.getSalud());

        try {
            merlin.atacar(thor); merlin.atacar(thor); merlin.atacar(thor); merlin.atacar(thor);
            System.out.println("[Inválido] 4º hechizo sin maná -> Esperado: excepción | Obtenido: no lanzó");
        } catch (IllegalStateException e) {
            System.out.println("[Inválido] 4º hechizo sin maná -> Esperado: excepción | Obtenido: " + e.getMessage());
        }
    }
}