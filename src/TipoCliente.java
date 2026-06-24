public enum TipoCliente {
    VIP(0.20),
    FRECUENTE(0.10),
    REGULAR(0.05),
    NUEVO(0.00);

    private final double porcentajeDescuento;

    TipoCliente(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public double calcularDescuento(double subtotal) {
        return subtotal * this.porcentajeDescuento;
    }

    public static TipoCliente obtenerPorNombre(String nombre) {
        try {
            return TipoCliente.valueOf(nombre.toUpperCase().trim());
        } catch (IllegalArgumentException | NullPointerException e) {
            return TipoCliente.NUEVO;
        }
    }
}