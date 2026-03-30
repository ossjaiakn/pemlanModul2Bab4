//Ahmad Dzaikra Javier 
//255150301111025
//TI-A
package PraktikumPemlan;

import java.util.Scanner;

public class Main_Swalayan {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        // 1. Buat pelanggan contoh
        Pelanggan p = new Pelanggan(50000, "5612345678", "Javi", "1234");

        System.out.println("=== SELAMAT DATANG DI TINY SWALAYAN ===");

        boolean keluar = false;
        while (!keluar) {
            System.out.println("\nPilih menu:");
            System.out.println("1. Pembelian");
            System.out.println("2. Top Up");
            System.out.println("3. Cek Saldo");
            System.out.println("4. Keluar");
            System.out.print("Pilihan: ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1: // Pembelian
                    System.out.print("Masukkan PIN: ");
                    String pin = input.next();
                    if (!p.cekPin(pin)) {
                        System.out.println("PIN salah atau akun diblokir!");
                        break;
                    }
                    System.out.print("Masukkan jumlah pembelian: ");
                    double jumlahBeli = input.nextDouble();
                    Transaksi.pembelian(p, jumlahBeli);
                    break;

                case 2: // Top Up
                    System.out.print("Masukkan PIN: ");
                    pin = input.next();
                    if (!p.cekPin(pin)) {
                        System.out.println("PIN salah atau akun diblokir!");
                        break;
                    }
                    System.out.print("Masukkan jumlah top up: ");
                    double jumlahTopUp = input.nextDouble();
                    Transaksi.topUp(p, jumlahTopUp);
                    break;

                case 3: // Cek saldo
                    System.out.println("Saldo Anda: Rp" + p.getSaldo());
                    break;

                case 4: // Keluar
                    keluar = true;
                    System.out.println("Terima kasih! Sampai jumpa.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }
}
