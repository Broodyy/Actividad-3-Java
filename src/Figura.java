public abstract class Figura {
    protected String name;
    protected String color;
    protected double ejex;
    protected double ejey;

    public Figura(String name, String color, double ejex, double ejey){
        this.name = name;
        this.color = color;
        this.ejex = ejex;
        this.ejey = ejey;
    }

    public abstract double CalcularArea();
    public abstract double CalcularPerimetro();
}



