package Practico2.Ej4;

public class Numero extends Operacion {
    private double valor;

    public Numero(double valor) {
        this.valor = valor;
    }

    public double calcular() {
        return valor;
    }

    public double getValor() {
        return valor;
    }
}
