package actividad4;

public class PruebaPilas {
    public void probar() {
        Pila<Integer> pila1 = new Pila<>(5);
        Pila<Integer> pila2 = new Pila<>(5);
        Pila<Integer> pila3 = new Pila<>(5);

        pila1.push(10);
        pila1.push(20);
        pila1.push(30);

        pila2.push(10);
        pila2.push(20);
        pila2.push(30);

        pila3.push(10);
        pila3.push(99);
        pila3.push(30);

        System.out.println("pila1 igual a pila2: " + pila1.esIgual(pila2));
        System.out.println("pila1 igual a pila3: " + pila1.esIgual(pila3));
    }
}
