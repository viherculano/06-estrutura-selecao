import java.util.Scanner;

public class media {
    static void main() {

        //declaração de variáveis

        Scanner sc = new Scanner(System.in);

        double nota1;
        double nota2;
        double media;

        //entrada de dados

        System.out.print("Digite a sua primeira nota ---> ");
        nota1 = sc.nextDouble();
        System.out.print("Digite a sua segunda nota ---> ");
        nota2 = sc.nextDouble();

        // processamento de dados

        media = (nota1 + nota2) / 2;

        //saída de dados

        System.out.println("A sua média é igual a ---> " + media);

        if (media >= 6) {
            System.out.println("Você está aprovado <3");
        }
        else {
            System.out.println("Você está reprovado :(");
        }

    }
}
