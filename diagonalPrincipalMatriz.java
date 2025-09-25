import java.util.Scanner;

public class diagonalPrincipalMatriz {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][4];

        System.out.println();
        System.out.println("----Matriz resultado em diagonal----");
        System.out.println();

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Digite um numero: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matriz 4x4:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
        }
            System.out.println("Resultado em diagonal: ");
            for (int i = 0; i < matriz.length; i++) {
                System.out.print(matriz[i][i] + " ");
            }
            System.out.println();

            sc.close();
        }

    }


