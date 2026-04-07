import java.util.Scanner;

public class matematica04 {
    public static void main(String[] args) {

        // declaração de variáveis

        Scanner sc = new Scanner(System.in);
        double x;
        double y;

        // entrada de dados

        System.out.print("Digite o valor de x ---> ");
        x = sc.nextDouble();

        // processamento de dados

        if (x >= -5 && x <=5) {
            System.out.println("A expressão não pode ser calculada");
        }
        else {
            y = 8 / Math.sqrt(x * x - 25);
            System.out.println("y = " + y);
        }




    }
}
