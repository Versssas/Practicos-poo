package Practico2.Ej2;
import java.util.ArrayList;
public class Copa {
    private ArrayList<Partido> partidos;

    public Copa(){
        this.partidos = new ArrayList<Partido>();
    }

    public void agregarPartido(Equipo local, Equipo visita, Estadio estadio, double valorEntrada){
        this.partidos.add(new Partido(local, visita, estadio, valorEntrada));          
    }

    public Estadio EstadioConMayorCapacidad(){
        Estadio e = partidos.get(0).getEstadio();
        for (Partido p : partidos){
            if(e.getCapacidad() < p.getEstadio().getCapacidad()){
                e = p.getEstadio();
            }
        }
        return e;
    }

    public int cantidadTotalEspectadores(){
        int suma = 0;
        for(Partido p : partidos){
            suma += p.getEstadio().getCapacidad();
        }
        return suma;
    }

    public double montoRecaudado(Partido partido){
        double monto;
        monto = partido.getValorEntrada() * partido.getEstadio().getCapacidad();
        return monto;
    }

    public double montoTotalRecaudado(){
        double total = 0;
        for (Partido p : partidos){
            total += p.getValorEntrada() * p.getEstadio().getCapacidad();
        }
        return total;
    }

}
 