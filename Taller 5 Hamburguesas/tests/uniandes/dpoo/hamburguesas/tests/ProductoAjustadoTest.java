package uniandes.dpoo.hamburguesas.tests;
import uniandes.dpoo.hamburguesas.mundo.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
public class ProductoAjustadoTest {
	
	    private ProductoMenu productoBase;
	    private ProductoAjustado productoAjustado;
	    private Ingrediente queso;
	    private Ingrediente tocineta;
	    private Ingrediente cebolla;

	    @BeforeEach
	    public void setUp()
	    {
	        productoBase = new ProductoMenu("Hamburguesa sencilla", 12000);
	        productoAjustado = new ProductoAjustado(productoBase);

	        queso = new Ingrediente("Queso", 2000);
	        tocineta = new Ingrediente("Tocineta", 3000);
	        cebolla = new Ingrediente("Cebolla", 1000);
	    }

	    @Test
	    public void testGetNombre()
	    {
	        assertEquals("Hamburguesa sencilla", productoAjustado.getNombre());
	    }

	    @Test
	    public void testGetPrecioSinCambios()
	    {
	        assertEquals(12000, productoAjustado.getPrecio());
	    }

	    @Test
	    public void testGetPrecioConAgregados()
	    {
	        ArrayList<Ingrediente> agregados = new ArrayList<>();
	        agregados.add(queso);
	        agregados.add(tocineta);

	        productoAjustado.agregarIngrediente(agregados);

	        assertEquals(17000, productoAjustado.getPrecio());
	    }

	    @Test
	    public void testGetPrecioConEliminados()
	    {
	        ArrayList<Ingrediente> eliminados = new ArrayList<>();
	        eliminados.add(cebolla);

	        productoAjustado.eliminarIngrediente(eliminados);

	        assertEquals(12000, productoAjustado.getPrecio());
	    }

	    @Test
	    public void testGetPrecioConAgregadosYEliminados()
	    {
	        ArrayList<Ingrediente> agregados = new ArrayList<>();
	        agregados.add(queso);
	        agregados.add(tocineta);

	        ArrayList<Ingrediente> eliminados = new ArrayList<>();
	        eliminados.add(cebolla);

	        productoAjustado.agregarIngrediente(agregados);
	        productoAjustado.eliminarIngrediente(eliminados);

	        assertEquals(17000, productoAjustado.getPrecio());
	    }

	    @Test
	    public void testGenerarTextoFactura()
	    {
	        ArrayList<Ingrediente> agregados = new ArrayList<>();
	        agregados.add(queso);

	        ArrayList<Ingrediente> eliminados = new ArrayList<>();
	        eliminados.add(cebolla);

	        productoAjustado.agregarIngrediente(agregados);
	        productoAjustado.eliminarIngrediente(eliminados);

	        int precio = productoAjustado.getPrecio();

	        String esperado =
	            "Hamburguesa sencilla\n" +
	            "+Queso 2000\n" +
	            "-Cebolla\n" +
	            "Precio total: "+  precio + "\n";

	        assertEquals(esperado, productoAjustado.generarTextoFactura());
	    }
}
