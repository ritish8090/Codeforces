import java.util.*;
public class Deletion_Game_2301A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();

            while (t-- > 0) {
                int n = sc.nextInt();
                int[] a = new int[n];

                for (int i = 0; i < n; i++) {
                    a[i] = sc.nextInt();
                }

                int ans = 0;

                for (int i = n - 1; i >= 1; i--) {
                    int l = 0;
                    int h = i - 1;

                    while (l <= h) {
                        int sum = a[l] + a[h];

                        if (sum == a[i]) {
                            ans++;
                            break;
                        } else if (sum < a[i]) {
                            l++;
                        } else {
                            h--;
                        }
                    }
                }

                System.out.println(ans);
            }

            sc.close();
        }
}
