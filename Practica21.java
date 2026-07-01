/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica2.pkg1;

import javax.swing.JOptionPane;

/**
 *
 * @author yorle
 */
public class Practica21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String nombre;
        String anioT;
        String horas;
        String Precio;
        int anioTrabajado;
        int Horas;
        double precio;
        double salBruto;
        double bono=0.055;
        double deduccion=0.038;
        double nuevoSalBruto;
        double deduccion2=0.027; 
        double salNeto;
        
        
        nombre=JOptionPane.showInputDialog("Cual es su nombre");
        anioT=JOptionPane.showInputDialog("Cuantos años lleva trabajando para la empresa");
        anioTrabajado=Integer.parseInt(anioT);
        horas=JOptionPane.showInputDialog("Cuantas horas a la semana trabaja");
        Horas=Integer.parseInt(horas);
        Precio=JOptionPane.showInputDialog("Cuanto le pagan por hora");
        precio=Double.parseDouble(Precio);
        
        salBruto=(Horas*5)*precio;
        JOptionPane.showMessageDialog(null,"Su salario bruto es "+salBruto);
        
        if(anioTrabajado>12){
            double monto=salBruto*bono;
            nuevoSalBruto=salBruto+monto;      
        }else{
            nuevoSalBruto=salBruto;
        }
        
        if(nuevoSalBruto>3500000){
           double monto1 =nuevoSalBruto*deduccion;
           salNeto= nuevoSalBruto-monto1;
           
        }else if(nuevoSalBruto>2500000){
           double monto2 =nuevoSalBruto*deduccion2;
           salNeto= nuevoSalBruto-monto2;
         
        }else{
         deduccion=0;
         salNeto = nuevoSalBruto;
        }
        System.out.println("su salario neto final es "+salNeto); 
        //el error que tiene esq cuando escojo menos de 12 años 
        //no aplica el bono ni las deducciones
        
    }
    
}
