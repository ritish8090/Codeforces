import java.util.*;
public class Mashmokh_and_Lights_415A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] ans = new int[n + 1];
            int last = n;

            for (int i = 0; i < m; i++) {
                int b = sc.nextInt();

                while (last >= b) {
                    ans[last] = b;
                    last--;
                }
            }

            for (int i = 1; i <= n; i++) {
                System.out.print(ans[i] + " ");
            }

            sc.close();
        }
}
