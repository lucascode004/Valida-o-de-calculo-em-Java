import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Insira um numero");
        var num1 = scanner.nextInt();
        System.out.println("Insira um numero");
        var num2 = scanner.nextInt();

        int result = 100;

        for (;;) {
            if(num1 + num2 != result){
                System.out.println("Errado, insira o numero novamente: ");
                var tent1 = scanner.nextInt();
                System.out.println("Agora insira outro de novo: ");
                var tent2 = scanner.nextInt();
                if (tent1 + tent2 == result){
                    System.out.println("PARABÉNS, recuperou o prejuizo");
                    break;
                }
                else{
                    System.out.println("Reprovado");
                    break;
                }

            }

            if(num1 + num2 == result){
                System.out.println("Parabéns, você acertou!");
                break;
            }
        }
    }
}