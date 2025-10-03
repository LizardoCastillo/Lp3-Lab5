package ejercicio4;

public class Main {
    public static void main(String[] args) {
        Contenedor<String, Integer> contenedor = new Contenedor<>();

        contenedor.agregarPar("uno", 1);
        contenedor.agregarPar("dos", 2);
        contenedor.agregarPar("tres", 3);

        System.out.println("obtener par en indice 1: " + contenedor.obtenerPar(1));
        System.out.println("todos los pares:");
        contenedor.mostrarPares();
    }
}
