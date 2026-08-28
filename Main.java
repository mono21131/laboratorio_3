public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaAhorros("Carlos Perez", 1000.0);
        CuentaBancaria cuenta2 = new CuentaCorriente("Ana Gomez", 200.0, 500.0);

        try (RegistroAuditoriaBancaria auditor = new RegistroAuditoriaBancaria()) {
            
            boolean exito1 = cuenta1.procesarRetiro(300.0);
            auditor.registrarTransaccion(cuenta1.getTitular(), "RETIRO", 300.0, exito1);

            boolean exito2 = cuenta2.procesarRetiro(650.0);
            auditor.registrarTransaccion(cuenta2.getTitular(), "RETIRO_SOBREGIRO", 650.0, exito2);

            cuenta1.aplicarComisionMensual();
            cuenta2.aplicarComisionMensual();

            System.out.println("\n--- SALDOS FINALES ---");
            System.out.println("Saldo de " + cuenta1.getTitular() + ": " + cuenta1.getSaldo());
            System.out.println("Saldo de " + cuenta2.getTitular() + ": " + cuenta2.getSaldo());

        } catch (Exception e) {
            System.err.println("Error procesando transacciones: " + e.getMessage());
        }
    }
}
