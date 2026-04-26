import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Kasir kasir = new Kasir();

        // Data awal
        kasir.tambahAntrian(new Pelanggan("A001", "Andi", 125000));
        kasir.tambahAntrian(new Pelanggan("A002", "Budi", 90000));
        kasir.tambahAntrian(new Pelanggan("A003", "Citra", 150000));

        int pilihan;
        char lanjut;

        do {
            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    do {
                        System.out.print("Masukkan Nomor Antrian: ");
                        String nomor = input.nextLine();

                        System.out.print("Masukkan Nama Pelanggan: ");
                        String nama = input.nextLine();

                        System.out.print("Masukkan Total Belanja: ");
                        double total = input.nextDouble();
                        input.nextLine();

                        Pelanggan p = new Pelanggan(nomor, nama, total);
                        kasir.tambahAntrian(p);

                        // cek jumlah antrian
                        if (kasir.getJumlahAntrian() < 5) {
                            System.out.println("Jumlah antrian masih kurang dari 5");
                            System.out.println("Silakan tambahkan pelanggan lagi.");
                        }

                    } while (kasir.getJumlahAntrian() < 5);

                    System.out.println("Jumlah antrian sudah ada 5 atau lebih.");
                    break;

                case 2:
                    kasir.layaniPelanggan();
                    break;

                case 3:
                    kasir.tampilkanAntrian();
                    break;

                case 4:
                    kasir.tampilkanRiwayat();
                    break;

                case 5:
                    System.out.println("Terima kasih!");
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

            // ===== KONFIRMASI LANJUT =====
            System.out.print("\nIngin memilih menu lain? (y/n): ");
            lanjut = input.next().charAt(0);
            input.nextLine();

        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("Program selesai. Terima kasih!");
        input.close();
    }
}