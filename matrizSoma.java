import java.util.Scanner;

public class matrizSoma {
    public  static void main(String[] args) {

        int[][] matriz = new int[3][3];

        System.out.println("----MATRIZ SOMA----");
        System.out.println();
        System.out.println("----DIGITE VALORES PARA FORMAR UMA MATRIZ 3X3----");


        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                System.out.println("Digite um valor");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("MATRIZ 3X3");
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz.length; j++){
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }




        for(int i = 0; i < 3; i++) {
            int somaLinha = 0 ;
            for (int j = 0; j < 3; j++) {
                somaLinha += matriz[i][j];

            }
            System.out.println("A soma da linha  é: " + i + ": " + somaLinha);
        }

        for(int j = 0; j < 3; j++) {
            int somaColuna = 0 ;
            for (int i = 0; i < 3; i++) {
                somaColuna += matriz[i][j];

            }
            System.out.println("A soma da coluna é: " + j + ": " + somaColuna);
        }



    sc.close();

    }
}
