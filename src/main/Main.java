package main;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import operacoes.*;

public class Main {

    private static final Map<Character, Operacao> operacoes = new HashMap<>();
   // Select
    static {
        operacoes.put('1', new Soma());
        operacoes.put('2', new Multiplicacao());
        operacoes.put('3', new Subtracao());
        operacoes.put('4', new Divisao());

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
        	// Options
            mostrarMenu();

            char escolha = sc.next().charAt(0);

            if (escolha == 'x' || escolha == 'X') {
                System.out.println("Saindo da Calculadora... Até mais!");
                break;
            }

            if (!operacoes.containsKey(escolha)) {
                System.out.println("❌ Operação inválida! Tente novamente.\n");
                continue;
            }

            System.out.print("Digite o primeiro número: ");
            double valor1 = sc.nextDouble();

            System.out.print("Digite o segundo número: ");
            double valor2 = sc.nextDouble();

            Operacao op = operacoes.get(escolha);

            try {
                double resultado = op.calcular(valor1, valor2);
                System.out.println("Resultado da " + op.getNome() + ": " + resultado);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
            }

            System.out.println("------------------------------\n");
        }

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("== Calculadora ==");
        System.out.println("Escolha a operação:");
        System.out.println("1 - Soma");
        System.out.println("2 - Multiplicação");
        System.out.println("3 - Subtração");
        System.out.println("4 - Divisão");
        System.out.println("X - Sair");
        System.out.print("Opção: ");
    }
}
