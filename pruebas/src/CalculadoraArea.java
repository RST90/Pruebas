import java.util.Scanner;
public class CalculadoraArea {
    public static void main(String[] args) {
        final double PI = 3.14159;
        Scanner entrada = new Scanner(System.in);
        double radio;
        double area;
        System.out.println("ingrese el radio del circulo: ");
        radio = entrada.nextDouble();
        area = PI * radio * radio;
        System.out.println("el área del circulo es: " + area);
    }
}
