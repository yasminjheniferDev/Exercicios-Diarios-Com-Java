package repeticao;

import java.util.Scanner;

public class QuadradoAst5X5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);{


            for(int coluna = 1; coluna <=5; coluna++){
                for(int linha = 1; linha <=5; linha++){
                    System.out.print("*\t");
                }
                System.out.println();
            }
        }
    }
}
