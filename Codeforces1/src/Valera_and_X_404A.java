import java.util.*;
public class Valera_and_X_404A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            String[] a = new String[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.next();
            }

            char diagonal = a[0].charAt(0);
            char other = a[0].charAt(1);

            boolean valid = diagonal != other;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    char ch = a[i].charAt(j);

                    if (i == j || i + j == n - 1) {
                        if (ch != diagonal) {
                            valid = false;
                        }
                    } else {
                        if (ch != other) {
                            valid = false;
                        }
                    }
                }
            }

            System.out.println(valid ? "YES" : "NO");

            sc.close();
        }
}
