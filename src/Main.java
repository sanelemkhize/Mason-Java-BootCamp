import oop.PartOne;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


    }

    public static void exerciseOne() {
        int n = 5646665;
        int count = 0;

        while(n > 0) {
            int rem = n % 10;
            if(rem == 6) count++;
            n /= 10;
        }
        System.out.println(count);
    }

}
