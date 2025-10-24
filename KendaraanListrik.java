package Kendaraan;

abstract class KendaraanListrik implements KonsumsiEnergi {
    private String nama;
    protected double kapasitasBaterai; 
    protected double dayaSaatIni;
    protected double kecepatanPengisian;
    
    public KendaraanListrik(String nama, double kapasitasBaterai, double dayaSaatIni,double kecepatanPengisian) {
        this.nama = nama;
        this.kapasitasBaterai = kapasitasBaterai;
        this.kecepatanPengisian = kecepatanPengisian;
        this.dayaSaatIni = dayaSaatIni;
    }

    public String getNama() {
        return nama;
    }

    public double hitungWaktuPengisian() {
        double waktu = (kapasitasBaterai - dayaSaatIni) / kecepatanPengisian;
        
        return waktu;
    }

    public double hitungEnergiDibutuhkan(){
        return kapasitasBaterai - dayaSaatIni;

    }
}
