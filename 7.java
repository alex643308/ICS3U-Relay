import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String sentence =  "Beavers build clever dams in cold rivers";
        int count = 0;
        for (char c : sentence.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                count++;
            }
        }
        System.out.println("amount of vowels:" + count );

        }
        }
