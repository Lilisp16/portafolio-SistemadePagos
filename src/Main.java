
public class Main {
    public static void main(String[] args) {

        System.out.printf("Bienvenido a Nuestro Sistema de Pago!\n");

        TarjetaCredito tcredito = new TarjetaCredito(20);
        PayPal payPal = new PayPal(80);
        TransferenciaBancaria transferencia = new TransferenciaBancaria(40);

        System.out.println("\nTARJETA DE CREDITO");
        System.out.println("Saldo Inicial: " + tcredito.getSaldoDisponible());
        tcredito.realizarPago(4);

        tcredito.reembolsarPago(4);
        System.out.println("Saldo despues del reembolso: " + tcredito.getSaldoDisponible());
        System.out.println("\n-----------------------------\n");


        System.out.println("CUENTA PAYPAL");
        System.out.println("Saldo Inicial: " + payPal.getSaldoDisponible());
        payPal.realizarPago(80);
        System.out.println("Saldo despues del pago: " + payPal.getSaldoDisponible());
        payPal.reembolsarPago(80);
        System.out.println("Saldo despues del reembolso: " + payPal.getSaldoDisponible());
        System.out.println("\n-----------------------------\n");



        System.out.println("TRANSFERENCIA BANCARIA");
        System.out.println("Saldo Inicial: " + transferencia.getSaldoDisponible());
        transferencia.realizarPago(5);
        System.out.println("Saldo despues del pago: " + transferencia.getSaldoDisponible());
        transferencia.reembolsarPago(5);
        System.out.println("Saldo despues del reembolso: " + transferencia.getSaldoDisponible());





    }
}