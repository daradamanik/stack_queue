class Pelanggan {
    String nomorAntrian;
    String nama;
    double totalBelanja;

    public Pelanggan(String nomorAntrian, String nama, double totalBelanja) {
        this.nomorAntrian = nomorAntrian;
        this.nama = nama;
        this.totalBelanja = totalBelanja;
    }

    public void tampilkan() {
        System.out.println(nomorAntrian + " - " + nama + " - Rp" + totalBelanja);
    }
}