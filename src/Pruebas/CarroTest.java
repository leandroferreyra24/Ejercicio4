package Pruebas;


import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

import Clases.Tela;
import Clases.CarroDeLaCompra;
import Clases.GestorPedido;

public class CarroTest {
    private CarroDeLaCompra carro;
    private GestorPedido gestor;
    private Tela lienzo;
    private Tela tusor;

    @Before
    public void setUp() {
        // Inicializamos los componentes limpios antes de CADA test
        carro = new CarroDeLaCompra();
        gestor = new GestorPedido();
                
        lienzo = new Tela("Lienzo", 1200f, "Lienzo de algodón", true);
        tusor = new Tela("Tusor", 2000f, "Tusor arrugado", true);
    }



    //Pruebas de inicialización y adición al Carrito
    @Test
    public void testAñadirProductoYVerificarTotalYEstado() {
        
        assertEquals(CarroDeLaCompra.ESTADO.VACIO, carro.getEstado());
        
        carro.añadirTelaAlCarrro(lienzo, 2.0f);
        
        assertEquals(2400.0f, carro.getTotal(), 0.001f);
        assertEquals(CarroDeLaCompra.ESTADO.PREPARADO, carro.getEstado());
    }


    //Pruebas de eliminación y vaciado del Carrito
    @Test
    public void testQuitarProductoYVerificarRegresoAVacio() {
        // Añadimos y luego removemos el único producto
        carro.añadirTelaAlCarrro(lienzo, 1.0f);
        carro.quitarTelaDelCarrro(0, 1.0f);
        
        assertEquals(0.0f, carro.getTotal(), 0.001f);
        assertEquals(CarroDeLaCompra.ESTADO.VACIO, carro.getEstado());
    }


    //Pruebas de costo de envío estándar (Monto menor al mínimo)
    @Test
    public void testCalcularEnvioBaseCuandoNoSuperaMinimo() {
        //  Añadimos 1 metro de tusor ($2000), quedando por debajo de los $5000
        carro.añadirTelaAlCarrro(tusor, 1.0f);
        
        float costoEnvio = gestor.calcularEnvio(carro);
        
        assertEquals(850.0f, costoEnvio, 0.001f);
    }


    //Pruebas de envío gratis (Monto mayor o igual al mínimo)
    @Test
    public void testCalcularEnvioGratisCuandoSuperaMinimo() {
        // Añadimos 3 metros de tusor ($2000 * 3 = $6000), superando el umbral de $5000
        carro.añadirTelaAlCarrro(tusor, 3.0f);
        
        float costoEnvio = gestor.calcularEnvio(carro);
        
        assertEquals(0.0f, costoEnvio, 0.001f);
    }


    //Pruebas de cupones de descuento válidos
    @Test
    public void testAplicarCuponDescuentoExitoso() {
        
        carro.añadirTelaAlCarrro(tusor, 2.0f);
       
        float descuentoObtenido = gestor.aplicarCuponDescuento("TRAPITOS10", carro);
        
        assertEquals(400.0f, descuentoObtenido, 0.001f);
    }


























    
}
