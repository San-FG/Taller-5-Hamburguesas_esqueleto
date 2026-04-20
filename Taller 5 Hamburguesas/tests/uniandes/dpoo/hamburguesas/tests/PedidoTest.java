package uniandes.dpoo.hamburguesas.tests;
import uniandes.dpoo.hamburguesas.mundo.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.File;
public class PedidoTest {
    private Pedido pedido;
    private ProductoMenu hamburguesa;
    private ProductoMenu papas;

    @BeforeEach
    public void setUp()
    {
        pedido = new Pedido("Juan", "Calle 1");
        hamburguesa = new ProductoMenu("Hamburguesa", 12000);
        papas = new ProductoMenu("Papas", 5000);
    }

    @Test
    public void testCreacionPedido()
    {
        assertEquals("Juan", pedido.getNombreCliente());
        assertNotNull(pedido);
    }

    @Test
    public void testIdsConsecutivos()
    {
        Pedido p1 = new Pedido("A", "Dir1");
        Pedido p2 = new Pedido("B", "Dir2");

        assertEquals(p1.getIdPedido() + 1, p2.getIdPedido());
    }

    @Test
    public void testAgregarProducto()
    {
        pedido.agregarProducto(hamburguesa);
        pedido.agregarProducto(papas);

        int esperado = 12000 + 5000;
        int total = pedido.getPrecioTotalPedido();

        assertTrue(total > esperado); 
    }

    @Test
    public void testCalculoTotal()
    {
        pedido.agregarProducto(hamburguesa); 

        int neto = 12000;
        int iva = (int)(neto * 0.19);
        int esperado = neto + iva;

        assertEquals(esperado, pedido.getPrecioTotalPedido());
    }

    @Test
    public void testGenerarTextoFactura()
    {
        pedido.agregarProducto(hamburguesa);

        int neto = 12000;
        int iva = (int)(neto * 0.19);
        int total = neto + iva;

        String esperado =
            "Cliente: Juan\n" +
            "Dirección: Calle 1\n" +
            "----------------\n" +
            hamburguesa.generarTextoFactura() +
            "----------------\n" +
            "Precio Neto: " + neto + "\n" +
            "IVA: " + iva + "\n" +
            "Precio Total: " + total + "\n";

        assertEquals(esperado, pedido.generarTextoFactura());
    }

    @Test
    public void testGuardarFactura() throws IOException
    {
        pedido.agregarProducto(hamburguesa);

        File archivo = new File("test_factura.txt");
        pedido.guardarFactura(archivo);

        assertTrue(archivo.exists());

        archivo.delete(); 
    }
}
