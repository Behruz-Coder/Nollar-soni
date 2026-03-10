import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long n = input.nextLong();
        int count = 0;
        while (n%10 == 0 && n != 0){
            n /= 10;
            count++;
        }
        System.out.println(count);
        }
    }
