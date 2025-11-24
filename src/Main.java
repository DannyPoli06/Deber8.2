import java.util.ArrayList;

public class Main {
            public static void main(String[] args) {

                // Probar creación de cuenta con titular vacío
                try {
                    CuentaBancaria c1 = new CuentaAhorros("", "Juan", 1000, 0.03);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error (titular vacío): " + e.getMessage());
                }

                // Probar creación de cuenta con saldo negativo
                try {
                    CuentaBancaria c2 = new CuentaCorriente("1234567890", "Ana", -500, 1000);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error (saldo negativo): " + e.getMessage());
                }

                //  Crear Banco
                Banco banco = new Banco("MiBanco");

                //  Agregar 6 cuentas válidas (2 de cada tipo)
                CuentaBancaria ahorro1 = new CuentaAhorros("0000000001", "Carlos", 1000, 0.02);
                CuentaBancaria ahorro2 = new CuentaAhorros("0000000002", "Laura", 500, 0.03);

                CuentaBancaria corriente1 = new CuentaCorriente("0000000003", "Pedro", 2000, 500);
                CuentaBancaria corriente2 = new CuentaCorriente("0000000004", "Marta", 1500, 300);

                CuentaBancaria inversion1 = new CuentaInversion("0000000005", "Luis", 5000, 1000, 0.06);
                CuentaBancaria inversion2 = new CuentaInversion("0000000006", "Sofia", 3000, 500, 0.05);

                banco.abrirCuenta(ahorro1);
                banco.abrirCuenta(ahorro2);
                banco.abrirCuenta(corriente1);
                banco.abrirCuenta(corriente2);
                banco.abrirCuenta(inversion1);
                banco.abrirCuenta(inversion2);

                //  Realizar depósitos
                ahorro1.depositar(200);
                corriente1.depositar(300);
                inversion1.depositar(1200);

                //  Probar retiro con saldo insuficiente
                try {
                    ahorro2.retirar(600); // tiene 500
                } catch (SaldoInsuficienteException e) {
                    System.out.println("Error retiro: " + e.getMessage());
                }

                //  Probar transferencia exitosa
                try {
                    banco.transferir("0000000003", "0000000002", 400); // de corriente1 a ahorro2
                    System.out.println("Transferencia exitosa");
                } catch (Exception e) {
                    System.out.println("Error transferencia: " + e.getMessage());
                }

                //  Probar transferencia fallida (monto negativo)
                try {
                    banco.transferir("0000000003", "0000000002", -100);
                } catch (Exception e) {
                    System.out.println("Error transferencia: " + e.getMessage());
                }

                //  Calcular saldo total del banco
                try {
                    double total = banco.obtenerSaldoTotal();
                    System.out.println("Saldo total del banco: " + total);
                } catch (IllegalStateException e) {
                    System.out.println("Error saldo total: " + e.getMessage());
                }

                // Aplicar intereses y probar CuentaInactivaException
                try {
                    // Vaciar una cuenta de ahorro para probar excepción
                    ahorro2.retirar(ahorro2.getSaldo());
                    banco.aplicarInteresesAhorros();
                } catch (CuentaInactivaException e) {
                    System.out.println("Error aplicar interés: " + e.getMessage());
                } catch (SaldoInsuficienteException e) {
                    System.out.println("Error al vaciar cuenta: " + e.getMessage());
                }

                //  Ordenar cuentas por saldo
                banco.ordenarPorSaldo();
                System.out.println("Cuentas ordenadas por saldo:");
                for (CuentaBancaria c : banco.getCuentas()) {
                    System.out.println(c);
                }
            }
        }



