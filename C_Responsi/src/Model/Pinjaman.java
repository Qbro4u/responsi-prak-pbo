/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
public class Pinjaman extends nasabah implements Eval{
    public Pinjaman(String nama, String tipePinjaman, int nilaiJaminan, int nilaiKapasitas, int nilaiKarakter){
        super(nama, tipePinjaman, nilaiJaminan, nilaiKapasitas, nilaiKarakter);
    }
    
    private String tipe = getTipePinjaman();
    @Override 
    public double hitungSkorAkhir(){
        return (getNilaiJaminan()*0.3 + getNilaiKapasitas()*0.3 + getNilaiKarakter()*0.4);
    }
    
    @Override
    public String tentukanStatus(double nilaiAkhir){
        return (nilaiAkhir >= 80) ? "DISETUJUI" : "DITOLAK";
    }
}
