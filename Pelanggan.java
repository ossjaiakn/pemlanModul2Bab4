package PraktikumPemlan;

public class Pelanggan {
    private double saldo;
    private String noPelanggan;
    private String nama;
    private String pin;
    private int salahPin;
    private boolean isBlocked;
    
    public Pelanggan (double saldo, String noPelanggan, String nama, String pin) {
        this.saldo = saldo;
        this.noPelanggan = noPelanggan;
        this.nama = nama;
        this.pin = pin;
        this. salahPin = 0;
        this.isBlocked = false;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNoPelanggan() {
        return noPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public void tambahSaldo(double jumlah) {
        this.saldo += jumlah;
    }

    public boolean kurangiSaldo(double jumlah) {
        if (saldo - jumlah >= 10000) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    public boolean cekPin(String inputPin) {
        if (isBlocked) return false;

        if (this.pin.equals(inputPin)) {
            salahPin = 0;
            return true;
        } else {
            salahPin++;
            if (salahPin >= 3)
            isBlocked = true;
        }
        return false;
    }
}
