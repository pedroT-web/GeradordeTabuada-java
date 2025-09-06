package org.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int i = 1, numero = 0, resultado = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número desejado para vizualizar a sua tabuada: ");
        numero = scanner.nextInt();

        while(i <= 10){
            resultado = numero * i;

            System.out.println(numero + " X " + i + " = " + resultado + "\n");

            i += 1;
        }
    }
}
