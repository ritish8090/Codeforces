import java.util.*;
public class Inna_and_Choose_Options_400A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();

            while (t-- > 0) {
                String s = sc.next();
                int count = 0;
                StringBuilder sb = new StringBuilder();

                for (int a = 1; a <= 12; a++) {
                    if (12 % a != 0) continue;

                    int b = 12 / a;

                    for (int j = 0; j < b; j++) {
                        boolean valid = true;

                        for (int i = 0; i < a; i++) {
                            if (s.charAt(i * b + j) != 'X') {
                                valid = false;
                                break;
                            }
                        }

                        if (valid) {
                            count++;
                            sb.append(" ").append(a).append("x").append(b);
                            break;
                        }
                    }
                }

                System.out.println(count + sb.toString());
            }

            sc.close();
        }
}
