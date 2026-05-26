package Practico3.Ej3;

public class Rectangulo implements FiguraGeometrica{
    private int base;
    private int altura;
    private Punto origen;

    public Rectangulo(int base, int altura, Punto origen){
        this.base = base; this.altura = altura; this.origen = origen;
    }

    public int getBase() { return base; }
    public int getAltura() { return altura; }
    public Punto getOrigen() { return origen; }

    public void setBase(int base) { this.base = base; }
    public void setAltura(int altura) { this.altura = altura; }
    public void setOrigen(Punto origen) { this.origen = origen; }

    public double calcularArea(){
        return this.base * this.altura;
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
