import java.util.Scanner;

public class O2b {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {

            System.out.println("Oppgi poengsum: ");
                int poeng = in.nextInt();

                if (poeng <= -1 || 100 < poeng) {
                    System.out.println("Ikke gyldig poengsum - Prøv igjen.");
                } else if (poeng >= 90 && poeng <= 100) {
                    System.out.println("Karakteren A");
                } else if (poeng >= 80 && poeng <= 89) {
                    System.out.println("Karakteren B");
                } else if (poeng >= 60 && poeng <= 79) {
                    System.out.println("Karakteren C");
                } else if (poeng >= 50 && poeng <= 59) {
                    System.out.println("Karakteren D");
                } else if (poeng >= 40 && poeng <= 49) {
                    System.out.println("Karakteren E");
                } else {
                    boolean stryk = poeng >= 0 && poeng <= 39;
                    System.out.println("Karakteren F - Tilbake på skolebenken");
                }
            }
    }
}

