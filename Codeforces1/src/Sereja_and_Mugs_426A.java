
import java.util.*;
public class Sereja_and_Mugs_426A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int s = sc.nextInt();

            int sum = 0;
            int max = 0;

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();

                sum += x;
                max = Math.max(max, x);
            }

            if (sum - max <= s) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }

            sc.close();
        }
}
