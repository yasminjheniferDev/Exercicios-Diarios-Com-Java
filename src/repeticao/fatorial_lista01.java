package repeticao;

import java.util.Scanner;

public class fatorial_lista01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = scanner.nextInt();
        int fatorial_lista01 = 1;
        for (int i = 1; i <= num; i++) {
            fatorial_lista01 *=i;
    }
        System.out.println("o fatorial_lista01 de " +num + " é " + fatorial_lista01);

    }
}
