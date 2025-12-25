public class TarjetaCredito extends MetodoPago{


    public TarjetaCredito(double saldoDisponible) {
        super(saldoDisponible);
    }

    public void realizarPago(double monto){

        if(saldoDisponible >= monto){
            saldoDisponible -=  monto;
            System.out.println("Pago Exitoso");
            System.out.println("Monto pagado: " + monto + ", Nuevo Saldo: " + saldoDisponible);

        }else{
            System.out.println("Saldo Insuficiente");
        }

    }

}
