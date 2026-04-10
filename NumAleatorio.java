import java.util.Random;
import java.util.Scanner;

public class NumAleatorio {
    public NumAleatorio() {
   }
    public static void main (String[] args) {
        Random gerador = new Random();
        Scanner scanner = new Scanner(System.in);
        int numero = gerador.nextInt(31);
        System.out.println("Bem vindo ao jogo de ACERTE O NUMERO!!");

        while (true) {
            System.out.print("Digite um numero inteiro de 0 a 30: ");
            int num_digitado = scanner.nextInt();
            if (num_digitado == numero) {
                System.out.println("ACERTOU!!");
                System.out.println("Quer jogar denovo?");
                System.out.print("[1] Para continuar [2] Para sair: ");
                int continuar = scanner.nextInt();

                if (continuar == 1) { 
                    numero = gerador.nextInt(31);
                    continue; 
                } 
                
                else if (continuar == 2) { 
                    break;
                }
            }

            else if ( num_digitado > numero && num_digitado <= 30) {
                System.out.println("O numero escondido é menor que " + num_digitado);
            } 
            else if ( num_digitado < numero && num_digitado <= 30) {
                System.out.println("O numero escondido é maior que " + num_digitado);
            } 
            else {
                System.out.println("Digite um numero entre 0 e 30");
            }
        }
        scanner.close();
    }
}