package actividad2;

public class Pila<E> {
    private final int tamanio;
    private int superior;
    private E[] elementos;

    public Pila() {
        this(10);
    }

    public Pila(int s) {
        tamanio = s > 0 ? s : 10;
        superior = -1;
        elementos = (E[]) new Object[tamanio];
    }

    public void push(E valor) {
        if (superior == tamanio - 1) {
            throw new ExcepcionPilaLlena("pila llena no se puede meter " + valor);
        }
        elementos[++superior] = valor;
    }

    public E pop() {
        if (superior == -1) {
            throw new ExcepcionPilaVacia("pila vacia no se puede sacar");
        }
        return elementos[superior--];
    }

    public boolean contains(E valor) {
        for (int i = superior; i >= 0; i--) {
            if (elementos[i].equals(valor)) {
                return true;
            }
        }
        return false;
    }
}
