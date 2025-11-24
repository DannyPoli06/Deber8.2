public class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        if (saldo <0) {
            throw new IllegalArgumentException("El saldo no puede ser menor a cero");
        }

        if (numeroCuenta == null || numeroCuenta.isEmpty()) {
            throw new IllegalArgumentException("Dbe haber algujn n numero de cuenta.");
        }

        if (titular == null || titular.isEmpty()) {
            throw new IllegalArgumentException("No puede estar vacio esta area");
        }
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }



    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }



    public double depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar no puede ser menor a cero.");
        }
        saldo+=monto;
        return saldo;
    }

    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a retirar debe ser mayor a 0.");
        }
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para retirar $" + monto);
        }
        saldo -= monto;
    }


}
