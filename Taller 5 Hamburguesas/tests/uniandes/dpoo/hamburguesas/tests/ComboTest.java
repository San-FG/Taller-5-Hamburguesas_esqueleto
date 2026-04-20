package uniandes.dpoo.hamburguesas.tests;
import uniandes.dpoo.hamburguesas.mundo.*;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ComboTest {
	
	    private ProductoMenu hamburguesa;
	    private ProductoMenu papas;
	    private ProductoMenu gaseosa;

	    private Combo comboSinDescuento;
	    private Combo comboConDescuento;

	    @BeforeEach
	    public void setUp()
	    {
	        hamburguesa = new ProductoMenu("Hamburguesa", 12000);
	        papas = new ProductoMenu("Papas", 5000);
	        gaseosa = new ProductoMenu("Gaseosa", 3000);

	        ArrayList<ProductoMenu> items1 = new ArrayList<>();
	        items1.add(hamburguesa);
	        items1.add(papas);

	        ArrayList<ProductoMenu> items2 = new ArrayList<>();
	        items2.add(hamburguesa);
	        items2.add(papas);
	        items2.add(gaseosa);

	        comboSinDescuento = new Combo("Combo Básico", 0.0, items1);
	        comboConDescuento = new Combo("Combo Especial", 0.1, items2);
	    }

	    @Test
	    public void testGetNombre()
	    {
	        assertEquals("Combo Básico", comboSinDescuento.getNombre());
	        assertEquals("Combo Especial", comboConDescuento.getNombre());
	    }

	    @Test
	    public void testGetPrecioSinDescuento()
	    {
	        assertEquals(17000, comboSinDescuento.getPrecio());
	    }

	    @Test
	    public void testGetPrecioConDescuento()
	    {
	        int esperado = (int) ((12000 + 5000 + 3000) * (1 - 0.1));
	        assertEquals(esperado, comboConDescuento.getPrecio());
	    }
	    @Test
	    public void testGetDescuento() {
	    	assertEquals(0.1,comboConDescuento.getDescuento());
	    }

	    @Test
	    public void testGenerarTextoFactura()
	    {
	        String texto = comboConDescuento.generarTextoFactura();
	        int precio = comboConDescuento.getPrecio();
	        String esperado =
	                "Combo Especial\n" +
	                "Descuento: " + comboConDescuento.getDescuento() + "\n" +
	                "Precio total: " + precio + "\n";
	        assertEquals(esperado, texto);
	    }
}
