import java.util.*;
public class Valera_and_Antique_Items_441A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int v = sc.nextInt();

            ArrayList<Integer> ans = new ArrayList<>();

            for (int i = 1; i <= n; i++) {
                int k = sc.nextInt();
                boolean possible = false;

                for (int j = 0; j < k; j++) {
                    int price = sc.nextInt();

                    if (price < v) {
                        possible = true;
                    }
                }

                if (possible) {
                    ans.add(i);
                }
            }

            System.out.println(ans.size());

            for (int x : ans) {
                System.out.print(x + " ");
            }

            System.out.println();
            sc.close();
        }
}
