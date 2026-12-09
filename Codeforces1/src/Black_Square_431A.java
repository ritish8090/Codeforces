import java.util.*;
public class Black_Square_431A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int[] a = new int[4];

            for (int i = 0; i < 4; i++) {
                a[i] = sc.nextInt();
            }

            String s = sc.next();
            int sum = 0;

            for (int i = 0; i < s.length(); i++) {
                sum += a[s.charAt(i) - '1'];
            }

            System.out.println(sum);

            sc.close();
        }
}
