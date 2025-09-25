package test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import modelo.*;

public class Test {

	public static void main(String[] args) {
		Producto p=new Producto(1,"mate", 12.f);
		System.out.println( p);
		Supermercado sistema=new Supermercado();
		
		sistema.agregarProducto("mate", 12.f);

		try {
			System.out.println(sistema.agregarCliente("roberto",121212, "de la rosa"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			System.out.println(sistema.agregaCarrito(LocalDate.of(2222, 2, 2), LocalTime.of(23, 3), sistema.traerCliente(1)));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	/*	ItemCarrito item=new ItemCarrito(1, p, 3);
		ItemCarrito item1=new ItemCarrito(1, p, 3);
		List<ItemCarrito> lstItemCarrito=new ArrayList<ItemCarrito>();
		
		lstItemCarrito.add(item1);
		
		lstItemCarrito.add(item1);
		Carrito carrito=new Carrito(1, LocalDate.of(2023, 2, 2), LocalTime.of(2, 3), lstItemCarrito,  cliente);
		
		
		System.out.println(carrito.agregarItem(p, 4));
		
		System.out.println(carrito.eliminarProducto(1));
		System.out.println(carrito.calcularTotal());
		
		System.out.println();*/
		try {
			System.out.println(sistema.agregaCarrito(LocalDate.of(2020, 3, 3), LocalTime.of(23, 1),sistema.traerCliente(1)));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/*try {
			System.out.println(sistema.eliminarCarrito(1));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}**/

	 System.out.println(sistema.traerCarrito(1).agregarItem(p, 2));
	 try {
		System.out.println(sistema.traerCarrito(1).eliminarItem(p, 1));
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} 
	
	}

}
