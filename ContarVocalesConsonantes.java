import java.util.Scanner;

public class ContarVocalesConsonantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra;
        int vocales = 0, consonantes = 0;

        System.out.print("Ingrese una palabra en minúsculas: ");
        palabra = sc.nextLine();

        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);
            if ("aeiou".indexOf(letra) != -1) {
                vocales++;
            } else if (letra >= 'a' && letra <= 'z') {
                consonantes++;
            }
        }

        System.out.println("Número de vocales: " + vocales);
        System.out.println("Número de consonantes: " + consonantes);
        sc.close();
    }
}

