public class TransferenciaBancaria extends MetodoPago{

    public TransferenciaBancaria(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void reembolsarPago(double monto) {
        double comision = 5;
        saldoDisponible += monto + comision;

    }

    @Override
    public void realizarPago(double monto) {
        double comision = 5;
        double totalconComision = monto + comision;

        if(saldoDisponible >= totalconComision){
            saldoDisponible -= totalconComision;
            System.out.println("Pago Exitoso");
            System.out.println("Monto pagado: " + monto + ", Comisión de $5: " + comision + ", Total a Pagar: " + totalconComision);

            }else {
            System.out.println("Saldo Insuficiente");

            }


        }
    }

