import java.util.Scanner;

public class primos {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Listar primos até: ");
        int n   = sc.nextInt();
        int qtd = 0;  // contador de primos encontrados

        System.out.printf("Primos até %d:%n", n);

        // Laço externo: cada candidato de 2 até n
        for (int c = 2; c <= n; c++) {

            boolean primo = true;  // presume primo até provar o contrário

            // Laço interno otimizado: só vai até √c  (i*i <= c)
            for (int i = 2; i * i <= c; i++) {
                if (c % i == 0) {
                    primo = false;
                    break;  // achou divisor — inutíl continuar testando
                }
            }

            if (primo) {
                System.out.printf("%4d", c);
                // Pré-incrementa qtd e verifica: quebra a cada 10 primos
                if (++qtd % 10 == 0) System.out.println();
            }
        }

        System.out.printf("%n%nTotal: %d primos encontrados.%n", qtd);
        sc.close();
    }
}