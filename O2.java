import java.util.Scanner;

public class O2 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Oppgi poengsum: ");
        int poeng = in.nextInt();

        if (poeng <= -1 || 100 < poeng) {
            System.out.print("Ikke gyldig poengsum - Prøv igjen.");
        } else if (poeng >= 90 && poeng <= 100) {
            System.out.print("Karakteren A");
        } else if (poeng >= 80 && poeng <= 89) {
            System.out.print("Karakteren B");
        } else if (poeng >= 60 && poeng <= 79) {
            System.out.print("Karakteren C");
        } else if (poeng >= 50 && poeng <= 59) {
            System.out.print("Karakteren D");
        } else if (poeng >= 40 && poeng <= 49) {
            System.out.print("Karakteren E");
        } else {
            boolean stryk = poeng >= 0 && poeng <= 39;
            System.out.print("Karakteren F - Tilbake på skolebenken");
        }
    }
}
