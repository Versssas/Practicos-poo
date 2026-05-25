package Practico2.Ej4;

public class Suma extends Operacion{
    private Operacion izquierda;
    private Operacion derecha;

    public Suma(Operacion izquierda, Operacion derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    public double calcular() {
        // Implementación de la suma
        return izquierda.calcular() + derecha.calcular();
    }
}
