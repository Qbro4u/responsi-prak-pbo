/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.*;
import View.Kredit.ViewData;
import java.awt.event.*;
import View.Kredit.ViewData;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Lab Informatika
 */
public class MainController {
    ViewData view;
    KoneksiDB db;
    public MainController(ViewData view, KoneksiDB db) {
        this.view = view;
        this.db = db;
        
//        loadData();
        
        view.btnAdd.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                try {
                    String nama = view.tfNama.getText();
                    String tipe = view.cbTipe.getSelectedItem().toString();
                    int nilaiPinjaman = Integer.parseInt(view.tfJaminan.getText());
                    int nilaiKapasitas = Integer.parseInt(view.tfKapasitas.getText());
                    int nilaiKarakter = Integer.parseInt(view.tfKarakter.getText());
                        
                    Pinjaman nas = new Pinjaman(nama, tipe, nilaiPinjaman, nilaiKapasitas, nilaiKarakter);
                    double skor = nas.hitungSkorAkhir();
                    String status = nas.tentukanStatus(skor);
                    String query = "INSERT INTO pengajuan (nama, tipe_pinjaman, nilai_jaminan, nilai_kapasitas, nilai_karakter, skor_akhir, status)"
                            + " VALUES ('"+nama+"', '"+tipe+"', '"+nilaiPinjaman+"', '"+nilaiKapasitas+"', '"+nilaiKarakter+"', '"+skor+"', '"+status+"') ";
                    
                    db.getConnection().createStatement().executeUpdate(query);
                    
                    JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
                    
                    


                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Input nilai harus berupa angka bulat!");
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
        
    }
    private loadData(){
        view.tableModel.setRowCount(0);
        try {
            ResultSet rs = db.getConnection().createStatement().executeQuery("SELECT * FROM pengajuan");
            while (rs.next()) {
                view.table.a
                rs.getString()
            }
                    
        } catch (Exception e) {
        }
        
    }

    
    
}
