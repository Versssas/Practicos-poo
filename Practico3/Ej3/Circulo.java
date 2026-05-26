package Practico3.Ej3;

public class Circulo implements FiguraGeometrica {
    private Punto origen;
    private double radio;

    public Circulo (Punto origen, double radio){
        this.origen = origen; this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.pow(radio, 2) * Math.PI;
    }

    public void mover(int value, Direccion direccion){
        switch (direccion){
            case NORTH:
                origen.setY(origen.getY() + value);
                break;
            case SOUTH:
                origen.setY(origen.getY() - value);
                break;
            case WEST:
                origen.setX(origen.getX() - value);
                break;
            case EAST:
                origen.setX(origen.getX() + value);
        }
    }
}
