import java.util.*;
public class Subset_Selecting_2277A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();

            while (t-- > 0) {
                int n = sc.nextInt();
                int k = sc.nextInt();

                int[] freq = new int[n + 1];

                for (int i = 0; i < n; i++) {
                    freq[sc.nextInt()]++;
                }

                int available = 0;
                int mex = 0;

                for (int i = 0; i <= n; i++) {
                    available += freq[i];

                    if (freq[i] == 0 || available < k) {
                        break;
                    }

                    available -= k;
                    mex++;
                }

                System.out.println(mex);
            }

            sc.close();
        }
}
