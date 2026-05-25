package Practico2.Ej1;

public class Plato {
    private String nombre;
    private double precio;
    private DiaSemana dia;

    public Plato(String nombre, double precio, DiaSemana dia){
        this.nombre =nombre;
        this.precio = precio;
        this.dia = dia;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public DiaSemana getDia() { return dia; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setDia(DiaSemana dia) { this.dia = dia; }


}
