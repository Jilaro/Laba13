package tasks_from_the_table;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введите количество элементов массива: ");
            int n = scanner.nextInt();

            int[] array = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Введите элемент массива: ");
                array[i] = scanner.nextInt();
            }

            int sum = 0;
            int count = 0;

            for (int value : array) {
                if (value > 0) {
                    sum += value;
                    count++;
                }
            }

            if (count == 0) {
                throw new ArithmeticException("Положительные элементы отсутствуют");
            }

            double average = (double) sum / count;
            System.out.println("Среднее значение положительных элементов: " + average);

        } catch (InputMismatchException e) {
            System.out.println("Ошибка: введена строка вместо числа или число не подходит по типу.");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Работа программы завершена.");
        }
    }
}
