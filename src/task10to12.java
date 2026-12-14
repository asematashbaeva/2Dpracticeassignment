public class task10to12 {

        public static void main(String[] args) {

            // Task 10
            int[][] arr1 = {
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 9}
            };

            int sum = 0;

            System.out.println("Task 10:");
            System.out.print("Main diagonal: ");

            for (int i = 0; i < 3; i++) {
                System.out.print(arr1[i][i] + " ");
                sum += arr1[i][i];
            }

            System.out.println();
            System.out.println("Sum = " + sum);

            System.out.println();

            // Task 11
            int[][] arr2 = {
                    {1, -2, 3},
                    {-4, 5, -6},
                    {7, -8, 9}
            };

            System.out.println("Task 11:");
            System.out.println("Before:");

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(arr2[i][j] + " ");
                }
                System.out.println();
            }

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (arr2[i][j] < 0) {
                        arr2[i][j] = 0;
                    }
                }
            }

            System.out.println("After:");

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(arr2[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println();

            // Task 12
            int[][] scores = {
                    {80, 90, 85, 95},
                    {70, 75, 80, 85},
                    {90, 95, 100, 85}
            };

            int total = 0;
            int max = scores[0][0];

            System.out.println("Task 12:");

            for (int i = 0; i < 3; i++) {
                int studentSum = 0;

                for (int j = 0; j < 4; j++) {
                    studentSum += scores[i][j];
                    total += scores[i][j];

                    if (scores[i][j] > max) {
                        max = scores[i][j];
                    }
                }

                double average = studentSum / 4.0;

                System.out.println("Student " + (i + 1) +
                        " average = " + average);
            }

            System.out.println("Class maximum = " + max);

            double overallAverage = total / 12.0;

            System.out.println("Overall average = " + overallAverage);
        }
    }

