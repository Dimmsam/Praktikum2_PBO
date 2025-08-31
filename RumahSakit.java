import java.util.Scanner;

public class RumahSakit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM RUMAH SAKIT ===");

        // Input data pasien
        System.out.print("Masukkan nama pasien: ");
        String namaPasien = input.nextLine();

        System.out.print("Masukkan umur pasien: ");
        int umurPasien = input.nextInt();
        input.nextLine();

        Pasien pasien = new Pasien(namaPasien, umurPasien);

        // Input data dokter
        System.out.print("Masukkan nama dokter: ");
        String namaDokter = input.nextLine();

        System.out.print("Masukkan spesialisasi dokter: ");
        String spesialisasi = input.nextLine();

        Dokter dokter = new Dokter(namaDokter, spesialisasi);

        // Tampilkan info
        System.out.println("\n=== INFO TERDAFTAR ===");
        pasien.tampilkanInfo();
        dokter.tampilkanInfo();

        // Buat rekam medis
        RekamMedis rekam = new RekamMedis(pasien, dokter);

        // Input diagnosa dan biaya
        System.out.print("\nMasukkan diagnosa: ");
        String diagnosa = input.nextLine();

        // Set data rekam medis
        rekam.setDiagnosa(diagnosa);

        // Tampilkan rekam medis final
        System.out.println();
        rekam.tampilkanRekam();

        input.close();
    }
}