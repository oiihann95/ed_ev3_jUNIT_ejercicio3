package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ProductoTest {
	Producto p = new Producto("pan",0.50f, 1);
	@Test
	void testNuevo() {
		assertEquals("pan", p.getNombre());
		assertEquals(0.50f, p.getPrecio());
		assertEquals(1, p.getCantidad());
	}
	@Test
	void testPrecioTotal() {
		assertEquals(0.50f, p.precioTotal());
	}
}
