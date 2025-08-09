import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // VETORES (ARRAY)
        // 5 IDADES
        // VARIAVEL QUE GUARDA UMA LISTA DE COISAS "IDADE" POR EXEMPLO
        // TODO ARRAY TEM UM LIMITE FIXO DE COISAS

//        int[] idades = new int[5]; // criando um vetor de num inteiro
//
//        idades[0] = 12;
//        idades[1] = 45;
//        idades[2] = 21;
//        idades[3] = 27;
//        idades[4] = 19;
//
//        for (int i = 0; i < idades.length; i++) {
//
//            System.out.println(idades[i]);
//
//        }
//        // preencha o vetor de nomes e liste todos os nomes com o for
//
//        Scanner sc = new Scanner(System.in);
//
//        String[] nomes = new String[10]; // criando um vetor de texto
//        nomes[0] = "Julia";
//        nomes[1] = "Marcos";
//        nomes[2] = "Leandro";
//        nomes[3] = "Maria";
//        nomes[4] = "Fernanda";
//        nomes[5] = "Joao";
//        nomes[6] = "Felipe";
//        nomes[7] = "Joice";
//        nomes[8] = "Fernando";
//        nomes[9] = "Marta";
//
//        for (int n = 0; n < nomes.length; n++) {
//            nomes[n] = sc.nextLine();
//            System.out.println(nomes[n]);

        // exercicio
//        int num[] = new int[5];
//
//        num[0] = 10;
//        num[1] = 20;
//        num[2] = 30;
//        num[3] = 40;
//        num[4] = 50;
//
//        for (int i = 0; i < num.length; i++) {
//            System.out.println(num[i]);
//        }

        //exercicio 2

//        Scanner sc = new Scanner(System.in);
//
//        int posicoes[] = new int[10];
//
//        for (int i = 0; i < posicoes.length; i++) {
//            System.out.println("Informe um valor: ");
//            posicoes[i] = sc.nextInt();
//        }
//        for (int i = 0; i < 10; i++) {
//            System.out.println(posicoes[i]);
//
//        }

        // exercicio 3

//        Scanner sc = new Scanner(System.in);
//
//        int pos[] = new int[4];
//        int soma = 0;
//
//        for (int i = 0; i < 4; i++) {
//            System.out.println("informe um valor: ");
//            pos[i] = sc.nextInt();
//
//            soma += pos[i];
//
//        }
//        System.out.println("A soma de todos os numeros eh: " + soma);

        // exercicio 4

//        Scanner sc = new Scanner(System.in);
//
//        int[] num = new int[6];
//        int maior = 0;
//
//        for (int i = 0; i < num.length; i++) {
//            System.out.println("Digite um numero: ");
//            num[i] = sc.nextInt();
//            if (num[i] > maior) {
//                maior = num[i];
//            }
//        }
//        System.out.println(maior);

        // exercicio 5

        Scanner sc = new Scanner(System.in);
        int par = 0;
        int[] numInt = new int[3];

        for (int i = 0; i < numInt.length; i++) {
            System.out.println("Digite um numero inteiro: ");
            numInt[i] = sc.nextInt();

            if (numInt[i] % 2 == 0) {
                par = numInt[i];

        }
            System.out.println("Total de numeros par: " + numInt[i]);


        }

    }
}
