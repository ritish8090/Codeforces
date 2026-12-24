import java.util.*;
public class Pasha_and_Hamsters_421A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();

            boolean[] arthur = new boolean[n + 1];

            for (int i = 0; i < a; i++) {
                arthur[sc.nextInt()] = true;
            }

            for (int i = 0; i < b; i++) {
                sc.nextInt();
            }

            for (int i = 1; i <= n; i++) {
                System.out.print((arthur[i] ? 1 : 2) + " ");
            }

            sc.close();
        }
}
