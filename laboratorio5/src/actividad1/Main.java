package actividad1;

public class Main {
    public static void main(String[] args) {
        Integer[] enteros = {1, 2, 3, 4, 5, 6};
        Double[] decimales = {1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7};
        Character[] caracteres = {'h', 'o', 'l', 'a'};

        PruebaMetodos prueba = new PruebaMetodos();
        prueba.probar(enteros, decimales, caracteres);
    }
}
