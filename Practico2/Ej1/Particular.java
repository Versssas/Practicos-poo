package Practico2.Ej1;

public class Particular extends Cliente {
    public Particular(String nombre, String apellido, String dni){
        super(nombre, apellido, dni);
        this.descuento = 0;
    }
}
