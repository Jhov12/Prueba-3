package Enum;

public enum EstadoPedido {

    PENDIENTE("Pedido registrado, esperando procesamiento", false, 1),
    PROCESANDO("Pedido siendo preparado", false, 2),
    ENVIADO("Pedido enviado", false, 3),
    ENTREGADO("Pedido entregado", true, 0),
    CANCELADO("Pedido cancelado", true, 0);

    private final String descripcion;
    private final boolean esFinal;
    private final int diasEstimados;

    EstadoPedido(String desc, boolean esFinal, int dias) {
        this.descripcion = desc;
        this.esFinal = esFinal;
        this.diasEstimados = dias;
    }
    
    public boolean puedeTransicionarA(EstadoPedido nuevoEstado) {
        if (nuevoEstado == null) {
            return false;
        }

        boolean valido = false;

        switch (this) {
            case PENDIENTE:
                if (nuevoEstado == PROCESANDO || nuevoEstado == CANCELADO) {
                    valido = true;
                }
                break;

            case PROCESANDO:
                if (nuevoEstado == ENVIADO || nuevoEstado == CANCELADO) {
                    valido = true;
                }
                break;

            case ENVIADO:
                if (nuevoEstado == ENTREGADO) {
                    valido = true;
                }
                break;

            default:
                valido = false;
                break;
        }

        return valido;
    }
    public String getDescripcion() {
        return descripcion;
    }

    public boolean esFinal() {
        return esFinal;
    }

    public int getDiasEstimados() {
        return diasEstimados;
    }
} 