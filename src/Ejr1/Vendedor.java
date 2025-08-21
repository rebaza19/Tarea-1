/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejr1;

/**
 *
 * @author UPN
 */
public class Vendedor {
  //ATRIBUTOS
    String nombre;
    double sueldoBase;
    double montoVenta1;
    double montoVenta2;
    double montoVenta3;
    
  //METODOS
    
    double calculoComision(){
        return (montoVenta1+montoVenta2+montoVenta3)*0.10;
    }
    
    double calculoSueldoTotal(){
        return sueldoBase+calculoComision();
    }
    
    String mostrarInformacion(){
        return "Nombre: "+nombre+
               "\nSueldoBase: "+sueldoBase+
               "\nVenta1: "+montoVenta1+
               "\nVenta2: "+montoVenta2+
               "\nVenta3: "+montoVenta3+
               "\nComision: "+calculoComision()+
               "\nSueldo Total: "+calculoSueldoTotal();
    }
    
}
