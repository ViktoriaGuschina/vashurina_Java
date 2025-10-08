package aston;

import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner consoleTask1 = new Scanner(System.in);
        int a = consoleTask1.nextInt();
        int b = consoleTask1.nextInt();

        System.out.println(compareInts(a, b));
        System.out.println(sumInts(a, b));
        System.out.println(substractInts(a, b));
        System.out.println(multiplyInts(a, b));
        System.out.println(divideInts(a, b));

        Scanner consoleTask2 = new Scanner(System.in);

        String x = consoleTask2.nextLine();
        String z = consoleTask2.nextLine();

        System.out.println(compareLines(x, z));

        int [] array =  {1, 2, 3, 4, 5, 6, 7, 8, 9,10};
        Arrays.stream(array).filter(element->element % 2 == 0).forEach(System.out::println);

    }

    private static String compareInts(int a, int b) {
        if(a > b){
            return "a > b";
        }else if (a < b) {
            return "a < b";
        } else return "a = b";
    }

    private static int sumInts(int a, int b) {

        return a + b;
    }

    private static int substractInts(int a, int b) {

        return a - b;
    }

    private static int multiplyInts(int a, int b) {

        return a * b;
    }

    private static int divideInts(int a, int b) {

        return a / b;
    }

    private static String compareLines(String a, String b) {
        if(Objects.equals(a,b)) {
            return "Строки идентичны";
        } else return "Строки неидентичны";
    }
}