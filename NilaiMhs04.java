import java.util.Scanner;
public class NilaiMhs04 {
    static int jumlahlulus = 0;
    static int jumlahTidakLulus = 0;
    public static double hitungNilaiAkhir(double nilaiKuis, double nilaiUTS, double nilaiUAS, double[] nilaiTugas) {
        double totalTugas = 0;
        for (double nilai : nilaiTugas) {
            totalTugas += nilai;
        }
        double rataRataTugas = totalTugas / nilaiTugas.length;
        double nilaiAkhir = (0.35 * nilaiKuis) + (0.15 * nilaiUTS) + (0.3 * nilaiUAS) + (0.2 * rataRataTugas);
        return nilaiAkhir;
    }
    public static String tentukanStatus(double nilai) {
        if (nilai >= 50) {
            jumlahlulus++;
            return "LULUS";
        } else {
            jumlahTidakLulus++;
            return "TIDAK LULUS";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nilaiKuis = 0;
        double nilaiUTS = 0;
        double nilaiUAS = 0;
        double[] nilaiTugas = new double[5];
        boolean tambahMahasiswa;
        do {
            System.out.print("nama mahasiswa : ");
            String nama = sc.next(); 
            do {
                System.out.print("nilai Kuis : ");
                nilaiKuis = sc.nextDouble();
                System.out.print("nilai UTS : ");
                nilaiUTS = sc.nextDouble();
                System.out.print("nilai UAS : ");
                nilaiUAS = sc.nextDouble();
                for (int j = 0; j < 5; j++) {
                    System.out.print("nilai Tugas ke-" + (j + 1) + " : ");
                    nilaiTugas[j] = sc.nextDouble();
                    if (nilaiTugas[j] < 0 || nilaiTugas[j] > 100) {
                        System.out.println("Nilai tugas tidak valid, ulangi!");
                        j--;
                    }
                }
                if (nilaiKuis < 0 || nilaiKuis > 100 || nilaiUTS < 0 || nilaiUTS > 100 || nilaiUAS < 0 || nilaiUAS > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (nilaiKuis < 0 || nilaiKuis > 100 || nilaiUTS < 0 || nilaiUTS > 100 || nilaiUAS < 0 || nilaiUAS > 100);
            double nilaiAkhir = hitungNilaiAkhir(nilaiKuis, nilaiUTS, nilaiUAS, nilaiTugas);
            String status = tentukanStatus(nilaiAkhir);
            System.out.println("Nilai Akhir: "+ nama + " adalah " + nilaiAkhir);
            System.out.println("Status: "+ status);
            System.out.println("Tambah Mahasiswa (Y/N)?");
            tambahMahasiswa = sc.next().equalsIgnoreCase("Y");
        } while (tambahMahasiswa);
        System.out.println("jumlah mahasiswa: " + (jumlahlulus + jumlahTidakLulus));
        System.out.println("Jumlah lulus: " + jumlahlulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
        sc.close();
    }
}