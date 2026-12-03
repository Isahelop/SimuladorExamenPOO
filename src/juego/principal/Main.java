import juego.modelo.Guerrero;
import juego.modelo.Objeto;
import juego.modelo.Personaje;

public class Main{
    public static void main(String[] args){
        System.out.println("hi");
        try {
            Personaje p1 = new Guerrero("isahel",50);
            Objeto ob1 = new Objeto("Pala");
            Objeto ob2 = new Objeto("Martillo");

            p1.agregarAlInventario(ob1);
            p1.agregarAlInventario(ob2);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}