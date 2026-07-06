import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        int num = scr.nextInt();
        int arr[] = new int[num];
        for (int i = 0; i < num; i++) {
            arr[i] = scr.nextInt();
        }
        for (int j = 0; j < num; j++) {
            System.out.print(arr[j]);
        }
    }
}