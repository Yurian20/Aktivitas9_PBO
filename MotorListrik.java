package Kendaraan;
class MotorListrik extends KendaraanListrik {
    public MotorListrik(String nama, double kapasitasBaterai, double dayaSaatIni, double kecepatanPengisian) {
        super(nama, kapasitasBaterai, dayaSaatIni, kecepatanPengisian);
    }

    @Override
    public double hitungWaktuPengisian() {
        double waktu = (kapasitasBaterai - dayaSaatIni) / kecepatanPengisian;
        return waktu * 1.05; 
    }
}