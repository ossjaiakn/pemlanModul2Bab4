package PraktikumPemlan;

public class Transaksi {
    private static double hitungCashback(Pelanggan p, double jumlah) {
        String jenis = p.getNoPelanggan().substring(0, 2); // 2 digit awal

        switch (jenis) {
            case "38": // Silver
                if (jumlah > 1000000) return jumlah * 0.05;
                else return 0;
            case "56": // Gold
                if (jumlah > 1000000) return jumlah * 0.07;
                else return jumlah * 0.02;
            case "74": // Platinum
                if (jumlah > 1000000) return jumlah * 0.10;
                else return jumlah * 0.05;
            default:
                return 0; // jenis lain tidak ada cashback
        }
    }

    public static void pembelian(Pelanggan p, double jumlah) {
        if (!p.kurangiSaldo(jumlah)) {
            System.out.println("Transaksi gagal! Saldo tidak cukup.");
            return;
        }

        double cashback = hitungCashback(p, jumlah);

        p.tambahSaldo(cashback);

        System.out.println("Transaksi berhasil! Cashback: Rp" + cashback);
        System.out.println("Saldo sekarang: Rp" + p.getSaldo());
    }

    public static void topUp(Pelanggan p, double jumlah) {
        p.tambahSaldo(jumlah);
        System.out.println("Top up berhasil! Saldo sekarang: Rp" + p.getSaldo());
    }
}
