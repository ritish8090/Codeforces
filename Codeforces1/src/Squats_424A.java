import java.util.*;
public class Squats_424A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            char[] a = sc.next().toCharArray();

            int count = 0;

            for (char ch : a) {
                if (ch == 'X') {
                    count++;
                }
            }

            int target = n / 2;
            int ans = Math.abs(count - target);

            for (int i = 0; i < n && count != target; i++) {
                if (count > target && a[i] == 'X') {
                    a[i] = 'x';
                    count--;
                } else if (count < target && a[i] == 'x') {
                    a[i] = 'X';
                    count++;
                }
            }

            System.out.println(ans);
            System.out.println(new String(a));

            sc.close();
        }

}
