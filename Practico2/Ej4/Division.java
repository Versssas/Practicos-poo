package Practico2.Ej4;

public class Division extends Operacion {
    private Operacion izquierda;
    private Operacion derecha;

    public Division(Operacion izquierda, Operacion derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    public double calcular() {
        // Implementación de la división
        return izquierda.calcular() / derecha.calcular();
    }
}
