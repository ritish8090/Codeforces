import java.util.*;
public class Start_Up_420A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String s = sc.next();
            String mirror = "AHIMOTUVWXY";

            int left = 0;
            int right = s.length() - 1;

            while (left <= right) {
                if (s.charAt(left) != s.charAt(right) ||
                        mirror.indexOf(s.charAt(left)) == -1) {
                    System.out.println("NO");
                    return;
                }

                left++;
                right--;
            }

            System.out.println("YES");

            sc.close();
        }
}
