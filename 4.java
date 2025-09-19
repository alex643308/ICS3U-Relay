import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int[] dice = {1, 4, 6, 2, 2, 5, 3, 6, 1, 2, 4, 6, 6, 5, 3, 2, 1, 4, 5, 6};
        int count = 0;
        int count2 = 0;
        int count3 = 0;
        int count4 = 0;
        int count5 = 0;
        int count6 = 0;
        int target = 1;
        for (int num : dice) {
            if (num == target) {
                count++;
            }
        }
        int target2 = 2;
        for (int num : dice) {
            if (num == target2) {
                count2++;
            }
        }
        int target3 = 3;
        for (int num : dice) {
            if (num == target3) {
                count3++;
            }
        }
        int target4 = 4;
        for (int num : dice) {
            if (num == target4) {
                count4++;
            }
        }
        int target5 = 5;
        for (int num : dice) {
            if (num == target5) {
                count5++;
            }
        }
        int target6 = 6;
        for (int num : dice) {
            if (num == target6) {
                count6++;
            }
        }
        System.out.println("Number " + target + " appears " + count + " times.");
        System.out.println("Number " + target2 + " appears " + count2 + " times.");
        System.out.println("Number " + target3 + " appears " + count3 + " times.");
        System.out.println("Number " + target4 + " appears " + count4 + " times.");
        System.out.println("Number " + target5 + " appears " + count5 + " times.");
        System.out.println("Number " + target6 + " appears " + count6 + " times.");
    }
}

