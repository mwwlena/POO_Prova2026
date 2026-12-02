package prova.questao_08;

import java.util.Scanner;

public class AppNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno[] alunos = new Aluno[3];

        // Cadastro dos 3 alunos
        for (int i = 0; i < alunos.length; i++) {
            System.out.println("--- Aluno " + (i + 1) + " ---");
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Nota 1: ");
            double n1 = sc.nextDouble();
            System.out.print("Nota 2: ");
            double n2 = sc.nextDouble();
            System.out.print("Nota 3: ");
            double n3 = sc.nextDouble();
            sc.nextLine(); // consome a quebra de linha pendente

            alunos[i] = new Aluno(nome, n1, n2, n3);
        }

        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;

        System.out.println();
        System.out.println("===== Alunos =====");
        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].toString());

            String situacao = alunos[i].obterSituacao();
            if (situacao.equals("aprovado")) {
                aprovados++;
            } else if (situacao.equals("em recuperação")) {
                recuperacao++;
            } else {
                reprovados++;
            }
        }

        System.out.println();
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Em recuperação: " + recuperacao);
        System.out.println("Reprovados: " + reprovados);

        sc.close();
    }
}
