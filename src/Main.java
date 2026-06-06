public class Main {
    public static void main(String[] args){

        Figura v1 = new Triangulo("Equilatero", "Rojo", 10, 5, 5);
        Figura v2 = new Rectangulo("Rectangulo", "Azul", 9, 7, 5, 10);
        Figura v3 = new Circulo("Circulo", "Verde", 10, 20, 3);


        System.out.println("Area del triangulo: " + v1.CalcularArea());
        System.out.println("Perimetro del triangulo: " + v1.CalcularPerimetro());
        System.out.println("Area del rectangulo: " + v2.CalcularArea());
        System.out.println("Perimetro del rectangulo: " + v2.CalcularPerimetro());
        System.out.println("Area del Circulo: " + v3.CalcularArea());
        System.out.println("Perimetro del Circulo: " + v3.CalcularPerimetro());
    }
}