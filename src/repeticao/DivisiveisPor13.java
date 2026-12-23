package repeticao;

public class DivisiveisPor13 {
    public static void main(String[] args) {

        //Laço imprimindo números de 1000 a 1999, múltiplos de 13.
        for( int cont = 1000; cont <=1999;cont++){
            if(cont % 13 == 0){
                System.out.println(cont);

            }
        }
    }
}
