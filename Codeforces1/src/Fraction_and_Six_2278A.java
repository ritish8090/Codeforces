import java.util.*;
public class Fraction_and_Six_2278A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();

            while (t-- > 0) {
                int n = sc.nextInt();
                int m = sc.nextInt();

                String a = sc.next();
                String b = sc.next();

                int[] freq = new int[26];

                for (char ch : a.toCharArray()) {
                    freq[ch - 'a']++;
                }

                for (char ch : b.toCharArray()) {
                    freq[ch - 'a']--;
                }

                freq['s' - 'a']--;
                freq['i' - 'a']--;
                freq['x' - 'a']--;

                boolean possible = true;

                for (int x : freq) {
                    if (x != 0) {
                        possible = false;
                        break;
                    }
                }

                System.out.println(possible ? "YES" : "NO");
            }

            sc.close();
        }
}
