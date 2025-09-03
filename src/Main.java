import java.util.Arrays;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //ВЛОЖЕННЫЕ ЦИКЛЫ
        //8.8.
        // Напечатать полную таблицу умножения в виде
        //1 х 1 = 1 / 2 x 1 = 2 / 9 x 1 = 9
        //1 х 2 = 2 / 2 x 2 = 4 / 9 x 2 = 18
        //1 х 9 = 9 / 2 х 9 = 18 / 9 х 9 = 81
        /*for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.println(i + " * " + j + " = " + i * j + "   ");
            }
            System.out.println();

        }*/
        /*8.7. Напечатать полную таблицу умножения в виде:
        1 х 1 = 1 1 х 2 = 2  1 х 9 = 9
        2 х 1 = 2 2 х 2 = 4  2 х 9 = 18
        9 х 1 = 9 9 х 2 = 18  9 х 9 = 81*/

        /*for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.print(j + " * " + i + " = " + i * j + "   ");
            }
            System.out.println();
        }*/




        //8.15. Известны баллы, полученные в соревнованиях по пятиборью каждым из
        //восьми спортсменов по каждому виду спорта (рис. 8.7)
        int length = 5;
        int[] arr = new int[length];
        Random rd = new Random();
        int max = 0;
        int sum = 0;
        for (int i = 1; i <= 8; i++) {
            for (int k = 0; k < arr.length; k++) {
                arr[k] = rd.nextInt(10); // количество баллов за вид спорта от 1 до 10
                System.out.print(arr[k] + "  ");
                if (arr[k] > max) max = arr[k];
                if (i==1) sum += arr[k];
            }
            System.out.println();
        }
        System.out.println(max + " - максимальная оценка в таблице");
        System.out.println(sum + " - Сумма баллов 1 спортсмена");
        // с суммой сложновато...



    }
}