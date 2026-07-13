import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner unos = new Scanner(System.in);
        System.out.println("Unesite iznos u eurima:");
        double iznosEura = unos.nextDouble();

        int centi = (int) Math.round(iznosEura * 100);

        int[] vrijednosti = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        String[] nazivi   = {"500 EUR", "200 EUR", "100 EUR", "50 EUR", "20 EUR", "10 EUR",
                "5 EUR", "2 EUR", "1 EUR", "0.50 EUR", "0.20 EUR", "0.10 EUR",
                "0.05 EUR", "0.02 EUR", "0.01 EUR"};

        for (int i = 0; i < vrijednosti.length; i++) {
            int broj = centi / vrijednosti[i];
            if (broj > 0) {
                System.out.println(broj + " x " + nazivi[i]);
            }
            centi = centi % vrijednosti[i];
        }
    }
}
