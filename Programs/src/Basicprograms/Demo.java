package Basicprograms;

import java.util.Scanner;

public class Demo {

    public static int LS(int[] arr, int search) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == search) {
                System.out.println("Element found at index " + i);
                return i;
            }
        }
        System.out.println("Element not found");
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {12, 34, 56, 77, 88, 99, 100};
        Scanner scan = new Scanner(System.in);
     //   System.out.println"The array is:"+arr[]);
        System.out.println("Enter the element to search");
        int search = scan.nextInt();
        LS(arr, search);
        scan.close();
    }
}