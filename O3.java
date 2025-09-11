import java.util.Scanner;
public class O3 {

    public static void main(String[] args) {
    /* Beregne fakultet. Lag et program som leser inn
    inn ett heltall n > 0, beregner verdien n! (n fakultet)
    og skriver verdien til n! ut på skjermen, der n! = 1* 2* 3 .. *
    (n-1)*n.
     */

        Scanner in = new Scanner(System.in);

        System.out.print("Oppgi heltall: ");
        int h = in.nextInt();

        int n = 1;

        for (int i = h; i >= 1; i--) {
            n = n * i;

        }
        System.out.print("n! = " + n);
    }
}