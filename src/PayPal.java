public class PayPal extends MetodoPago{


    public PayPal(double saldoDisponible) {
        super(saldoDisponible);
    }


    @Override
    public void realizarPago(double monto) {

        double comision = monto * 0.02;
        double totalconComision = monto + comision;

        if (saldoDisponible >= totalconComision){
            saldoDisponible -= totalconComision;
            System.out.println("Pago exitoso");
            System.out.println("Monto pagado: " + monto + ", Comisión del 2%: " + comision + ", Total: " + totalconComision);


        }else{
            System.out.println("Saldo Insuficiente");
        }
    }

    @Override
    public void reembolsarPago(double monto) {

        double comision = monto * 0.02;
        saldoDisponible += monto + comision;

    }
}
