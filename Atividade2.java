import java.util.Scanner;

public class Atividade2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Programa para o cálculo do somatório, da soma dos quadrados e a média entre os n primeiros números inteiros positivos ---");
        System.out.println();

        System.out.println("Digite a quantidade (n) de números inteiros positivos: ");
        int n = leitor.nextInt();


if (n <= 0) {
            System.out.println("Digite um número maior que zero, caso contrário o programa não irá funcionar.");
        } else {

            int somatorio = 0;
            int somaQuadrados = 0;

           
            for (int i = 1; i <= n; i++) {
                somatorio = somatorio + i;
                somaQuadrados = somaQuadrados + (i * i);
            }

            double media = (double) somatorio / n;

            System.out.println("\n--- Resultados para os " + n + " primeiros números ---");
            System.out.println("a) Somatório: " + somatorio);
            System.out.println("b) Soma dos quadrados: " + somaQuadrados);
            System.out.println("c) Média: " + media);
            System.out.println("-------------------------------------------------");
            
        } 

        leitor.close();
    }
}
