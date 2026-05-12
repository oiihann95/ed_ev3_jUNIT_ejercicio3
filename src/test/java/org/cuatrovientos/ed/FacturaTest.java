package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FacturaTest {
	
	
	@Test
	void testTotalFactura() {
		Factura factura = new Factura();
		Producto pan = new Producto("pan",0.50f, 4);
		Producto agua = new Producto("agua", 0.75f, 2);
		factura.meterProducto(pan);
		factura.meterProducto(agua);
		
		assertEquals(3.50f, factura.totalFactura());
	}
	

	@Test
	void testAplicarIva() {
		Factura factura = new Factura();
		Producto pan = new Producto("pan",0.50f, 4);
		Producto agua = new Producto("agua", 0.75f, 2);
		factura.meterProducto(pan);
		factura.meterProducto(agua);
		
		assertEquals(3.85f, factura.aplicarIva(10), 0.01f);
	}
}
