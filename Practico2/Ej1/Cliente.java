package Practico2.Ej1;

public abstract class Cliente {
    private String nombre;
    private String apellido;
    private String dni;
    protected double descuento;

    
    public Cliente(String nombre, String apellido, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDni() { return dni; }
    public double getDescuento(){ return descuento; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setDni(String dni) { this.dni = dni; }
    public void setDescuento(double descuento) { this.descuento = descuento; }

}
