/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Care;

import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author Lab Informatika
 */
public class ModelTable extends AbstractTableModel{
    List <ModelCare> daftarpenitipan;
    
    String [] kolom = {
        "nama_pemilik", "nama_kucing", "nomor_telepon", "lama_penitipan", "biaya"
    };
    
    public ModelTable (List<ModelCare> daftarpenitipan){
        this.daftarpenitipan = daftarpenitipan;
    }
    @Override
    public int getRowCount() {
        return daftarpenitipan.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }
    
    public String getCOlumnName(int column){
        return kolom [column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelCare penitipan = daftarpenitipan.get (rowIndex);
        switch (columnIndex) {
            case 0 : 
                return penitipan.getnama_pemilik();
            case 1 : 
                return penitipan.getnama_kucing();
            case 2 :
                return penitipan.getnomor_telepon();
            case 3 :
                return penitipan.getlama_penitipan();
            case 4 :
                return penitipan.getbiaya ();
                
            case 5 : 
                return String.format("%.2f", penitipan.getbiaya());
                
            default : return null;
            
        }
    }
     
        
}
