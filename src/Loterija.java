import java.util.Random;
import java.util.Scanner;

public class Loterija {

    public static boolean arSkirtingi(int skaicius) {
        String nr = String.valueOf(skaicius);

        for (int i = 0; i < nr.length(); i++) {
            for (int j = i + 1; j < nr.length(); j++) {
                if (nr.charAt(i) == nr.charAt(j)) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean arLaimingas(int skaicius) {
        String nr = String.valueOf(skaicius);

        if (!arSkirtingi(skaicius)) {
            return false;
        }

        int suma1 = nr.charAt(0) - '0' + nr.charAt(1) - '0' + nr.charAt(2) - '0';

        int suma2 = nr.charAt(3) - '0' + nr.charAt(4) - '0' + nr.charAt(5) - '0';

        return suma1 == suma2;
    }

    public static void main(String[] args) {

        Scanner ivestis = new Scanner(System.in);
        System.out.println("Įveskite šešiaženklį bilieto numerį, visi skaitmenys turi būti skirtingi: ");
        int bilietas = ivestis.nextInt();

        if (bilietas < 100000 || bilietas > 999999) {
            System.out.println("Skaičius turi būti šešiaženklis!");
            return;
        }
        else if (!arSkirtingi(bilietas)) {
            System.out.println("Skaitmenys turi būti skirtingi!");
            return;
        }

        if (arLaimingas(bilietas)) {
            System.out.println("Bilietas yra laimingas!");
        }
        else {
            System.out.println("Bilietas nėra laimingas!");
        }

        Random random = new Random();

        int skaicius;
        int bandymai = 0;

        do {
            skaicius = 100000 + random.nextInt(900000);
            bandymai++;
        } while (!arLaimingas(skaicius));

        System.out.println("Laimingas bilietas: " + skaicius);
        System.out.println("Bandymų skaičius: " + bandymai);

    }
}
