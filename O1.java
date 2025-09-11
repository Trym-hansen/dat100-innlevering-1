import java.util.Scanner;

public class O1 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Oppgi årsinntekt: ");
        int inntekt = in.nextInt();

        double trinnSkatt = 0;

        if (inntekt <= 217400) {
            System.out.print("Ingen trinnskatt!");
        }


         else if (inntekt < 306050) {
            trinnSkatt = (inntekt - 217400) * 0.017;

        }
         else if (inntekt < 697150) {
            trinnSkatt = (inntekt - 306051) * 0.04
                    + (306051 - 217400) * 0.017;
        }
         else if (inntekt < 942400) {
            trinnSkatt = (inntekt - 697151) * 0.137
                    + (697150 - 306051) * 0.04
                    + (306050 - 217401) * 0.017;
        }

         else if (inntekt < 1410750) {
            trinnSkatt = (inntekt - 942401) * 0.167
                        + (942400 - 697151) * 0.137
                        + (697150 - 306051) * 0.04
                        + (306050 - 217401) * 0.017;
            }
         else {
            trinnSkatt = (inntekt - 1410751) * 0.177
                    + (1410750 - 942401) * 0.167
                    + (942400 - 697151) * 0.137
                    + (697150 - 306051) * 0.04
                    + (306050 - 217401) * 0.017;
         }
        if (trinnSkatt > 0) {
        System.out.print("Skatt å betale: " + trinnSkatt + " kroner");
        }

    }
}