package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.IngredienteRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoFaltanteException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest
{
    private Restaurante restaurante;

    private File archivoIngredientesOK;
    private File archivoMenuOK;
    private File archivoCombosOK;

    private File archivoIngredientesRepetidos;
    private File archivoMenuRepetido;
    private File archivoCombosRepetidos;
    private File archivoCombosProductoFaltante;

    @BeforeEach
    public void setUp()
    {
        restaurante = new Restaurante();

        archivoIngredientesOK = new File("data/ingredientes_ok.txt");
        archivoMenuOK = new File("data/menu_ok.txt");
        archivoCombosOK = new File("data/combos_ok.txt");

        archivoIngredientesRepetidos = new File("data/ingredientes_repetidos.txt");
        archivoMenuRepetido = new File("data/menu_repetido.txt");
        archivoCombosRepetidos = new File("data/combos_repetidos.txt");
        archivoCombosProductoFaltante = new File("data/combos_producto_faltante.txt");
    }

    @Test
    public void testRestauranteVacio()
    {
        assertEquals(0, restaurante.getPedidos().size());
        assertEquals(0, restaurante.getIngredientes().size());
        assertEquals(0, restaurante.getMenuBase().size());
        assertEquals(0, restaurante.getMenuCombos().size());
        assertNull(restaurante.getPedidoEnCurso());
    }

    @Test
    public void testCargarInformacionRestaurante() throws Exception
    {
        restaurante.cargarInformacionRestaurante(archivoIngredientesOK, archivoMenuOK, archivoCombosOK);

        assertTrue(restaurante.getMenuBase().size() > 0);
        assertTrue(restaurante.getMenuCombos().size() > 0);
    }

    @Test
    public void testIniciarPedido() throws Exception
    {
        restaurante.iniciarPedido("Juan", "Calle 1");

        Pedido pedido = restaurante.getPedidoEnCurso();

        assertNotNull(pedido);
        assertEquals("Juan", pedido.getNombreCliente());
    }

    @Test
    public void testYaHayPedidoEnCurso()
    {
        YaHayUnPedidoEnCursoException e = assertThrows(YaHayUnPedidoEnCursoException.class, () -> {
            restaurante.iniciarPedido("Juan", "Calle 1");
            restaurante.iniciarPedido("Ana", "Calle 2");
        });

        assertEquals(
            "Ya existe un pedido en curso, para el cliente Juan así que no se puede crear un pedido para Ana",
            e.getMessage()
        );
    }

    @Test
    public void testNoHayPedidoEnCurso()
    {
        NoHayPedidoEnCursoException e = assertThrows(NoHayPedidoEnCursoException.class, () -> {
            restaurante.cerrarYGuardarPedido();
        });

        assertEquals("Actualmente no hay un pedido en curso", e.getMessage());
    }

    @Test
    public void testCerrarYGuardarPedido() throws Exception
    {
        restaurante.iniciarPedido("Juan", "Calle 1");
        Pedido pedido = restaurante.getPedidoEnCurso();
        int id = pedido.getIdPedido();

        restaurante.cerrarYGuardarPedido();

        assertNull(restaurante.getPedidoEnCurso());
        assertEquals(1, restaurante.getPedidos().size());

        File factura = new File("./data/factura_" + id + ".txt");
        assertTrue(factura.exists());

        factura.delete();
    }

    @Test
    public void testIngredienteRepetido()
    {
        IngredienteRepetidoException e = assertThrows(IngredienteRepetidoException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientesRepetidos, archivoMenuOK, archivoCombosOK);
        });

        assertEquals("El ingrediente queso está repetido", e.getMessage());
    }

    @Test
    public void testProductoRepetidoEnMenu()
    {
        ProductoRepetidoException e = assertThrows(ProductoRepetidoException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientesOK, archivoMenuRepetido, archivoCombosOK);
        });

        assertEquals("El producto Hamburguesa está repetido", e.getMessage());
    }

    @Test
    public void testProductoRepetidoEnCombos()
    {
        ProductoRepetidoException e = assertThrows(ProductoRepetidoException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientesOK, archivoMenuOK, archivoCombosRepetidos);
        });

        assertEquals("El producto Combo1 está repetido", e.getMessage());
    }

    @Test
    public void testProductoFaltante()
    {
        ProductoFaltanteException e = assertThrows(ProductoFaltanteException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientesOK, archivoMenuOK, archivoCombosProductoFaltante);
        });

        assertEquals(
            "El producto Pizza no aparece en la información del restaurante",
            e.getMessage()
        );
    }
}