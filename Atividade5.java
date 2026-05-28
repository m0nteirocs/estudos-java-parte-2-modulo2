import java.util.Scanner;

public class Atividade5 {
    public static void main(String[] args) {
        try (Scanner leitor = new Scanner(System.in)) {
            
            System.out.println("--- Gerenciador de Consumo de Combustível ---");
            System.out.print("Informe o número total de viagens realizadas: ");
            int totalViagens = leitor.nextInt();

            if (totalViagens <= 0) {
                System.out.println("Quantidade de viagens inválida. O programa será encerrado.");
            } else {
                
                double totalDistancia = 0;
                double totalLitros = 0;

                for (int i = 1; i <= totalViagens; i++) {
                    System.out.println("\n--- Dados da " + i + "ª Viagem ---");
                    
                    System.out.print("Distância percorrida (em Km): ");
                    double distancia = leitor.nextDouble();
                    
                    System.out.print("Combustível consumido (em Litros): ");
                    double litros = leitor.nextDouble();

                    totalDistancia = totalDistancia + distancia;
                    totalLitros = totalLitros + litros;
                }

                if (totalLitros > 0) {
                    double consumoMedioGeral = totalDistancia / totalLitros;
                    
                    System.out.println("\n=========================================");
                    System.out.println("            RESUMO DO VEÍCULO            ");
                    System.out.println("=========================================");
                    System.out.println("Total de viagens analisadas: " + totalViagens);
                    System.out.println("Distância total percorrida: " + totalDistancia + " Km");
                    System.out.println("Total de combustível gasto: " + totalLitros + " L");
                    System.out.printf("Consumo médio geral do carro: %.2f Km/L\n", consumoMedioGeral);
                    System.out.println("=========================================");
                } else {
                    System.out.println("\nNão foi possível calcular o consumo médio (total de litros é zero).");
                }
            }
        }
    }
    
}
