import java.util.Scanner;

public class Atividade6 {
        public static void main(String[] args) {
            try (Scanner leitor = new Scanner(System.in)) {

            System.out.println("--- Sistema de Faturamento Mensal do Armazém ---");
            System.out.print("Informe a quantidade de mercadorias comercializadas: ");
            int totalMercadorias = leitor.nextInt();

            if (totalMercadorias <= 0) {
                System.out.println("Quantidade inválida. O programa será encerrado.");
            } else {
                double faturamentoTotalArmazem = 0;

                for (int i = 1; i <= totalMercadorias; i++) {
                    System.out.println("\n--- Dados da " + i + "ª Mercadoria ---");
                    
                    leitor.nextLine(); 
                    
                    System.out.print("Nome da mercadoria: ");
                    String nome = leitor.nextLine();
                    
                    System.out.print("Preço unitário: ");
                    double preco = leitor.nextDouble();
                    
                    System.out.print("Quantidade total vendida no mês: ");
                    int quantidade = leitor.nextInt();

                    double faturamentoMercadoria = preco * quantidade;
                    
                    faturamentoTotalArmazem = faturamentoTotalArmazem + faturamentoMercadoria;

                    System.out.printf("Total faturado com %s: R$ %.2f\n", nome, faturamentoMercadoria);
                }

                System.out.println("\n=========================================");
                System.out.println("          RELATÓRIO DE FATURAMENTO       ");
                System.out.println("=========================================");
                System.out.println("Total de mercadorias analisadas: " + totalMercadorias);
                System.out.printf("Faturamento Total do Armazém: R$ %.2f\n", faturamentoTotalArmazem);
                System.out.println("=========================================");
            }

        }
    }
}

