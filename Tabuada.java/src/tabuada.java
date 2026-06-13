import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int n = sc.nextInt();

        System.out.println("Até quantas vezes? ");
        int limite = sc.nextInt();


        System.out.printf("═══ Tabuada do %d ═══%n", n);

        for (int i = 0; i <= limite; i++) {
            System.out.printf("%2d x %2d = %3d%n", n, i, n * i);
        }
        sc.close();

    }
}
