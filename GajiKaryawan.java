import java.util.Scanner;

public class GajiKaryawan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String nama;
        char golongan;
        int jamKerja;
        int gajiPokok = 0;
        int tunjangan = 0;
        int lembur;
        int totalGaji;

        // Input data
        System.out.print("Masukkan Nama Karyawan : ");
        nama = input.nextLine();

        System.out.print("Masukkan Golongan (A/B/C) : ");
        golongan = input.next().charAt(0);

        System.out.print("Masukkan Jumlah Jam Kerja : ");
        jamKerja = input.nextInt();

        // Menentukan gaji berdasarkan golongan
        if (golongan == 'A' || golongan == 'a') {
            gajiPokok = 5000000;
            tunjangan = 500000;

        } else if (golongan == 'B' || golongan == 'b') {
            gajiPokok = 6500000;
            tunjangan = 700000;

        } else if (golongan == 'C' || golongan == 'c') {
            gajiPokok = 8000000;
            tunjangan = 1000000;

        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

        // Menghitung lembur
        if (jamKerja > 173) {
            lembur = (jamKerja - 173) * 20000;
        } else {
            lembur = 0;
        }

        // Menghitung total gaji
        totalGaji = gajiPokok + tunjangan + lembur;

        // Output
        System.out.println("\n===== DATA GAJI KARYAWAN =====");
        System.out.println("Nama Karyawan : " + nama);
        System.out.println("Golongan      : " + golongan);
        System.out.println("Gaji Pokok    : Rp " + gajiPokok);
        System.out.println("Tunjangan     : Rp " + tunjangan);
        System.out.println("Lembur        : Rp " + lembur);
        System.out.println("Total Gaji    : Rp " + totalGaji);

        input.close();
    }
}