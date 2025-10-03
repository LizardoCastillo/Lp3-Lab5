package actividad3;

public class PruebaIgual {
    public void probar() {
        System.out.println("comparar enteros iguales: " + IgualGenerico.esIgualA(5, 5));
        System.out.println("comparar enteros diferentes: " + IgualGenerico.esIgualA(5, 10));

        System.out.println("comparar string iguales: " + IgualGenerico.esIgualA("hola", "hola"));
        System.out.println("comparar string diferentes: " + IgualGenerico.esIgualA("hola", "mundo"));

        System.out.println("comparar objeto con objeto: " + IgualGenerico.esIgualA(new Object(), new Object()));

        System.out.println("comparar con null: " + IgualGenerico.esIgualA(null, "algo"));
        System.out.println("comparar null con null: " + IgualGenerico.esIgualA(null, null));

        System.out.println("comparar integer con string: " + IgualGenerico.esIgualA(5, (Object) "5"));
    }
}
