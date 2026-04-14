import java.util.Scanner;

public class anobissexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // declaração de variáveis

        int ano;

        // entrada de dados

        System.out.print("Informe o ano ---> ");
        ano = sc.nextInt();

        // processamento e saída de dados

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)){
            System.out.println("É um ano bissexto!!");
        }
        else {
            System.out.println("Não é um ano bissexto!!");
        }
    }
}
