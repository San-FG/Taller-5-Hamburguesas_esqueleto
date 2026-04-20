package uniandes.dpoo.hamburguesas.tests;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProductoMenuTest {
	
    private ProductoMenu producto1;
    private ProductoMenu producto2;

    @BeforeEach
    public void setUp()
    {
        producto1 = new ProductoMenu("Hamburguesa sencilla", 12000);
        producto2 = new ProductoMenu("Papas medianas", 5500);
    }

    @Test
    public void testGetNombre()
    {
        assertEquals("Hamburguesa sencilla", producto1.getNombre());
        assertEquals("Papas medianas", producto2.getNombre());
    }

    @Test
    public void testGetPrecio()
    {
        assertEquals(12000, producto1.getPrecio());
        assertEquals(5500, producto2.getPrecio());
    }

    @Test
    public void testGenerarTextoFactura()
    {
        int precio = producto1.getPrecio();

        String esperado =
            "Hamburguesa sencilla\n" +
            "Costo total: " + precio + "\n";

        assertEquals(esperado, producto1.generarTextoFactura());
    }
}
