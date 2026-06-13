import java.util.Scanner;

public class coletaNota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        // Acumuladores declarados e inicializados ANTES do laço
        double soma = 0;
        double maior = -1; // qualquer nota válida (0-10) será > -1
        double menor = 11; // qualquer nota válida (0-10) será > -1
        int qtd = 0;


        // Leitura ANTES do while — padrão "primed loop"
        System.out.println("Nota (ou -1 para sair): ");
        double nota = sc.nextDouble();


        // Laço: roda enquanto o usuário não digitar o sentinela -1
        while (nota != -1) {


            // Valida: notas fora de [0, 10] são ignoradas
            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida - ignorada.");
            } else {

                soma += nota;
                qtd++;


                // Atualiza extremos a cada nota válida
                if (nota > maior) maior = nota;
                if (nota < menor) menor = nota;
            }


            // Nova leitura NO FINAL do corpo — mantém o padrão primed loop
            System.out.print("Próxima nota (-1 para sair): ");
            nota = sc.nextDouble();

        }

        // Guarda de segurança: evita divisão por zero
        if (qtd > 0)
            System.out.printf("Notas = %d  Soma = %.1f  Maior = %.1f  Menor = %.1f%n",
                    qtd, soma, maior, menor);
        else
            System.out.println("Nenhuma nota válida informada.");

        sc.close();

    }
}
