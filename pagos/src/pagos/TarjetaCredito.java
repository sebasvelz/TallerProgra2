package pagos;

public class TarjetaCredito extends MetodoPago implements Reembolsable {

    private double limiteCredito;

    public TarjetaCredito(String titular, double saldo, double limite) {
        this.titular = titular;
        this.saldoDisponible = saldo;
        this.limiteCredito = limite;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("[TARJETA RECHAZADA] (" + idAuditoria + ") Monto inválido: " + monto + " USD.");
            return false;
        }
        if (monto > (saldoDisponible + limiteCredito)) {
            System.out.println("[TARJETA DENEGADA] (" + idAuditoria + ") Límite superado.");
            return false;
        }
        saldoDisponible -= monto;
        System.out.println("[TARJETA APROBADA] (" + idAuditoria + ") Cargo: " + monto
                + " USD | Saldo restante: " + saldoDisponible + " USD");
        return true;
    }

    @Override
    public boolean reembolsar(double monto) {
        if (monto <= 0) {
            System.out.println("[REEMBOLSO RECHAZADO] (" + idAuditoria + ") Monto inválido: " + monto + " USD.");
            return false;
        }
        saldoDisponible += monto;
        System.out.println("[COMPROBANTE DE REINTEGRO] (" + idAuditoria + ") Reembolso: +" + monto
                + " USD | Saldo actualizado: " + saldoDisponible + " USD");
        return true;
    }
}