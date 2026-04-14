import java.util.Scanner;

public class triangulovalido {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // declaração de variáveis

        double lado1;
        double lado2;
        double lado3;

        // entrada de dados

        System.out.print("Digite o primeiro lado do triângulo ---> ");
        lado1 = sc.nextDouble();
        System.out.print("Digite o segundo lado do triângulo ---> ");
        lado2 = sc.nextDouble();
        System.out.print("Digite o terceiro lado do triângulo ---> ");
        lado3 = sc.nextDouble();

        // processamento de dados e saída

        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2)
        {
            System.out.println("Os valores informados formam um triângulo");
        }

        else {
            System.out.println("Os valores informados NÃO formam um triângulo");
        }


    }
}
