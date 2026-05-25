package Practico2.Ej4;

public class Resta extends Operacion {
    private Operacion izquierda;
    private Operacion derecha;

    public Resta(Operacion izquierda, Operacion derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    public double calcular() {
        // Implementación de la resta
        return izquierda.calcular() - derecha.calcular();
    }
}
