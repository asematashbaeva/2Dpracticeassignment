import java.util.Scanner;
public class task4to7 {
        public static void main(String[] args) {

            // Task 4
            int[][] arr1 = {
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 9}
            };

            int even = 0;
            int odd = 0;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (arr1[i][j] % 2 == 0) {
                        even++;
                    } else {
                        odd++;
                    }
                }
            }

            System.out.println("Task 4:");
            System.out.println("Even: " + even);
            System.out.println("Odd: " + odd);

            System.out.println();

            // Task 5
            int[][] arr2 = {
                    {12, 5, 8, 20},
                    {3, 15, 7, 25},
                    {10, 2, 18, 6}
            };

            int min = arr2[0][0];
            int max = arr2[0][0];

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    if (arr2[i][j] < min) {
                        min = arr2[i][j];
                    }

                    if (arr2[i][j] > max) {
                        max = arr2[i][j];
                    }
                }
            }

            System.out.println("Task 5:");
            System.out.println("Smallest: " + min);
            System.out.println("Largest: " + max);

            System.out.println();

            // Task 6
            Scanner input = new Scanner(System.in);

            int[][] arr3 = new int[2][3];

            System.out.println("Task 6:");
            System.out.println("Enter 6 numbers:");

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 3; j++) {
                    arr3[i][j] = input.nextInt();
                }
            }

            System.out.println("Matrix:");

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(arr3[i][j] + " ");
                }
                System.out.println();
            }
        }
    }


