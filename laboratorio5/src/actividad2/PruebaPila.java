package actividad2;

public class PruebaPila {
    public void probar() {
        Pila<Integer> pilaEnteros = new Pila<>(5);
        Pila<String> pilaCadenas = new Pila<>(5);

        pilaEnteros.push(10);
        pilaEnteros.push(20);
        pilaEnteros.push(30);

        pilaCadenas.push("hola");
        pilaCadenas.push("mundo");

        System.out.println("pila enteros contiene 20: " + pilaEnteros.contains(20));
        System.out.println("pila enteros contiene 50: " + pilaEnteros.contains(50));

        System.out.println("pila cadenas contiene hola: " + pilaCadenas.contains("hola"));
        System.out.println("pila cadenas contiene adios: " + pilaCadenas.contains("adios"));
    }
}
