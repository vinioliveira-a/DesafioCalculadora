package desafio;

import java.util.Scanner;

public class DesafioCalculadora {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

			// Entradas
			System.out.println("Digite o primeiro Número: ");
			double valor1 = scanner.nextDouble();
			scanner.nextLine();

			System.out.println("Digite o segundo Número: ");
			double valor2 = scanner.nextDouble();
			scanner.nextLine();

			System.out.println("Digite a operação (+, -, *, /, %): ");
			String operacao = scanner.nextLine();

			// Cálculo
			double resultado = operacao.equals("+") ? valor1 + valor2 : 
			operacao.equals("-") ? valor1 - valor2 :
			operacao.equals("*") ? valor1 * valor2 :
			operacao.equals("/") ? valor1 / valor2 :
			operacao.equals("%") ? valor1 % valor2 : 0;

			// Retornar erro
			boolean erro = valor2 == 0 && operacao.equals("/");

			boolean operacaoInvalida = !operacao.equals("+") && 
			!operacao.equals("-") &&
			!operacao.equals("*") &&
			!operacao.equals("/") &&
			!operacao.equals("%");

			// Saída
			System.out.printf(operacaoInvalida ? "Erro: Operador Inválido": erro ? "Erro: Divisão por zero!" : "Resultado: %.2f %s %.2f = %.2f"
				, valor1, operacao, valor2, resultado
			);
		scanner.close();
	}
}