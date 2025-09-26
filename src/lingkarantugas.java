import java.util.InputMismatchException;
import java.util.Scanner;


public class lingkarantugas {
    private static final double PI = 3.14159;

    public static double hitungLuas(double r) {
        assert r > 0 : "Jari-jari harus positif";
        return PI * r * r;
    }

    public static double hitungJariJari(double luas) {
        assert luas > 0 : "Luas harus positif";
        return Math.sqrt(luas / PI);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("=== Program Lingkaran ===");
            System.out.println("1. Hitung Luas Lingkaran");
            System.out.println("2. Hitung Jari-jari Lingkaran");
            System.out.print("Pilih menu (1/2): ");

            int pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1 -> {
                    System.out.print("Masukkan jari-jari: ");
                    double r = scanner.nextDouble();


                    if (r <= 0) {
                        System.out.println("Error: jari-jari harus lebih dari 0");
                    } else {
                        double luas = hitungLuas(r);
                        System.out.println("Luas lingkaran = " + luas);
                    }
                }
                case 2 -> {
                    System.out.print("Masukkan luas lingkaran: ");
                    double luas = scanner.nextDouble();


                    if (luas <= 0) {
                        System.out.println("Error: luas harus lebih dari 0");
                    } else {
                        double r = hitungJariJari(luas);
                        System.out.println("Jari-jari lingkaran = " + r);
                    }
                }
                default -> System.out.println("Menu tidak valid. Silakan pilih 1 atau 2.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Input tidak valid. Harus berupa angka.");
        } finally {
            scanner.close();
        }
    }
}
