import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double numero1, numero2, resultado = 0;
        char operacion;

        System.out.println("+-*/ CALCULADORA /*-+");
        System.out.print("Ingrese el primer número: ");
        numero1 = sc.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        numero2 = sc.nextDouble();

        System.out.print("Ingrese la operación (+, -, *, /): ");
        operacion = sc.next().charAt(0);

        switch (operacion) {
            case '+':
                resultado = numero1 + numero2;
                break;
            case '-':
                resultado = numero1 - numero2;
                break;
            case '*':
                resultado = numero1 * numero2;
                break;
            case '/':
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                } else {
                    System.out.println("Error: División por cero no es permitida.");
                    sc.close();
                    return;
                }
                break;
            default:
                System.out.println("Operación no válida.");
                sc.close();
                return;
        }

        System.out.println("Resultado: " + resultado);
        sc.close();
    }
}
