import java.util.Scanner;

public class NumerosParesImpar {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[15];

        System.out.println("-----DIGITE 15 NUMEROS ALEATORIOS ENTRE 0 E 100-----");
        for(int i = 0; i < numeros.length; i++){
            System.out.println("Digite um numero: " + (i + 1 ));
            numeros[i] = scanner.nextInt();
        }

        String par = "pares";
        String impar = "impares";

        for(int num : numeros){
        if(num % 2 == 0) {
            System.out.println("Numeros pares: " + num);
        }else {
            System.out.println("Numeros impares: " + num);

            }


        }
        scanner.close();
    }
}
