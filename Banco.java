public class Banco extends Persona{
    protected double saldo;

    public Banco(String nombre , double saldoI){
        super(nombre);
        this.saldo = saldo;
    }

    public void depositar(double cantidad){
        if (cantidad > 0){
            saldo+= cantidad;
            System.out.println("Se deposito");
        } else {
            System.out.println("error");
        }
    }

    public void retirar (double cantidad){
        if (cantidad < 500){

            System.out.println("Retiro minimo de 500");
        }
        else if( cantidad < saldo){
            System.out.println("Saldo insuficiente");
        }
        else {
            saldo -= cantidad;
            System.out.println("Se retiro");
        }
    }

    public void mostrarSaldo(){

        mostrarNombre();
        System.out.println("Saldo $ : " + saldo );
    }









    
}
