import java.util.*;
public class Eugeny_and_Array_302A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int m = sc.nextInt();

            int pos = 0, neg = 0;

            for (int i = 0; i < n; i++) {
                if (sc.nextInt() == 1) {
                    pos++;
                } else {
                    neg++;
                }
            }

            int pairs = Math.min(pos, neg);
            StringBuilder sb = new StringBuilder();

            while (m-- > 0) {
                int l = sc.nextInt();
                int r = sc.nextInt();

                int len = r - l + 1;

                if (len % 2 == 0 && len / 2 <= pairs) {
                    sb.append(1);
                } else {
                    sb.append(0);
                }

                sb.append('\n');
            }

            System.out.print(sb);
            sc.close();
        }
}
