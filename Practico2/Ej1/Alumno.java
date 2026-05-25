package Practico2.Ej1;

public class Alumno extends Cliente {
    public Alumno(String nombre, String Apellido, String dni){
        super(nombre, Apellido, dni);
        this.descuento = 0.20;
    }
}
