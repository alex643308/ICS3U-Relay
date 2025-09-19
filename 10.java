import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = {9, 2, 5, 1, 6, 3};
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;

                    System.out.println("the number fllowing the asceneding order:");
                    for (int num : array) {
                        System.out.println(num);
                        scanner.close();
                    }
                }

            }
        }
    }
}