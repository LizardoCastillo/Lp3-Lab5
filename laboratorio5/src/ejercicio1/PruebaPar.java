package ejercicio1;

public class PruebaPar {
    public void probar() {
        Par<Integer, String> par1 = new Par<>(1, "uno");
        Par<String, Double> par2 = new Par<>("pi", 3.14);

        System.out.println(par1);
        System.out.println(par2);

        par1.setSegundo("modificado");
        System.out.println("despues de modificar: " + par1);

        System.out.println("obtener primero de par2: " + par2.getPrimero());
        System.out.println("obtener segundo de par2: " + par2.getSegundo());
    }
}
