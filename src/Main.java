import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite iznos u eurima:");
        double iznos = sc.nextDouble();

        // pretvaramo u cente
        int centi = (int) Math.round(iznos * 100);

        // vrijednost novcanice i kovanice u centima
        int[] vrijednosti = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        String[] nazivi = {"500", "200", "100", "50", "20", "10", "5", "2", "1", "0.50", "0.20", "0.10", "0.05", "0.02", "0.01"};

        System.out.println("Mora se uzvratiti:");
        System.out.println();

        for (int i = 0; i < vrijednosti.length; i++) {
            int broj = centi / vrijednosti[i];
            if (broj > 0) {
                System.out.println("*" + broj + "*" + nazivi[i]);
                centi = centi % vrijednosti[i];
            }
        }
    }
}