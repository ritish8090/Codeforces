import java.util.*;
public class Playing_with_Dice_378A {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int a = sc.nextInt();
            int b = sc.nextInt();

            int win = 0, draw = 0, lose = 0;

            for (int i = 1; i <= 6; i++) {
                int d1 = Math.abs(a - i);
                int d2 = Math.abs(b - i);

                if (d1 < d2) {
                    win++;
                } else if (d1 == d2) {
                    draw++;
                } else {
                    lose++;
                }
            }

            System.out.println(win + " " + draw + " " + lose);

            sc.close();
        }
}
