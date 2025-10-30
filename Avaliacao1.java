import java.util.Scanner;

public class Avaliacao1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        //Entrada notas

        for (int i = 0; i < 8; i++) {

            System.out.print("digite a nota" + (i + 1) + ":");

            notas[i] = sc.nextDouble();
        }


// calcule das medias bimestrais

        double bimestre1 = (notas[0] + notas[1]) / 2;
        double bimestre2 = (notas[2] + notas[3]) / 2;
        double bimestre3 = (notas[4] + notas[5]) / 2;
        double bimestre4 = (notas[6] + notas[7]) / 2;

        //calculo das médias semestrais

        double semestre1=(bimestre1+bimestre2)/2;
        double semestre2=(bimestre3+bimestre4)/2;

        //médiafinal

        double mediafinal = (semestre1+semestre2)/2;

        //saida formatada

        System.out.println("/n---Resultados---");

        System.out.printf("1 bimestre: %.2f%n",bimestre1);

        System.out.printf("2 bimestre: %.2f%n",bimestre2);

        System.out.printf("1 semestre: %.2f%n",semestre1);

        System.out.println("-------------------");

        System.out.printf("3 bimestre: %.2f%n",bimestre3);

        System.out.printf("4 bimestre: %.2f%n",bimestre4);

        System.out.printf("2 semestre: %.2f%n",semestre2);

        System.out.println("--------------------");

        System.out.printf("média final: %.2f%n",mediafinal);

        sc.close();

    }
}
