import java.util.Scanner;

public class Atividade3 {
    public static void main(String[] args) {
        
        try (Scanner leitor = new Scanner(System.in)) {
            
            System.out.println("--- Programa para Exibir os Quadrados dos Números Digitados ---");
            System.out.println();

            int numero;

            do {
                System.out.print("Digite o número do qual você deseja ver o quadrado (ou negativo para sair): ");
                numero = leitor.nextInt();

                int quadrado = numero * numero;

                if (numero >= 0) {
                    System.out.println("--- O quadrado de " + numero + " é igual a: " + quadrado + ". ---");
                    System.out.println();
                } else {
    
                    System.out.println("Número negativo detectado. Encerrando o programa...");
                }

            } while (numero >= 0); 
            
        } 
    }
}
