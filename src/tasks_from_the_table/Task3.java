package tasks_from_the_table;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print(
                    "Введите количество элементов массива: "
            );

            int n = scanner.nextInt();

            byte[] array = new byte[n];

            int sum = 0;

            for (int i = 0; i < n; i++) {

                System.out.print(
                        "Введите элемент массива: "
                );

                array[i] = scanner.nextByte();

                sum += array[i];
            }

            if (sum > Byte.MAX_VALUE ||
                    sum < Byte.MIN_VALUE) {

                throw new ArithmeticException(
                        "Сумма выходит за границы типа byte"
                );
            }

            System.out.println(
                    "Сумма элементов: " + sum
            );

        } catch (InputMismatchException e) {

            System.out.println(
                    "Ошибка: введена строка вместо числа "
                            + "или число вне диапазона byte."
            );

        } catch (ArithmeticException e) {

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
