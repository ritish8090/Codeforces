import java.util.*;
public class Soroban_363A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            do {
                int digit = n % 10;
                StringBuilder sb = new StringBuilder();

                if (digit >= 5) {
                    sb.append("-O|");
                } else {
                    sb.append("O-|");
                }

                int rem = digit % 5;

                for (int i = 0; i < rem; i++) {
                    sb.append('O');
                }

                sb.append('-');

                for (int i = rem; i < 4; i++) {
                    sb.append('O');
                }

                System.out.println(sb);

                n /= 10;

            } while (n > 0);

            sc.close();
        }
}
