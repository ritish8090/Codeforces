import java.util.*;
public class Second_Price_Auction_386A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int max = -1;
            int secondMax = -1;
            int index = -1;

            for (int i = 1; i <= n; i++) {
                int x = sc.nextInt();

                if (x > max) {
                    secondMax = max;
                    max = x;
                    index = i;
                } else if (x > secondMax) {
                    secondMax = x;
                }
            }

            System.out.println(index + " " + secondMax);

            sc.close();
        }
}
