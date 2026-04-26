import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Kasir {
    private Queue<Pelanggan> antrian = new LinkedList<>();
    private Stack<Pelanggan> riwayat = new Stack<>();

    // Tambah antrian
    public void tambahAntrian(Pelanggan p) {
        antrian.add(p);
        System.out.println("Data pelanggan ditambahkan ke antrian!");
    }   

    // Layani pelanggan
    public void layaniPelanggan() {
        if (antrian.isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            Pelanggan p = antrian.poll();
            System.out.println("Melayani pelanggan " + p.nomorAntrian + " (" + p.nama + ")");
            
            riwayat.push(p);
            System.out.println("Transaksi disimpan ke riwayat.");
        }
    }

    // Tampilkan antrian
    public void tampilkanAntrian() {
        if (antrian.isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("=== Daftar Antrian ===");
            for (Pelanggan p : antrian) {
                p.tampilkan();
            }
        }
    }

    // Tampilkan riwayat
    public void tampilkanRiwayat() {
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada transaksi.");
        } else {
            System.out.println("=== Riwayat Transaksi (Terbaru ke Lama) ===");
            for (int i = riwayat.size() - 1; i >= 0; i--) {
                riwayat.get(i).tampilkan();
            }
        }
    }

    public int getJumlahAntrian() {
        return antrian.size();
    }
}