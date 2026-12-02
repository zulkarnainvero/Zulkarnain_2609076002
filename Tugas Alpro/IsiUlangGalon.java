import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class IsiUlangGalon {

    // Konfigurasi harga (silakan ubah sesuai kebutuhan)
    static final int HARGA_PER_GALON = 5000;       // Rp per galon
    static final int HARGA_GALON_BARU = 40000;     // Rp jika beli galon kosong
    static final int BIAYA_ANTAR = 3000;           // Rp per pengantaran
    static final int MIN_GRATIS_ANTAR = 5;         // gratis antar jika >= 5 galon
    static final double DISKON_MEMBER = 0.05;      // 5%
    static final int MIN_DISKON_JUMLAH = 10;       // diskon jumlah jika >= 10 galon
    static final double DISKON_JUMLAH = 0.10;      // 10%

    static final NumberFormat RUPIAH =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    static String rp(double nilai) {
        return RUPIAH.format(nilai);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== SISTEM BIAYA ISI ULANG GALON ===");

        System.out.print("Nama pelanggan          : ");
        String nama = in.nextLine().trim();

        System.out.print("Jumlah galon isi ulang  : ");
        int jumlah = in.nextInt();
        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0.");
            in.close();
            return;
        }

        System.out.print("Beli galon baru (jumlah, 0 jika tidak): ");
        int galonBaru = in.nextInt();
        if (galonBaru < 0) galonBaru = 0;

        System.out.print("Member? (y/n)           : ");
        boolean member = in.next().equalsIgnoreCase("y");

        System.out.print("Diantar? (y/n)          : ");
        boolean diantar = in.next().equalsIgnoreCase("y");

        // Perhitungan
        double subtotalIsi = (double) jumlah * HARGA_PER_GALON;
        double subtotalBaru = (double) galonBaru * HARGA_GALON_BARU;

        double diskonJumlah = jumlah >= MIN_DISKON_JUMLAH ? subtotalIsi * DISKON_JUMLAH : 0;
        double diskonMember = member ? (subtotalIsi - diskonJumlah) * DISKON_MEMBER : 0;
        double biayaAntar = (diantar && jumlah < MIN_GRATIS_ANTAR) ? BIAYA_ANTAR : 0;

        double total = subtotalIsi + subtotalBaru - diskonJumlah - diskonMember + biayaAntar;

        // Struk
        System.out.println("\n---------- STRUK ----------");
        System.out.println("Pelanggan      : " + nama);
        System.out.printf("Isi ulang      : %d x %s = %s%n", jumlah, rp(HARGA_PER_GALON), rp(subtotalIsi));
        if (galonBaru > 0)
            System.out.printf("Galon baru     : %d x %s = %s%n", galonBaru, rp(HARGA_GALON_BARU), rp(subtotalBaru));
        if (diskonJumlah > 0)
            System.out.println("Diskon jumlah  : -" + rp(diskonJumlah));
        if (diskonMember > 0)
            System.out.println("Diskon member  : -" + rp(diskonMember));
        if (diantar)
            System.out.println("Biaya antar    : " + (biayaAntar == 0 ? "GRATIS" : rp(biayaAntar)));
        System.out.println("---------------------------");
        System.out.println("TOTAL          : " + rp(total));

        // Pembayaran
        System.out.print("\nUang dibayar   : ");
        double bayar = in.nextDouble();
        if (bayar < total) {
            System.out.println("Uang kurang " + rp(total - bayar));
        } else {
            System.out.println("Kembalian      : " + rp(bayar - total));
            System.out.println("Terima kasih!");
        }
        in.close();
    }
}