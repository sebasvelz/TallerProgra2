package pagos;

public class TransferenciaBancaria extends MetodoPago {

    private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldoDisponible = saldo;
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("[TRANSFERENCIA CANCELADA] (" + idAuditoria + ") Monto inválido: " + monto + " USD.");
            return false;
        }
        double costoTotal = monto + COMISION_FIJA;
        if (saldoDisponible < costoTotal) {
            System.out.println("[TRANSFERENCIA CANCELADA] (" + idAuditoria + ") Fondos insuficientes.");
            return false;
        }
        saldoDisponible -= costoTotal;
        System.out.println("[TRANSFERENCIA APROBADA] (" + idAuditoria + ") Monto: " + monto
                + " USD + Comisión: " + COMISION_FIJA + " USD | Nuevo saldo: " + saldoDisponible + " USD");
        return true;
    }
}