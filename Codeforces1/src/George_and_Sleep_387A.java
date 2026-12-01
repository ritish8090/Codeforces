import java.util.*;
public class George_and_Sleep_387A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String[] s = sc.next().split(":");
            String[] t = sc.next().split(":");

            int current = Integer.parseInt(s[0]) * 60
                    + Integer.parseInt(s[1]);

            int sleep = Integer.parseInt(t[0]) * 60
                    + Integer.parseInt(t[1]);

            int ans = (current - sleep + 1440) % 1440;

            System.out.printf("%02d:%02d\n", ans / 60, ans % 60);

            sc.close();
        }
}
