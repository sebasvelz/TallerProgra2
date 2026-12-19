package pagos;

public interface Reembolsable {

    boolean reembolsar(double monto);

    default void mostrarPoliticaReembolso() {
        System.out.println("[Política de Reembolso] Ventana operativa estándar: 30 días calendario para admisión de devoluciones.");
    }
}