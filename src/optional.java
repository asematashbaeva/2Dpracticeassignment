public class optional {
    public static void main(String[] args) {

        // Task 1
        int[][] arr1 = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        int maxSum = 0;
        int maxRow = 0;

        System.out.println("Task 1:");

        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 4; j++) {
                sum += arr1[i][j];
            }

            System.out.println("Row " + (i + 1) + " sum = " + sum);

            if (sum > maxSum) {
                maxSum = sum;
                maxRow = i;
            }
        }

        System.out.println("Row with largest sum = " + (maxRow + 1));
        System.out.println();

        // Task 2
        int[][] arr2 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int[][] arr3 = new int[3][2];

        System.out.println("Task 2:");
        System.out.println("Original matrix:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr2[i][j] + " ");
                arr3[j][i] = arr2[i][j];
            }
            System.out.println();
        }

        System.out.println("New matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        // Task 3
        int[][] a = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int[][] b = {
                {10, 20, 30},
                {40, 50, 60}
        };

        int[][] c = new int[2][3];

        System.out.println("Task 3:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                c[i][j] = a[i][j] + b[i][j];
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
