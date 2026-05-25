package Practico2.Ej1;

public class Profesor extends Cliente {
    public Profesor(String nombre, String apellido, String dni){
        super(nombre, apellido, dni);
        this.descuento = 0.10;
    }
}
