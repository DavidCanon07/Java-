
package mostrarcuenta;

/**
 *
 * @author DAVID
 */
public class myCount {
      
    protected String numeroDeCuenta;
    protected double saldo;

    public myCount(String numeroDeCuenta, double saldo) {
        this.numeroDeCuenta = numeroDeCuenta;
        this.saldo = saldo;
    }
    
    public void mostrarInformacion (){
        System.out.println("Su número de cuenta es: "+ this.numeroDeCuenta) ;
        System.out.println("Su saldo es: " + this.saldo) ;
    }  
}
