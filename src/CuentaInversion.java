public class CuentaInversion extends CuentaBancaria {
    private double montoMinimo;
    private double rendimientoAnual;

    public CuentaInversion(String numeroCuenta, String titular, double saldo, double montoMinimo, double rendimientoAnual) {
        super(numeroCuenta, titular, saldo);
        if(montoMinimo <=0){
            throw new IllegalArgumentException("El monto mínimo debe ser mayor que 0");
        }

        if(rendimientoAnual <0){
            throw new IllegalArgumentException("El rendimiento anual no puede ser negativo");
        }

        this.montoMinimo = montoMinimo;
        this.rendimientoAnual = rendimientoAnual;
    }

    public double getMontoMinimo() {
        return montoMinimo;
    }

    public void setMontoMinimo(double montoMinimo) {
        this.montoMinimo = montoMinimo;
    }

    public double getRendimientoAnual() {
        return rendimientoAnual;
    }

    public void setRendimientoAnual(double rendimientoAnual) {
        this.rendimientoAnual = rendimientoAnual;
    }

    public double calcularRendimiento(){
        return getSaldo() * (rendimientoAnual / 12);
    }

    public double calcularRendimiento(int meses){
        return getSaldo() * (rendimientoAnual / 12) * meses;
    }

    @Override
    public double depositar(double monto) {
        if (monto < montoMinimo) {
            throw new MontoInvalidoException("Monto mínimo no aceptado");
        }
        setSaldo(getSaldo() + monto);
        return getSaldo();
    }



}
