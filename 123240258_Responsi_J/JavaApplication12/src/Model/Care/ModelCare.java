/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Care;

/**
 *
 * @author Lab Informatika
 */
public class ModelCare {
    private Integer id;
    
    private String nama_pemilik;
    
    private String nama_kucing;
    
    private String nomor_telepon;
    
    private Integer lama_penitipan;
    
    private Double biaya;
    double getbiaya;
    
    public ModelCare() {}
    
    public ModelCare (String nama_pemilik, String nama_kucing, String nomor_telepon,
            Integer lama_penitipan, Double biaya) {
        this.nama_pemilik = nama_pemilik;
        this.nama_kucing = nama_kucing;
        this.nomor_telepon = nomor_telepon;
        this.lama_penitipan = lama_penitipan;
        this.biaya = biaya;
    }
    
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id){
        this.id = id;
    }
    
    public String getnama_pemilik(){
        return nama_pemilik;
    }
    public void setnama_pemilik (String nama_pemilik) {
        this.nama_pemilik = nama_pemilik;
    }
    
    public String getnama_kucing (){
        return nama_kucing;
    }
    
    public void setnama_kucing(String nama_kucing){
        this.nama_kucing = nama_kucing;
    }
    
    public String setnomor_telepon () {
        return nomor_telepon;
    }
    
    public void setnomor_telepon(String nomor_telepon){
        this.nomor_telepon = nomor_telepon;
    }
    
    public Integer setlama_penitipan () {
        return lama_penitipan;
    }
    
    public void setlama_penitipan (Integer lama_penitipan) {
       this.lama_penitipan = lama_penitipan;
    }
    
    public Double setbiaya () {
        return biaya;
    }
    
    public void setbiaya (Double biaya) {
        this.biaya = biaya;
    }

    Object getnomor_telepon() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object getlama_penitipan() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object getbiaya() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
            
}