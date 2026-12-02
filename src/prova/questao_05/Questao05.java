package prova.questao_05;

import java.util.Scanner;

/**
 * Questão 5 - Controle de temperatura dos silos.
 * Lógica procedural estruturada dentro do main.
 */
public class Questao05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados + validação
        System.out.print("Quantidade de silos a validar: ");
        int qtd = sc.nextInt();

        if (qtd <= 0) {
            System.out.println("Erro: a quantidade de silos deve ser maior que zero.");
            sc.close();
            return; // encerra o programa
        }

        double soma = 0;
        double maior = 0;
        int alertas = 0;

        // Estrutura de repetição: exatamente qtd vezes
        for (int i = 1; i <= qtd; i++) {
            System.out.print("Temperatura do silo " + i + " (°C): ");
            double temp = sc.nextDouble();

            soma += temp;

            if (temp > 30) {          // estritamente acima de 30°C
                alertas++;
            }
            if (i == 1 || temp > maior) { // primeira leitura inicia o maior (aceita negativas)
                maior = temp;
            }
        }

        double media = soma / qtd;

        // Saída de dados
        System.out.println();
        System.out.println("===== Resultado =====");
        System.out.printf("Temperatura média dos silos: %.2f °C%n", media);
        System.out.println("Silos em estado de alerta (> 30 °C): " + alertas);
        System.out.printf("Maior temperatura registrada: %.2f °C%n", maior);

        sc.close();
    }
}
