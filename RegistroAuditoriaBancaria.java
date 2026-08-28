import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class RegistroAuditoriaBancaria implements AutoCloseable {
    private PrintWriter writer;

    public RegistroAuditoriaBancaria() throws IOException {
        FileWriter fw = new FileWriter("auditoria_transacciones.log", true);
        this.writer = new PrintWriter(fw);
        writer.println("--- INICIO DE SESIÓN DE AUDITORÍA BANCARIA ---");
    }

    public void registrarTransaccion(String titular, String tipoOperacion, double monto, boolean exito) {
        String estado = exito ? "EXITOSA" : "DENEGADA";
        String mensajeLog = String.format("Titular: %s | Operación: %s | Monto: %.2f | Estado: %s", 
                            titular, tipoOperacion, monto, estado);
        writer.println(mensajeLog);
        System.out.println("[LOG] " + mensajeLog);
    }

    @Override
    public void close() {
        if (writer != null) {
            writer.println("--- FIN DE SESIÓN DE AUDITORÍA ---");
            writer.close();
            System.out.println("[AUDITORÍA] Recurso de log cerrado de forma segura y determinista.");
        }
    }
}
