public class Calculator {

    public static void main(String[] args) {
        System.out.println("Test Operasi Integer\n");

        testPenjumlahan();
        testPengurangan();
        testPerkalian();
        testPembagian();
    }

    public static void testPenjumlahan() {
        System.out.println("Penjumlahan");

        int hasil1 = BaseCalculator.tambah(10, 5);
        System.out.println("10 + 5 = " + hasil1);

        int hasil2 = BaseCalculator.tambah(100, 50);
        System.out.println("100 + 50 = " + hasil2);

        int hasil3 = BaseCalculator.tambah(-10, 5);
        System.out.println("-10 + 5 = " + hasil3);

        System.out.println();
    }

    public static void testPengurangan() {
        System.out.println("Pengurangan");

        int hasil1 = BaseCalculator.kurang(10, 5);
        System.out.println("10 - 5 = " + hasil1);

        int hasil2 = BaseCalculator.kurang(100, 50);
        System.out.println("100 - 50 = " + hasil2);

        int hasil3 = BaseCalculator.kurang(-10, 5);
        System.out.println("-10 - 5 = " + hasil3);

        System.out.println();
    }

    public static void testPerkalian() {
        System.out.println("Perkalian");

        int hasil1 = BaseCalculator.kali(5, 10);
        System.out.println("5 x 10 = " + hasil1);

        int hasil2 = BaseCalculator.kali(12, 0);
        System.out.println("12 x 0 = " + hasil2);

        System.out.println();
    }

    public static void testPembagian() {
        System.out.println("Pembagian");

        int hasil1 = BaseCalculator.bagi(10, 5);
        System.out.println("10 / 5 = " + hasil1);

        int hasil2 = BaseCalculator.bagi(12, 3);
        System.out.println("12 / 3 = " + hasil2);

        System.out.println();
    }
}
