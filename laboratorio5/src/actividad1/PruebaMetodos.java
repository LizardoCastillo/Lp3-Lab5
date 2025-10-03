package actividad1;

public class PruebaMetodos {

    public void probar(Integer[] enteros, Double[] decimales, Character[] caracteres) {
        System.out.println("arreglo integer:");
        MetodosGenericos.imprimirArreglo(enteros);

        System.out.println("arreglo double:");
        MetodosGenericos.imprimirArreglo(decimales);

        System.out.println("arreglo character:");
        MetodosGenericos.imprimirArreglo(caracteres);

        System.out.println("parte del arreglo integer:");
        System.out.println("elementos impresos: " + MetodosGenericos.imprimirArreglo(enteros, 1, 4));

        System.out.println("parte del arreglo double:");
        System.out.println("elementos impresos: " + MetodosGenericos.imprimirArreglo(decimales, 2, 5));

        try {
            System.out.println("parte del arreglo character indices invalidos:");
            MetodosGenericos.imprimirArreglo(caracteres, 3, 2);
        } catch (InvalidSubscriptException e) {
            System.err.println("excepcion: " + e.getMessage());
        }
    }
}
