package actividad1;

public class MetodosGenericos {

    public static <E> void imprimirArreglo(E[] arreglo) {
        for (E elemento : arreglo) {
            System.out.printf("%s ", elemento);
        }
        System.out.println();
    }

    public static <E> int imprimirArreglo(E[] arreglo, int inferior, int superior) {
        if (inferior < 0 || superior > arreglo.length || superior <= inferior) {
            throw new InvalidSubscriptException("indices invalidos");
        }
        int cantidad = 0;
        for (int i = inferior; i < superior; i++) {
            System.out.printf("%s ", arreglo[i]);
            cantidad++;
        }
        System.out.println();
        return cantidad;
    }
}
