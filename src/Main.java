
public class Main {
    public static void main(String[] args) {

        // Task 1
        int[][] arr1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Task 1:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        // Task 2
        int[][] arr2 = {
                {5, 10, 15},
                {20, 25, 30}
        };

        System.out.println("Task 2:");
        System.out.println(arr2[1][2]);

        arr2[0][1] = 99;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        // Task 3
        int[][] arr3 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int sum = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                sum += arr3[i][j];
            }
        }

        System.out.println("Task 3:");
        System.out.println("Sum = " + sum);
    }
}
