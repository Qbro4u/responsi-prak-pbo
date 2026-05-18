/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
public class nasabah {
    private String nama;
    private String tipePinjaman;
    private int nilaiJaminan, nilaiKapasitas, nilaiKarakter;
    
    public nasabah(String nama, String tipePinjaman, int nilaiJaminan, int nilaiKapasitas, int nilaiKarakter){
        this.nama = nama;
        this.tipePinjaman = tipePinjaman;
        this.nilaiJaminan = nilaiJaminan;
        this.nilaiKapasitas = nilaiKapasitas;
        this.nilaiKarakter = nilaiKarakter;
       
    }

    public String getNama() {
        return nama;
    }

    public int getNilaiJaminan() {
        return nilaiJaminan;
    }

    public int getNilaiKapasitas() {
        return nilaiKapasitas;
    }

    public int getNilaiKarakter() {
        return nilaiKarakter;
    }

    public String getTipePinjaman() {
        return tipePinjaman;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNilaiJaminan(int nilaiJaminan) {
        this.nilaiJaminan = nilaiJaminan;
    }

    public void setNilaiKapasitas(int nilaiKapasitas) {
        this.nilaiKapasitas = nilaiKapasitas;
    }

    public void setNilaiKarakter(int nilaiKarakter) {
        this.nilaiKarakter = nilaiKarakter;
    }

    public void setTipePinjaman(String tipePinjaman) {
        this.tipePinjaman = tipePinjaman;
    }
    
    
}
