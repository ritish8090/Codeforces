import java.util.*;
public class Coder_384A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            System.out.println((n * n + 1) / 2);

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if ((i + j) % 2 == 0) {
                        sb.append('C');
                    } else {
                        sb.append('.');
                    }
                }
                sb.append('\n');
            }

            System.out.print(sb);

            sc.close();
        }
}
