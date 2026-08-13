/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enum;
public abstract class Pedido {

    protected final int id;
    protected final String cliente;
    protected final double monto;
    protected EstadoPedido estado;

    Pedido(int id, String cliente, double monto) {
        this.id = id;
        this.cliente = cliente;
        this.monto = monto;
        this.estado = EstadoPedido.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public double getMonto() {
        return monto;
    }

    public String getCliente() {
        return cliente;
    }

    
      @Override
    public String toString() {
        return "Pedido#" + id + " [" + getTipo() + ", " + cliente
                + ", $" + monto + ", envio: $" + calcularCostoEnvio() + "]";
    }
}