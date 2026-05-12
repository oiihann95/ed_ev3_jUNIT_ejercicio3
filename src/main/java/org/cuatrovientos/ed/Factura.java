package org.cuatrovientos.ed;
import java.util.Vector;
public class Factura {
	Vector<Producto> productos;
	
	public Factura() {
		this.productos = new Vector<>();
	}
	
	public void meterProducto(Producto p) {
		this.productos.add(p);
	}
	public float totalFactura() {
		float total = 0;
		for (Producto producto : productos) {
			total += producto.precioTotal();
		}
		return total;
	}
	
	public float aplicarIva(float iva) {
        return totalFactura() * (1 + iva / 100);
    }
}
