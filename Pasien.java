public class Pasien {
    private String nama;
    private int umur;
    private String penyakit;

    public Pasien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
        this.penyakit = "Belum diperiksa";
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getPenyakit() {
        return penyakit;
    }

    public void setPenyakit(String penyakit) {
        this.penyakit = penyakit;
    }

    public void tampilkanInfo() {
        System.out.println("Pasien: " + nama + ", Umur: " + umur + ", Penyakit: " + penyakit);
    }
}
