import java.util.Scanner;

public class FakultetIterativ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn et heltall n (> 0): ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Ugyldig input. n må være > 0.");
            return;
        }

        long resultat = 1;
        for (int i = 2; i <= n; i++) {
            resultat *= i;
        }

        System.out.println(n + "! = " + resultat);
    }
}
