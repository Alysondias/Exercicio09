import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int massa;
        double altura,imc;
        System.out.print("Digite seu peso: ");
        massa = sc.nextInt();
        System.out.print("Digite sua altura: ");
        altura = sc.nextDouble();
        
        imc = massa/(altura*altura);
        System.out.printf("Seu IMC é:%.2f ", imc);
    }
}