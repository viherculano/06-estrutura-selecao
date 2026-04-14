import java.util.Scanner;

public class temperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // declaração de variáveis

        double temperatura;

        // entrada de dados

        System.out.print("Informe a temperatura em graus Celsius ---> ");
        temperatura = sc.nextDouble();

        // processamento e saída de dados

        if (temperatura < 20) {
            System.out.println("A temperatura de hoje está FRIA");
        }
        else {
            System.out.println("A temperatura de hoje está QUENTE");
        }
    }
}
