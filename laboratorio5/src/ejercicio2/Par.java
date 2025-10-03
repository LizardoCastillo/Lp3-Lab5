package ejercicio2;

public class Par<F, S> {
    private F primero;
    private S segundo;

    public Par(F primero, S segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    public F getPrimero() {
        return primero;
    }

    public S getSegundo() {
        return segundo;
    }

    public void setPrimero(F primero) {
        this.primero = primero;
    }

    public void setSegundo(S segundo) {
        this.segundo = segundo;
    }

    public boolean esIgual(Par<F, S> otro) {
        if (otro == null) {
            return false;
        }
        return this.primero.equals(otro.primero) && this.segundo.equals(otro.segundo);
    }

    @Override
    public String toString() {
        return "(primero: " + primero + ", segundo: " + segundo + ")";
    }
}
