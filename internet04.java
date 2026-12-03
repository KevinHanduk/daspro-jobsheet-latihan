import java.util.Scanner;
public class internet04 {
    public static void tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            System.out.println("LAYAK");
        } else {
            System.out.println("TIDAK LAYAK");
        }
    }
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        for (double nilai : hasilUji) {
            total += nilai;
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hasilUji[] = new double[5];
        int jumlahGagal = 0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (mbps) : ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        System.out.println("Rata-rata kecepatan : " + rataRata + " mbps");
        tentukanStatus(rataRata);
        sc.close();
    }
}
