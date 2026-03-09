import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM LOGICALC FASTSEND===");

        System.out.println("Masukkan Nama Klien : ");
        String nama = input.nextLine();

        System.out.println("Masukkan Berat (Kg) : ");
        double berat = input.nextDouble();

        System.out.println("Masukkan Jarak (Km) : ");
        int jarak = input.nextInt();

        System.out.println("Masukkan Jumlah Box : ");
        int box = input.nextInt();

        int trukfull = box/150;
        int sisa = box%150;

        double tarifjar = 15000;
        double tarifber = 5500;

        double dasarbiaya = (tarifjar * jarak) + (tarifber * berat);
        double asuransi = dasarbiaya * 0.035;
        double total = dasarbiaya + asuransi;

        int jam = jarak / 60;
        int menit = jarak % 60;

        System.out.println("=== RESI PENGIRIMAN ===");
        System.out.println("Klien           : " + nama);
        System.out.println("Total Box       : " + box + " box");
        System.out.println("Kebutuhan Armada: [" + trukfull + "] Truk Penuh dan sisa [" + sisa + "] box via Pikap.");
        System.out.println("Estimasi Waktu  : [" + jam + "] Jam [" + menit + "] Menit (Asumsi 60km/jam)");

        System.out.println("=== RINCIAN BIAYA ===");
        System.out.println("Dasar Biaya     : Rp [" + dasarbiaya + "]");
        System.out.println("Asuransi (3.5%) : Rp [" + asuransi + "]");
        System.out.println("-----------------------------------");
        System.out.println("TOTAL BAYAR     : Rp [" + total + "]");
        System.out.println("===================================");

        input.close();

    }
}
