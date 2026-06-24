package Clases;

public class GestorPedido {
    
    // Regla de negocio: Si la compra supera un monto mínimo, el envío es gratis
    private static final float MINIMO_ENVIO_GRATIS = 5000;
    private static final float COSTO_ENVIO_BASE = 850;

    
     //Calcula el costo de envío basado en el total del carrito.
     
    public float calcularEnvio(CarroDeLaCompra carro) {
        if (carro.getEstado() == CarroDeLaCompra.ESTADO.VACIO || carro.getTotal() == 0) {
            return 0;
        }
        
        // Si califica para envío gratis, el costo es 0
        if (carro.getTotal() >= MINIMO_ENVIO_GRATIS) {
            return 0f;
        }
        
        return COSTO_ENVIO_BASE;
    }

    
     //Aplica un código de descuento porcentual (ej. "TRAPITOS10" para 10% menos)
     //al total actual del carrito y retorna el monto descontado.
     
    public float aplicarCuponDescuento(String cupon, CarroDeLaCompra carro) {
        if (carro.getTotal() <= 0) {
            return 0;
        }

        if ("TRAPITOS10".equalsIgnoreCase(cupon)) {
            return carro.getTotal() * 0.10f; // 10% de descuento
        } else if ("BIENVENIDA20".equalsIgnoreCase(cupon)) {
            return carro.getTotal() * 0.20f; // 20% de descuento
        }
        
        return 0; // Cupón inválido o no existente
    }
}

    

