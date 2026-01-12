import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number;
        while (true) {
            try {
                System.out.println("Zadaj cislo od 1 po 10: ");
                number = scanner.nextInt();

                if (number >= 1 && number <= 10) {
                    break;
                } else {
                    System.out.println("Cislo nie je v rozmedzi 1 az 10!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Musis zadat cislo!");
                scanner.nextLine();
            }
        }

        int[][] table = new int[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                table[i][j] = 5;
                System.out.print(table[i][j]);
            }
            System.out.println();
        }

        System.out.println("-----");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                table[i][j] = i + 1;
                System.out.print(table[i][j]);
            }
            System.out.println();
        }

        System.out.println("-----");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                table[i][j] = j + 1;
                System.out.print(table[i][j]);
            }
            System.out.println();
        }

        System.out.println("-----------");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                table[i][j] = i + j;
                System.out.printf("%2d", table[i][j]);
            }
            System.out.println();
        }

        System.out.println("-----------------");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                table[i][j] = i * j;
                System.out.printf("%3d", table[i][j]);
            }
            System.out.println();
        }

        System.out.println("-----------------------");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                table[i][j] = (i + 1) * (j + 1);
                System.out.printf("%4d", table[i][j]);
            }
            System.out.println();
        }
    }
}