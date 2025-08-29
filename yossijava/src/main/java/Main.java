/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author oemah
 */
public class Main {
  public static void main(String[]argv){
      Processor p= new Processor("intel COREI5",3,1.8);
      Laptop l=new Laptop("MSI",p);
      l.tampildata();
      
      //contoh lain membuat objek//
      Laptop l1=new Laptop("HP",new Processor("AMD Turion",2.2,1.6));
 l1.tampildata();
  }  
}
