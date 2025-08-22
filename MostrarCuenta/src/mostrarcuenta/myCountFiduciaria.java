/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mostrarcuenta;

/**
 *
 * @author DAVID
 */
public class myCountFiduciaria extends myCount {
    
    private String nombre;
    private String apellido;

    public myCountFiduciaria(String numeroDeCuenta, double saldo,String nombre, String apellido) {
        super(numeroDeCuenta, saldo);
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    public void mostrarInformacion (){
        super.mostrarInformacion();
        System.out.println("El nombre del propietario es: " + this.nombre);
        System.out.println("El apellido del propietario es: " + this.apellido);
    }
    
}
