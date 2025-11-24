import java.util.ArrayList;
import java.util.Random;

public class Banco {
    private ArrayList<CuentaBancaria> cuentas;
    private String nombre;

    public Banco(ArrayList<CuentaBancaria> cuentas, String nombre) {
        this.cuentas = cuentas;
        this.nombre = nombre;
    }

    public Banco(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del banco no puede estar vacío");
        }
        this.cuentas = new ArrayList<>();
        this.nombre = nombre;
    }

    public ArrayList<CuentaBancaria> getCuentas() {
        return cuentas;
    }

    public void setCuentas(ArrayList<CuentaBancaria> cuentas) {
        this.cuentas = cuentas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public static String generarNumeroCuenta() {
        Random rand = new Random();
        StringBuilder numero = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            numero.append(rand.nextInt(10)); // genera dígito 0-9
        }
        return numero.toString();
    }

    //metodos --------------------------------------------------------

    public void abrirCuenta(CuentaBancaria cuenta) {
        if (cuenta == null) {
            throw new NullPointerException("La cuenta no puede ser null");
        }
        cuentas.add(cuenta);
    }

    public void transferir(String origen, String destino, double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new MontoInvalidoException("Monto inválido para transferir");
        }

        CuentaBancaria cuentaOrigen = null;
        CuentaBancaria cuentaDestino = null;

        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroCuenta().equals(origen)) {
                cuentaOrigen = c;
            }
            if (c.getNumeroCuenta().equals(destino)) {
                cuentaDestino = c;
            }
        }

        if (cuentaOrigen == null || cuentaDestino == null) {
            throw new IllegalArgumentException("Alguna de las cuentas no existe");
        }

        cuentaOrigen.retirar(monto); // puede lanzar SaldoInsuficienteException
        cuentaDestino.depositar(monto);
    }

    public void aplicarInteresesAhorros() {
        for (CuentaBancaria c : cuentas) {
            if (c instanceof CuentaAhorros) {
                CuentaAhorros ca = (CuentaAhorros) c;
                if (ca.getSaldo() == 0) {
                    throw new CuentaInactivaException("Cuenta de ahorro inactiva con saldo 0: " + ca.getNumeroCuenta());
                }
                ca.aplicarInteres(); // aplica interés
            }
        }
    }

    public double obtenerSaldoTotal() {
        if (cuentas.isEmpty()) {
            throw new IllegalStateException("No hay cuentas en el banco");
        }

        double total = 0;
        for (CuentaBancaria c : cuentas) {
            total += c.getSaldo();
        }
        return total;
    }

    public void ordenarPorSaldo() {
        int n = cuentas.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (cuentas.get(j).getSaldo() > cuentas.get(j + 1).getSaldo()) {
                    // Intercambiar
                    CuentaBancaria temp = cuentas.get(j);
                    cuentas.set(j, cuentas.get(j + 1));
                    cuentas.set(j + 1, temp);
                }
            }
        }
    }








}
