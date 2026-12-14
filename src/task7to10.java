
import java.util.Scanner;

public class task7to10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Task 7
        int[][] arr1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Task 7:");

        for (int j = 0; j < 3; j++) {
            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum += arr1[i][j];
            }

            System.out.println("Column " + (j + 1) + " sum = " + sum);
        }

        System.out.println();

        // Task 8
        int[][] arr2 = {
                {5, 10, 15},
                {20, 25, 30},
                {35, 40, 45}
        };

        System.out.println("Task 8:");
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int count = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr2[i][j] > number) {
                    count++;
                }
            }
        }

        System.out.println("Greater values: " + count);

        System.out.println();

        // Task 9
        int[][] arr3 = {
                {1, 5, 3},
                {4, 5, 6},
                {7, 8, 5}
        };

        System.out.println("Task 9:");
        System.out.print("Enter a number to find: ");
        int search = input.nextInt();

        boolean found = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr3[i][j] == search && !found) {
                    System.out.println("Row: " + i);
                    System.out.println("Column: " + j);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Not found");
        }

        input.close();
    }
}

