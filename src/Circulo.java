public class Circulo extends Figura {
    private double radio;

    public Circulo(String name, String color, double ejex, double ejey, double radio){
        super(name, color, ejex, ejey);
        this.radio = radio;
    }

    @Override
    public double CalcularArea() {return Math.PI * radio * radio;}
    public double CalcularPerimetro() {return 2 * Math.PI * radio;}
}
