import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char op;
        int contas = 0; // conta somente os cálculos bem-sucedidos

        // do-while: o menu aparece PELO MENOS UMA VEZ antes da condição ser testada
        do {
            System.out.print("Num1 operador (+ - */ 0=sair) Num2: ");
            double a = sc.nextDouble();
            op = sc.next().charAt(0);

            if (op == 0) break;

            double b = sc.nextDouble();

            switch (op) {

                case '+':
                    System.out.printf("= %.2f%n", a + b);
                    contas++;
                    break;
                case '-':
                    System.out.printf("= %.2f%n", a - b);
                    contas++;
                    break;
                case '*':
                    System.out.printf("= %.2f%n", a * b);
                    contas++;
                    break;
                case '/':
                    // Em Java, divisão double por zero retorna Infinity — não lança exceção!
                    // Validamos manualmente para dar mensagem amigável
                    if (b == 0) System.out.println("Erro: divisão por zero!");
                    else {
                        System.out.printf("= %.4f%n", a / b);
                        contas++;
                    }
                    break;
                default:
                    System.out.println("Operador desconhecido: " + op);
            }

            // Condição avaliada APÓS o corpo — repete enquanto op não for '0'
        } while (op != '0');

        System.out.printf("%d cálculo(s) realizado(s). Até logo!%n", contas);
        sc.close();
    }
}


