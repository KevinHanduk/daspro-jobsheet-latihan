import java.util.Scanner;
public class Pegawai_04 {
    public static int cariJamTerbanyak(int[] jamKerja) {
        int jamTerlama = 0;
        for (int i = 0; i < jamKerja.length; i++) {
            if (jamKerja[i] > jamTerlama) {
                jamTerlama = jamKerja[i];
            }
        }
        return jamTerlama;
    }
    public static String tentukanStatusLembur(int totalJam) {
        String status;
            if (totalJam > 40) {
                status = "LEMBUR";
            } else {
                status = "TIDAK LEMBUR";
            }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.print("Masukkan jumlah pegawai : ");
            int jumlahPegawai = sc.nextInt();
            int[][] jamKerja = new int[jumlahPegawai][5];
            int tertinggi = 0;
            int jamTerlama = -1;
            for (int i = 0; i < jumlahPegawai; i++) {
                int total = 0;
                for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Masukkan jam kerja pegawai ke-" + (i + 1) + " hari ke " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam kerja tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                total += jamKerja[i][j];
                }
                System.out.println("Jam kerja terbanyak pegawai ke-" + (i + 1) + " : " + cariJamTerbanyak(jamKerja[i]));
                String status = tentukanStatusLembur(total);
                System.out.println("Status lembur pegawai ke-" + (i + 1) + " : " + status);
            }
            for (int j = 0; j < 5; j++) {
                int totalHari = 0;
                for (int i = 0; i < jumlahPegawai; i++) {
                    totalHari += jamKerja[i][j];
                }
                System.out.println("Total jam kerja semua pegawai hari ke- : " + (j + 1) + " adalah " + totalHari);
                if (totalHari > jamTerlama) {
                    jamTerlama = totalHari;
                    tertinggi = j + 1;
                }
            }
            System.out.println("Jam kerja tertinggi pada hari ke-" + tertinggi);
        sc.close();
    }
}