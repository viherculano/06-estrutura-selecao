import java.util.Scanner;

public class exercicio5 {
    static void main() {

        //declaração de variáveis

        Scanner sc = new Scanner(System.in);
        double valortotal;
        double valorfinal;
        double desconto;

        //entrada de dados

        System.out.print("Digite o valor total da sua compra ---> ");
        valortotal = sc.nextDouble();

        //saída de dados

        if (valortotal > 1000) {

            desconto = valortotal * 15 / 100;
        }
        else {
            desconto = valortotal * 8 / 100;
        }
        valorfinal = valortotal - desconto;
        System.out.println("O valor da sua compra com desconto é ---> " + valorfinal);
        System.out.println("O valor do desconto foi de ---> R$" + desconto);
    }
}
