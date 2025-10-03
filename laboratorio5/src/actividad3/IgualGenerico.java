package actividad3;

public class IgualGenerico {
    public static <E> boolean esIgualA(E a, E b) {
        if (a == null || b == null) {
            return false;
        }
        return a.equals(b);
    }
}
