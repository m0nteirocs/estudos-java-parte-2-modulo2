public class Atividade7 {
    public static void main(String[] args) {
        
        System.out.println("--- Quadrados dos Números Inteiros de 15 a 200 ---");
        System.out.println("--------------------------------------------------");

        for (int i = 15; i <= 200; i++) {
            
            int quadrado = i * i;
            
            System.out.println("O quadrado de " + i + " é: " + quadrado);
        }

        System.out.println("--------------------------------------------------");
        System.out.println("Fim do programa!");
    }
}