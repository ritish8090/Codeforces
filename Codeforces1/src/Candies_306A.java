import java.util.*;
public class Candies_306A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int m = sc.nextInt();

            int q = n / m;
            int r = n % m;

            for (int i = 0; i < m; i++) {
                if (i < m - r) {
                    System.out.print(q + " ");
                } else {
                    System.out.print((q + 1) + " ");
                }
            }

            sc.close();
        }
}
