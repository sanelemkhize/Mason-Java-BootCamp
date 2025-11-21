package arrays;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int[] arr =  new int[6];

        for(int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }

        for (int j : arr) {
            System.out.print(j + " ");
        }


    }
}