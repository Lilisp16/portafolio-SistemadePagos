public abstract  class MetodoPago implements Pago {

  protected double saldoDisponible;

    public MetodoPago() {
    }


    public MetodoPago(double saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }


    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setSaldoDisponible() {
        this.saldoDisponible = saldoDisponible;
    }

    public void reembolsarPago(double monto) {
    saldoDisponible += monto;
    }

    public abstract void realizarPago(double monto);


}
