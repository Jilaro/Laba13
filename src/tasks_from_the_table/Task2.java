package tasks_from_the_table;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        try {

            System.out.print(
                    "Введите номер столбца: "
            );

            int column = scanner.nextInt();

            if (column < 0 ||
                    column >= matrix[0].length) {

                throw new ArrayIndexOutOfBoundsException(
                        "Столбца с таким номером не существует"
                );
            }

            System.out.println(
                    "Столбец:"
            );

            for (int[] ints : matrix) {

                System.out.println(
                        ints[column]
                );
            }

        } catch (InputMismatchException e) {

            System.out.println(
                    "Ошибка: введена строка вместо числа."
            );

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println(
                    "Ошибка: " + e.getMessage()
            );

        } catch (Exception e) {

            System.out.println(
                    "Ошибка: " + e.getMessage()
            );

        } finally {

            scanner.close();

            System.out.println(
                    "Работа программы завершена."
            );
        }
    }
}
