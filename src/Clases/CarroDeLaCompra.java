package Clases;

import java.util.ArrayList;
import java.util.List;

public class CarroDeLaCompra {
    private List<Tela> listaDeProductos = new ArrayList<Tela>();
    private float total = 0;

    public enum ESTADO {
        VACIO,
        PREPARADO,
        COMPRADO,
        ENVIADO,
        ANULADO
    }

    private ESTADO estado = ESTADO.VACIO;

    public ESTADO getEstado() {
        return estado;
    }

    public CarroDeLaCompra() {
    }

    public void añadirTelaAlCarrro(Tela tela, float cantidad) {
        listaDeProductos.add(tela);
        total = total + (tela.getPrecio() * cantidad);
        estado = ESTADO.PREPARADO;
    }

    public void quitarTelaDelCarrro(int posicion, float cantidad) {
        total = total - (listaDeProductos.get(posicion).getPrecio() * cantidad);
        listaDeProductos.remove(posicion);
        if (listaDeProductos.isEmpty()) { // Verificamos que la lista no este vacia
            estado = ESTADO.VACIO;
        } else {
            estado = ESTADO.PREPARADO;
        }
    }

    public void comprarCarrito() {
        estado = ESTADO.COMPRADO;
    }

    public float getTotal() {
        return total;
    }

}
