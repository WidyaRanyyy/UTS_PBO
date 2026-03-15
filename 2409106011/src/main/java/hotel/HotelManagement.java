package hotel;

import hotel.model.Tamu;
import hotel.model.TamuVIP;
import hotel.service.KamarService;
import hotel.service.ReservasiService;
import hotel.service.TamuService;
import hotel.util.InputHelper;
import java.util.List;

/**
 * ╔════════════════════════════════════════════════════╗
 *  SISTEM MANAJEMEN HOTEL — UTS PBO
 *  NIM  : 2409106011
 *  Nama : Widya Ayu Anggraini
 *  Konsep: Encapsulation, Access Modifier,
 *          Inheritance, Polymorphism,
 *          Getter/Setter, Maven + External Libraries
 * ╚════════════════════════════════════════════════════╝
 *
 * Ringkasan Access Modifier yang diterapkan:
 *  ┌──────────────┬──────────────────────────────────────────────────┐
 *  │ Modifier     │ Contoh                                           │
 *  ├──────────────┼──────────────────────────────────────────────────┤
 *  │ public       │ Semua getter/setter, constructor, method utama   │
 *  │ private      │ Field data (id, nama, noKtp, dll), helper method │
 *  │ protected    │ poinLoyalitas di Tamu (diakses TamuVIP)          │
 *  │ default      │ formatInfo() di Tamu, totalTamuDibuat di Tamu    │
 *  └──────────────┴──────────────────────────────────────────────────┘
 *
 * External Libraries via Maven:
 *  - commons-lang3  : StringUtils.isBlank(), StringUtils.capitalize()
 *  - slf4j-simple   : logging aktivitas sistem
 */
public class HotelManagement {

    public static void main(String[] args) {
        TamuService      tamuSvc      = new TamuService();
        KamarService     kamarSvc     = new KamarService();
        ReservasiService reservasiSvc = new ReservasiService();

        // === DEMONSTRASI POLIMORFISME ===
        // Tamu dan TamuVIP disimpan dalam tipe referensi Tamu (superclass).
        // Pemanggilan tampilInfo() secara otomatis diarahkan ke implementasi
        // masing-masing objek (runtime polymorphism / dynamic dispatch).
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║   DEMO POLIMORFISME - tampilInfo()           ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        demonstrasiPolimorfisme(tamuSvc.getDaftarTamu());

        boolean running = true;
        while (running) {
            tampilMenuUtama();
            int pilihan = InputHelper.inputInt("Pilih menu: ");

            switch (pilihan) {
                case 1 -> menuTamu(tamuSvc);
                case 2 -> menuReservasi(tamuSvc, kamarSvc, reservasiSvc);
                case 0 -> {
                    System.out.println("\n╔══════════════════════════════════════╗");
                    System.out.println("║   Terima kasih! Program dihentikan.  ║");
                    System.out.println("╚══════════════════════════════════════╝\n");
                    running = false;
                }
                default -> System.out.println("  [!] Pilihan tidak valid. Coba lagi.\n");
            }
        }

        InputHelper.close();
    }

    // ─── MENU UTAMA ───────────────────────────────────────────────

    private static void tampilMenuUtama() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║    SISTEM MANAJEMEN HOTEL - MENU UTAMA       ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║  NIM  : 2409106011                           ║");
        System.out.println("║  Nama : Widya Ayu Anggraini                  ║");
        System.out.println("║  UTS PBO                                     ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║  1. Manajemen Tamu                           ║");
        System.out.println("║  2. Manajemen Reservasi                      ║");
        System.out.println("║  0. Keluar                                   ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    // ─── MENU TAMU ────────────────────────────────────────────────

    private static void menuTamu(TamuService tamuSvc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n┌─────────────────────────────────┐");
            System.out.println("│       MANAJEMEN DATA TAMU       │");
            System.out.println("├─────────────────────────────────┤");
            System.out.println("│  1. Tambah Tamu (Create)        │");
            System.out.println("│  2. Lihat Semua Tamu (Read)     │");
            System.out.println("│  3. Update Data Tamu            │");
            System.out.println("│  4. Hapus Tamu (Delete)         │");
            System.out.println("│  0. Kembali ke Menu Utama       │");
            System.out.println("└─────────────────────────────────┘");
            int pilihan = InputHelper.inputInt("Pilih: ");

            switch (pilihan) {
                case 1 -> tamuSvc.tambahTamu();
                case 2 -> tamuSvc.lihatSemuaTamu();
                case 3 -> tamuSvc.updateTamu();
                case 4 -> tamuSvc.hapusTamu();
                case 0 -> back = true;
                default -> System.out.println("  [!] Pilihan tidak valid.");
            }
        }
    }

    // ─── MENU RESERVASI ───────────────────────────────────────────

    private static void menuReservasi(TamuService tamuSvc,
                                      KamarService kamarSvc,
                                      ReservasiService reservasiSvc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n┌─────────────────────────────────┐");
            System.out.println("│     MANAJEMEN DATA RESERVASI    │");
            System.out.println("├─────────────────────────────────┤");
            System.out.println("│  1. Buat Reservasi (Create)     │");
            System.out.println("│  2. Lihat Semua Reservasi (Read)│");
            System.out.println("│  3. Update Reservasi            │");
            System.out.println("│  4. Batalkan Reservasi          │");
            System.out.println("│  0. Kembali ke Menu Utama       │");
            System.out.println("└─────────────────────────────────┘");
            int pilihan = InputHelper.inputInt("Pilih: ");

            switch (pilihan) {
                case 1 -> reservasiSvc.buatReservasi(tamuSvc, kamarSvc);
                case 2 -> reservasiSvc.lihatSemuaReservasi();
                case 3 -> reservasiSvc.updateReservasi();
                case 4 -> reservasiSvc.batalkanReservasi();
                case 0 -> back = true;
                default -> System.out.println("  [!] Pilihan tidak valid.");
            }
        }
    }

    // ─── POLIMORFISME ─────────────────────────────────────────────
    /**
     * Demonstrasi Polimorfisme (Runtime Polymorphism / Dynamic Dispatch):
     * Variabel bertipe Tamu (superclass) bisa menampung objek Tamu maupun TamuVIP.
     * Saat tampilInfo() dipanggil, Java secara otomatis mengeksekusi versi
     * yang sesuai dengan tipe objek sebenarnya di runtime.
     *
     * Tamu biasa  → memanggil Tamu.tampilInfo()
     * Tamu VIP    → memanggil TamuVIP.tampilInfo()  (method yang di-override)
     */
    private static void demonstrasiPolimorfisme(List<Tamu> daftarTamu) {
        for (Tamu t : daftarTamu) {                  // tipe referensi = Tamu (superclass)
            if (t instanceof TamuVIP) {
                System.out.println("  [Tamu VIP] -> memanggil TamuVIP.tampilInfo()");
            } else {
                System.out.println("  [Tamu Biasa] -> memanggil Tamu.tampilInfo()");
            }
            t.tampilInfo();   // polimorfisme: dispatch otomatis ke implementasi yang tepat
            System.out.println("  ────────────────────────────────────");
        }
    }
}
