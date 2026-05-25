package Practico2.Ej4;

public class Multiplicacion extends Operacion {
    private Operacion izquierda;
    private Operacion derecha;

    public Multiplicacion(Operacion izquierda, Operacion derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    public double calcular() {
        // Implementación de la multiplicación
        return izquierda.calcular() * derecha.calcular();
    }
}
