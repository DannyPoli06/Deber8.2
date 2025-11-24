public class CuentaAhorros extends CuentaBancaria{
    private double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);
        if(tasaInteres<0 || tasaInteres>1){
            throw new IllegalArgumentException("La tasa de interés debe estar entre 0 y 1.");
        }
        this.tasaInteres = tasaInteres;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(double tasaInteres) {
        this.tasaInteres = tasaInteres;
    }



    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if(monto <= 0 ){
            throw new MontoInvalidoException("Monto inavlido");
        }

        if(getSaldo() - monto < 50 ){
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }

        //setSaldo(getSaldo() - monto);

    }

    public double aplicarInteres(){
         double nuevoSaldo = getSaldo() + (getSaldo() * tasaInteres);
         setSaldo(nuevoSaldo);
         return nuevoSaldo;
    }

    @Override
    public String toString() {
        return "CuentaAhorros{" +
                "tasaInteres=" + tasaInteres +
                '}';
    }
}
