package Programa;

import Dominio.Calculadora;

import java.util.Scanner;

public class calculadoraTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        System.out.println("Bem-vindo a calculadora\uD83D\uDCDF");

        System.out.println("\n-OBS: Por enquanto só calculamos com 2 números e só com operações básicos.");

        boolean rodando = true;
        while(rodando) {

            System.out.print("\nDigite um número: ");
            calc.setN1(sc.nextDouble());

            sc.nextLine();
            System.out.print("\nDigite outro: ");
            calc.setN2(sc.nextDouble());

            System.out.println("\nOpções:\n1 - para soma\n2 - para subtração\n3 - para multiplicação\n4 - para divisão\n5 - sair");

            System.out.print("\nEscolha uma opção:");

            int opcao = sc.nextInt();

            switch (opcao){
                case 1:
                    calc.somar();
                    break;

                case 2:
                    calc.subtrair();
                    break;

                case 3:
                    calc.multi();
                    break;

                case 4:
                    calc.divi();
                    break;

                case 5:
                    rodando = false;


            }

            System.out.println("\nDeseja continuar no programa?\n1 - sim\n 2 - não");

            System.out.print("Escolha: ");
            int escolhaUsu = sc.nextInt();
            if(escolhaUsu == 1){
                System.out.println("Vamos la!\uD83E\uDD29");
            }

            else if(escolhaUsu == 2){
                System.out.println("Obrigado por utilizar o nosso programa, volte sempre!\uD83D\uDE4B\u200D♂\uFE0F");
                break;
            }

            else{
                System.out.println("\nOpção invalida.");
                break;
            }
        }
    }
}
