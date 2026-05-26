package Practico3.Ej3;
import java.util.ArrayList;

public class GraphEditor {
    private ArrayList<FiguraGeometrica> figuras;

    public GraphEditor(){
        this.figuras = new ArrayList<FiguraGeometrica>();
    }

    public void agregarFigura(FiguraGeometrica figura){
        this.figuras.add(figura);
    }

    public void eliminarFigura(FiguraGeometrica figura){
        this.figuras.remove(figura);
    }

    public double sumaAreas(){
        double suma = 0;
        for (FiguraGeometrica f : figuras){
            suma += f.calcularArea();
        }
        return suma;
    }

    public void mover(int value, Direccion direccion){
        for (FiguraGeometrica f : figuras){
            f.mover(value, direccion);
        }
    }
}
