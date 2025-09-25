import java.util.Scanner;

public class preenchimentoMatriz {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        System.out.println("---DIGITE TRES NUMEROS PARA LINHA E COLUNAS");

        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                System.out.println("Digite um valor: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matriz 3x3");
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

            sc.close();}

    }


