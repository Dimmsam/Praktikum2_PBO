public class RekamMedis {
    private Pasien pasien;
    private Dokter dokter;
    private String diagnosa;

    public RekamMedis(Pasien pasien, Dokter dokter) {
        this.pasien = pasien;
        this.dokter = dokter;
        this.diagnosa = "Belum ada";
    }

    public String getDiagnosa() {
        return diagnosa;
    }

    public void setDiagnosa(String diagnosa) {
        this.diagnosa = diagnosa;
        // Update penyakit pasien juga
        pasien.setPenyakit(diagnosa);
    }

    public void tampilkanRekam() {
        System.out.println("=== REKAM MEDIS ===");
        System.out.println("Pasien: " + pasien.getNama());
        System.out.println("Dokter: " + dokter.getNama());
        System.out.println("Diagnosa: " + diagnosa);
        System.out.println("==================");
    }
}
