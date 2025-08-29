/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author oemah
 */
public class Laptop {
   public String merk;
   public Processor proc;
   
   public Laptop(){
   }
   
   public Laptop(String me, Processor pr){
       merk =me;
       proc =pr;
   }
   public void tampildata(){
       System.out.println("Merk laptop= "+merk);
       proc.tampildata();
   }
}
