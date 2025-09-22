package test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import modelo.*;

public class Test {

	public static void main(String[] args) {
		Producto p=new Producto(1,"mate", 12.f);
		System.out.println( new Producto(1,"mate", 12.f));
		
		Cliente cliente=new Cliente(1,"ROBER", 37762826, "LPM 123");
		
		ItemCarrito item=new ItemCarrito(1, p, 3);
		ItemCarrito item1=new ItemCarrito(1, p, 3);
		List<ItemCarrito> lstItemCarrito=new ArrayList<ItemCarrito>();
		
		lstItemCarrito.add(item1);
		
		lstItemCarrito.add(item1);
		Carrito carrito=new Carrito(1, LocalDate.of(2023, 2, 2), LocalTime.of(2, 3), lstItemCarrito,  cliente);
		
		
		System.out.println(carrito.agregarItem(p, 4));
		
		System.out.println(carrito.eliminarProducto(1));
		System.out.println(carrito.calcularTotal());
		
		
	}

}
