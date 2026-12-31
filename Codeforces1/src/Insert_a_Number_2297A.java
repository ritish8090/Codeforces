import java.util.*;
public class Insert_a_Number_2297A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();

            while (t-- > 0) {
                int n = sc.nextInt();
                int x = sc.nextInt();

                long sum = 0;
                long ans = x;
                int max = 0;

                StringBuilder sb = new StringBuilder();

                for (int i = 0; i < n; i++) {
                    int a = sc.nextInt();

                    max = Math.max(max, a);
                    sum += max;

                    ans = Math.max(ans, sum) + Math.max(max, x);

                    sb.append(ans).append(" ");
                }

                System.out.println(sb.toString().trim());
            }

            sc.close();
        }
}
