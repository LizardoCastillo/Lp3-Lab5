package ejercicio2;

public class PruebaPar {
    public void probar() {
        Par<Integer, String> par1 = new Par<>(1, "uno");
        Par<Integer, String> par2 = new Par<>(1, "uno");
        Par<Integer, String> par3 = new Par<>(2, "dos");

        System.out.println(par1);
        System.out.println(par2);
        System.out.println(par3);

        System.out.println("par1 es igual a par2: " + par1.esIgual(par2));
        System.out.println("par1 es igual a par3: " + par1.esIgual(par3));
    }
}
