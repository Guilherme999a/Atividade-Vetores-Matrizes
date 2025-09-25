import java.util.Scanner;

public class MaiorMenorNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    int[] numeros = new int[10];

    for(int i = 0; i < numeros.length;i++) {
        System.out.println("Digite um numero: " + (i + 1));
        numeros[i] = scanner.nextInt();
    }
        int maior = numeros[0];
        int menor = numeros[0];

        for(int i = 1; i < 10; i++) {
            if(numeros[i] > maior) {
                maior = numeros[i];
            }
            if(numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("Maior numero: " + maior + " e " + "Menor numero: " + menor);



        scanner.close();

    }

}
