import java.util.Scanner;

public class Atividade4 {
    public static void main(String[] args) {
        
        try (Scanner leitor = new Scanner(System.in)) {
            System.out.println("--- Calculadora de Média de Idades ---");
            System.out.println("(Digite 0 para encerrar e ver o resultado)");
            System.out.println();

            int idade;
            int somaIdades = 0;
            int contador = 0; 

            do {
                System.out.print("Digite uma idade: ");
                idade = leitor.nextInt();

                if (idade > 0) {
                    somaIdades = somaIdades + idade; 
                    contador++;                      
                } else if (idade < 0) {
                    System.out.println("Idade inválida, digite apenas números positivos.");
                }

            } while (idade != 0); 

            if (contador > 0) {
                double media = (double) somaIdades / contador;
                System.out.println("\n---------------------------------------");
                System.out.println("Total de idades digitadas: " + contador);
                System.out.println("A média das idades é: " + media);
                System.out.println("---------------------------------------");
            } else {
                System.out.println("\nNenhuma idade válida foi digitada.");
            }
        }
    }
}