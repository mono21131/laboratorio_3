public class CuentaCorriente extends CuentaBancaria {
    private double cupoSobregiro;
    private static final double INTERES_MORA_DIARIO = 0.02;

    public CuentaCorriente(String titular, double saldoInicial, double cupoSobregiro) {
        super(titular, saldoInicial);
        this.cupoSobregiro = cupoSobregiro;
    }

    @Override
    public boolean procesarRetiro(double monto) {
        if (monto <= 0) return false;

        double saldoTentativo = getSaldo() - monto;
        if (saldoTentativo < 0) {
            double interesMora = Math.abs(saldoTentativo) * INTERES_MORA_DIARIO;
            saldoTentativo -= interesMora;
        }

        if (saldoTentativo >= -cupoSobregiro) {
            setSaldo(saldoTentativo);
            return true;
        }
        return false;
    }

    @Override
    public void aplicarComisionMensual() {
        System.out.println("Comisión mensual evaluada para Cuenta Corriente de " + getTitular());
    }
}
