package FilkomMart5A;

public class Barang {
    private String nama;
    private int harga;
    private int jumlah;

    public Barang(String nama, int jumlah) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.harga = getHargaByNama(nama);
    }

    private int getHargaByNama(String nama) {
        switch (nama) {
            case "Beras": return 55000;
            case "Gula": return 10000;
            case "Minyak Goreng": return 56000;
            case "Sabun": return 15000;
            case "Telur": return 2500;
            default: return 0;
        }
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getTotalHarga() {
        return harga * jumlah;
    }
}