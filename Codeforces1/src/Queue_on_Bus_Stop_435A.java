import java.util.*;
public class Queue_on_Bus_Stop_435A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int m = sc.nextInt();

            int buses = 1;
            int curr = 0;

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();

                if (curr + x > m) {
                    buses++;
                    curr = x;
                } else {
                    curr += x;
                }
            }

            System.out.println(buses);

            sc.close();
        }
}
