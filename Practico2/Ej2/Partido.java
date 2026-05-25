package Practico2.Ej2;

public class Partido {
    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private Estadio estadio;
    private double valorEntrada;

    public Partido(Equipo local, Equipo visitante, Estadio estadio, double valorEntrada){
        this.equipoLocal = local;
        this.equipoVisitante = visitante;
        this.estadio = estadio;
        this.valorEntrada = valorEntrada;
    }
    public Equipo getEquipoLocal() { return equipoLocal; }
    public Equipo getEquipoVisitante() { return equipoVisitante; }
    public Estadio getEstadio() { return estadio; }
    public double getValorEntrada() { return valorEntrada; }

    public void setEquipoLocal(Equipo equipoLocal) { this.equipoLocal = equipoLocal; }
    public void setEquipoVisitante(Equipo equipoVisitante) { this.equipoVisitante = equipoVisitante; }
    public void setEstadio(Estadio estadio) { this.estadio = estadio; }
    public void setValorEntrada(double valorEntrada) { this.valorEntrada = valorEntrada; }
}
