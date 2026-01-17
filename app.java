import java.util.*;

class Main {
    public static void main(String[] args) {

        int n = 10; // max candies
        int k = 5;  // refill threshold
        int m = n;  // current candies

        Scanner sc = new Scanner(System.in);

        while (true) {

            if (m <= k) {
                System.out.println("JAR has only " + m + " candies. Refilling...");
                m = n;
            }

            System.out.println("NUMBER OF CANDIES AVAILABLE : " + m);
            System.out.print("Enter number of candies you want: ");
            int input = sc.nextInt();

            if (input <= 0 || input > m) {
                System.out.println("INVALID INPUT");
            } else {
                m -= input;
                System.out.println("NUMBER OF CANDIES SOLD : " + input);
                System.out.println("NUMBER OF CANDIES LEFT : " + m);
            }

            System.out.println();
        }
    }
}
