package string;

import java.util.Scanner;

public class DuplicateSpaces {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String result = str.replaceAll(" +", " ");

        System.out.println(result);
    }
}