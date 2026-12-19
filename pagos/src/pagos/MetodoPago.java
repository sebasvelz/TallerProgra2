package pagos;

import java.util.Random;

public abstract class MetodoPago {

    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;
    public static int totalMetodosCreados;

    private static final String CARACTERES = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    static {
        totalMetodosCreados = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
        Random random = new Random();
        String id = "AUD-";
        for (int i = 0; i < 8; i++) {
            id += CARACTERES.charAt(random.nextInt(CARACTERES.length()));
        }
        idAuditoria = id;
        totalMetodosCreados++;
        System.out.println("[TRAZABILIDAD] Correlativo: " + totalMetodosCreados + " | ID: " + idAuditoria);
    }

    public MetodoPago() {
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {
        if (monto <= 0) {
            System.out.println("[PAGO MULTIMONEDA RECHAZADO] Monto inválido: " + monto + " " + moneda);
            return false;
        }

        double tasa = 1.0;
        if ("EUR".equalsIgnoreCase(moneda)) {
            tasa = 1.10;
        } else if ("MXN".equalsIgnoreCase(moneda)) {
            tasa = 0.055;
        }

        double montoUsd = monto * tasa;
        System.out.println("[CONVERSIÓN] Original: " + monto + " " + moneda
                + " | Tasa aplicada: " + tasa + " | Convertido: " + montoUsd + " USD");
        return procesarPago(montoUsd);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }
}