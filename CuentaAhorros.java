public class CuentaAhorros extends CuentaBancaria {
    private static final double COMISION_FIJA = 10.0;
    private static final double TASA_INTERES = 1.5;

    public CuentaAhorros(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public boolean procesarRetiro(double monto) {
        if (monto > 0 && (getSaldo() - monto) >= 0) {
            setSaldo(getSaldo() - monto);
            return true;
        }
        return false;
    }

    @Override
    public void aplicarComisionMensual() {
        if (getSaldo() >= COMISION_FIJA) {
            setSaldo(getSaldo() - COMISION_FIJA);
        } else {
            setSaldo(0);
        }
        setSaldo(getSaldo() + (getSaldo() * (TASA_INTERES / 100.0)));
    }
}
