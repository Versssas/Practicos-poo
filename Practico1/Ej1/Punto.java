package Practico1.Ej1;
public class Punto { 
    private double x;
    private double y;

    public Punto(double x, double y){
        this.x = x;
        this.y = y;
    }

    public double getX(){
        return this.x;
    }
    
    public double getY(){
        return this.y;
    }

    public void sumar(int x){
        this.x += x;
        this.y += x;
    }

    public void sumar(Punto unPunto){
        this.x = unPunto.x;
        this.y = unPunto.y;
    }

    public double distancia(Punto unPunto){
        return Math.sqrt(Math.pow(this.x - unPunto.x, 2) + Math.pow(this.y - unPunto.y, 2));
    }

    public static void main(String[] args){
    Punto p1=new Punto(1,3);
    System.out.println("La coordenada del punto es: "+p1.getX()+"@"+p1.getY());
    
}
}