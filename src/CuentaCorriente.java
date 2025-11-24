public class CuentaCorriente extends CuentaBancaria{

    private double limiteCredito;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double limiteCredito) {
        super(numeroCuenta, titular, saldo);
        if(limiteCredito < 0){
            throw new IllegalArgumentException("Limite de credito negativo");
        }
        this.limiteCredito = limiteCredito;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if(monto <= 0 ){
            throw new MontoInvalidoException("Monto inavlido");
        }

        double disponible = getSaldo() - monto;

        if(monto >disponible){
            throw new SaldoInsuficienteException("No se puede retirar. Excede el límite de crédito.");
        }

        //setSaldo(getSaldo() - monto);
    }

    @Override
    public String toString() {
        return "CuentaCorriente{" +
                "limiteCredito=" + limiteCredito +
                '}';
    }
}
