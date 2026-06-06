public class Rectangulo extends Figura {
    private double altura;
    private double ancho;

    public Rectangulo(String name, String color, double ejex, double ejey, double altura, double ancho){
        super(name, color, ejex, ejey);
        this.altura = altura;
        this.ancho = ancho;
    }

    @Override

    public double CalcularArea(){return altura * ancho;}
    public double CalcularPerimetro(){return 2 * (altura + ancho);}
}
