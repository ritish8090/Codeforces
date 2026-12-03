import java.util.*;
public class Flip_Flop_Sum_1778A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();

            while (t-- > 0) {
                int n = sc.nextInt();
                int prev = sc.nextInt();
                int sum = prev;
                int gain = -4;

                for (int i = 1; i < n; i++) {
                    int curr = sc.nextInt();
                    sum += curr;

                    gain = Math.max(gain, -2 * (prev + curr));

                    prev = curr;
                }

                System.out.println(sum + gain);
            }

            sc.close();
        }
}
