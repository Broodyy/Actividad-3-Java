public class Triangulo extends Figura {
    private double lado;

    public Triangulo(String name, String color, double ejex, double ejey, double lado){
        super(name, color, ejex, ejey);
        this.lado = lado;
    }

    @Override
    public double CalcularArea(){return Math.sqrt(3)/4 * Math.pow(lado, 2);}
    public double CalcularPerimetro(){return 3 * lado;}
}
