import java.util.Scanner;

public class calculoMedias {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        //declarar variaveis para armazenar as notas
        double[] notas = new double[8];

        //entrada de notas
        System.out.println("digite as 8 notas anuais:");
        for (int i = 0; i < 8; i++) {
            System.out.print("nota" + (i + 1) + ":");
            notas[i] = scanner.nextDouble();
        }
        //calcular medias bimestrais
        double mediaBimestral1 = (notas[0] + notas[1]) / 2;
        double mediaBimestral2 = (notas[2] + notas[3]) / 2;
        double mediaBimestral3 = (notas[4] + notas[5]) / 2;
        double mediaBimestral4 = (notas[6] + notas[7]) / 2;

//calcular medias semestrais
        double mediasSemestral1 = (mediaBimestral1 + mediaBimestral2) / 2;
        double mediasSemestral2 = (mediaBimestral3 + mediaBimestral4) / 2;

        //calcular media final

        double mediaFinal = (mediasSemestral1 + mediasSemestral2) / 2;

// imprimir resultados

        System.out.println("\nResultados:");
        System.out.println("Média Bimestral 1: " + mediaBimestral1);
        System.out.println("Média Bimestral 2: " + mediaBimestral2);
        System.out.println("Média Bimestral 3: " + mediaBimestral3);
        System.out.println("Média Bimestral 4: " + mediaBimestral4);
        System.out.println("Média Semestral 1: " + mediasSemestral1);
        System.out.println("Média Semestral 2: " + mediasSemestral2);
        System.out.println("Media Final: " + mediaFinal);
    }
}
