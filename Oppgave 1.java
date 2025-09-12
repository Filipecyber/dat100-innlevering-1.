import java.util.Scanner;

public class Trinnskatt2025 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn bruttoinntekt: ");
        double inntekt = scanner.nextDouble();
        double trinnskatt = 0;

        // 
        if (inntekt > 217400) {
            double beløp = Math.min(inntekt, 306050) - 217400;
            trinnskatt += beløp * 0.017;
        }

        // Trinn 2
        if (inntekt > 306050) {
            double beløp = Math.min(inntekt, 697150) - 306050;
            trinnskatt += beløp * 0.04;
        }

        // Trinn 3
        if (inntekt > 697150) {
            double beløp = Math.min(inntekt, 942400) - 697150;
            trinnskatt += beløp * 0.137;
        }

        // Trinn 4
        if (inntekt > 942400) {
            double beløp = Math.min(inntekt, 1410750) - 942400;
            trinnskatt += beløp * 0.167;
        }

        // Trinn 5
        if (inntekt > 1410750) {
            double beløp = inntekt - 1410750;
            trinnskatt += beløp * 0.177;
        }

        System.out.printf("Trinnskatt å betale: %.2f kr%n", trinnskatt);
    }
}
