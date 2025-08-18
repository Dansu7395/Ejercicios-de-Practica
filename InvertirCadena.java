import java.util.Scanner;

public class InvertirCadena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto, invertida = "";

        System.out.print("Ingrese una cadena de texto: ");
        texto = sc.nextLine();

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }

        System.out.println("Texto invertido: " + invertida);
        sc.close();
    }
}