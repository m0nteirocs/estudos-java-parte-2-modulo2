import java.util.Scanner;

public class Atividade {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        double soma = 0; 

        System.out.println("--- Calculadora de Soma de 10 Números ---");
        System.out.println();

        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            double numero = leitor.nextDouble(); 
            
        
        soma = soma + numero; 
        }

        System.out.println("\n---------------------------------------");
        System.out.println("A soma total dos 10 números é: " + soma);
        System.out.println("---------------------------------------");

        leitor.close();
    }
}
