import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("--- CALCULADORA JAVA ---");

        System.out.println("Digite o primeiro número: ");
        double num1 = leitor.nextDouble();

        System.out.print("Digite o operador (+, -, *, /): ");
        char operacao = leitor.next().charAt(0);

        System.out.print("Digite o segundo número: ");
        double num2 = leitor.nextDouble();

        double resultado = 0;

        switch (operacao) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                if (num2 != 0){
                    resultado = num1 / num2;
                }else {
                    System.out.println("Erro: Não é possível dividir por zero!");
                }
                break;
            default:
                System.out.println("Operação inválida!");
        }
        System.out.println("O resultado é: " + resultado);
        leitor.close();
    }
}