package Pruebas;
import static org.junit.Assert.assertEquals;


import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import Clases.Tela;

public class TelaTest {
    static Tela tela1;
    static Tela tela2;
    static Tela tela3;
    static Tela tela4;


    @BeforeClass
    public static void beforeClass() {
        tela1 = new Tela("Tela 1", 1000, "Tudor color azul",
         true);
        tela2 = new Tela("Tela 2", 8000, "Tudor color rojol",
         true);
        tela3 = new Tela("Tela 3", 15000, "Tudor color verde",
         false);
        tela4 = new Tela("Tela 4", 6000, "Tudor color amarillo",
         false);       


        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela1.getStock(),0.001);
                tela1.aumentarStock(20);

        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela2.getStock(),0.001);
                tela2.aumentarStock(20);

        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela3.getStock(),0.001);
                tela3.aumentarStock(20);

        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela4.getStock(),0.001);
                tela4.aumentarStock(20);

        assertEquals("Comprobamos el numero de unidades para este producto", 20,
                tela1.getStock(),0.001);

        assertEquals("Comprobamos el numero de unidades para este producto", 20,
                tela2.getStock(),0.001);

        assertEquals("Comprobamos el numero de unidades para este producto", 20,
                tela3.getStock(),0.001);

        assertEquals("Comprobamos el numero de unidades para este producto", 20,
                tela4.getStock(),0.001);

        tela1.disminuirStock(4 );
        tela2.disminuirStock(4.5f);
        tela3.disminuirStock(2);
        tela4.disminuirStock(2.1f);

    }
    
  
    
// Prueba de quitar unidades del stock de la tela, verificando que el stock se actualiza correctamente.
// En caso de ser tela fraccionable y que la cantidad sea entera.

    @Test 
    public void testQuitarEnteroEnFraccionable() {
        assertEquals("Comprobamos el numero de unidades para este producto", 16,
                tela1.getStock(),0.001);
    }
// Prueba de quitar unidades del stock de la tela, verificando que el stock se actualiza correctamente.
// En caso de ser tela fraccionable y que la cantidad sea fraccion.
    @Test 
    public void testQuitarFraccionEnFraccionable() {
        assertEquals("Comprobamos el numero de unidades para este producto", 15.5,
                tela2.getStock(),0.001);
    }
// Prueba de quitar unidades del stock de la tela, verificando que el stock se actualiza correctamente.
// En caso de ser tela no fraccionable y que la cantidad sea entera.
    @Test 
    public void testQuitarEnteroEnNoFraccionable() {
        assertEquals("Comprobamos el numero de unidades para este producto", 18,
                tela3.getStock(),0.001);
    }

// Prueba de quitar unidades del stock de la tela, verificando que el stock se actualiza correctamente.
// En caso de ser tela no fraccionable y que la cantidad sea fraccion.
    @Test 
    public void testQuitarFraccionEnNoFraccionable() {
        assertEquals("Comprobamos el numero de unidades para este producto", 20,
                tela4.getStock(),0.001);
    }


    @AfterClass
    public static void afterClass() {

        tela1.disminuirStock(16);
        tela2.disminuirStock(15.5f);
        tela3.disminuirStock(18);
        tela4.disminuirStock(20);

        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela1.getStock(),0.001);

        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela2.getStock(),0.001);

        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela3.getStock(),0.001);

        assertEquals("Comprobamos el numero de unidades para este producto", 0,
                tela4.getStock(),0.001);
    }

}
