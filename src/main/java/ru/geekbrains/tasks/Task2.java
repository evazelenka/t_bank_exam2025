package ru.geekbrains.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Task2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder string = new StringBuilder();
        int t = Integer.parseInt(reader.readLine());

        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            String[] str = reader.readLine().split(" ");
            int[] array = new int[n];
            for (int j = 0; j < n; j++) {
                array[j] = Integer.parseInt(str[j]);
            }
            string.append(whoWins(array)).append("\n");
        }
        System.out.println(string);
        reader.close();
    }

    public static String whoWins(int[] array){
        Arrays.sort(array);
        boolean valid = true;
        long g = 0;

        for (int i = 0; i < array.length; i++) {
            int pos = i +1;
            if (array[i] > pos){
                valid = false;
                break;
            }
            g += (pos - array[i]);
        }
        if (!valid){
            return "Second";
        } else {
            if (g % 2 == 0){
                return "Second";
            } else return "First";
        }
    }
}
