/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mostrarcuenta;
import java.util.Scanner;

/**
 *
 * @author DAVID
 */
public class MostrarCuenta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String numeroDeCuenta1;
        double saldo1;
        String nombre1;
        String apellido1;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Ingrese su cuenta: ");
        numeroDeCuenta1 = keyboard.next();
        System.out.println("Ingrese su saldo: ");
        saldo1 = keyboard.nextDouble();
        
        myCount myCount1 = new myCount(numeroDeCuenta1, saldo1);
        myCount1.mostrarInformacion();
        
        System.out.println("Ingrese su cuenta: ");
        numeroDeCuenta1 = keyboard.next();
        System.out.println("Ingrese su saldo: ");
        saldo1 = keyboard.nextDouble();
        System.out.println("Ingrese su Nombre: ");
        nombre1 = keyboard.next();
        System.out.println("Ingrese su apellido: ");
        apellido1 = keyboard.next();
        
        myCountFiduciaria myCountFiduciaria1 = new myCountFiduciaria(numeroDeCuenta1,saldo1, nombre1,apellido1);
        myCountFiduciaria1.mostrarInformacion();
    }
    
}
