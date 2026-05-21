/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Care;
import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class DAOCare {
    public void insert(ModelCare penitipan) {
        try {
            String query = "INSERT INTO penitipan (nama_pemilik, nama_kucing, nomor_telepon," + "lama_penitipan, biaya) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = Connector.Connect().prepareStatement(query);
            ps.setString(1, penitipan.getnama_pemilik());
            ps.setString(2, penitipan.getnama_kucing());
            ps.setString(3, (String) penitipan.getnomor_telepon());
            ps.setInt(4, (int) penitipan.getlama_penitipan());
            ps.setDouble(5, penitipan.getbiaya);
            
            ps.executeUpdate();
            
            ps.close ();   
        } catch (SQLException e) {
            System.out.println("Insert Failed : " + e.getLocalizedMessage());
        }
    }
}
