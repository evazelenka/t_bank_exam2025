package ru.geekbrains.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

/**
 * Вам дано четырехзначное число без ведущих нулей. Вам нужно
 * переставить в нем цифры таким образом, чтобы получившееся число
 * было минимально возможным и не содержало ведущих нулей.
 */
public class Task1 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String[] str = reader.readLine().split("");
        int[] array = new int[str.length];
        int nullsCounter = 0;
        for (int i = 0; i < array.length; i++) {
            array[i] = Integer.parseInt(str[i]);
            if (array[i] == 0) nullsCounter++;
        }
        if (nullsCounter == 3){
            int first = Arrays.stream(array).filter(v -> v !=0).findFirst().getAsInt();
            System.out.print(first);
            for (int i = 1; i < args.length; i++) {
                System.out.print(0);
            }
        } else if (nullsCounter == 0){
            int[] sorted = Arrays.stream(array).sorted().toArray();
            for (int i = 0; i < sorted.length; i++) {
                System.out.print(sorted[i]);
            }
        } else {
            int[] sorted = Arrays.stream(array).sorted().toArray();
            for (int i = 0; i < sorted.length; i++) {
                if (sorted[i] != 0){
                    int temp = sorted[0];
                    sorted[0] = sorted[i];
                    sorted[i] = temp;
                    break;
                }
            }
            for (int i = 0; i < sorted.length; i++) {
                System.out.print(sorted[i]);
            }
        }


        reader.close();
    }
}
