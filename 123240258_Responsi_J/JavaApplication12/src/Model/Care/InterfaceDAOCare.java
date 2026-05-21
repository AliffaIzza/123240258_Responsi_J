/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Care;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public interface InterfaceDAOCare {
    public void insert (ModelCare penitipan);
    
    public void update (ModelCare penitipan);
    
    public void delete (int id);
    
    public List <ModelCare> getAll();
   
}
