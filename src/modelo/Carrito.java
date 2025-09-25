package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Carrito {
	private int idCarrito;
	private LocalDate fecha;
	private LocalTime hora;
	private List<ItemCarrito> lstItem;
	private Cliente cliente;

	public int ItemCarrito() {
		return idCarrito;
	}

	public void setIdCarrito(int idCarrito) {
		this.idCarrito = idCarrito;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public LocalTime getHora() {
		return hora;
	}

	public void setHora(LocalTime hora) {
		this.hora = hora;
	}

	public List<ItemCarrito> getLstItem() {
		return lstItem;
	}

	public void setLstItem(List<ItemCarrito> lstItem) {
		lstItem = lstItem;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Carrito(int idCarrito, LocalDate fecha, LocalTime hora, Cliente cliente) {
		super();
		this.idCarrito = idCarrito;
		this.fecha = fecha;
		this.hora = hora;
		this.lstItem = new ArrayList<ItemCarrito>();
		this.cliente = cliente;
	}

	/*
	 * 4) + eliminarProducto(int idProducto) : boolean Eliminar producto: traer
	 * producto por id, si no existe el objeto o existe en algún carrito levantar la
	 * excepción (Dejar para más adelante), de lo contrario eliminar el objeto
	 * (remove).
	 */

	public boolean eliminarProducto(int idProducto) {
		boolean flag = false;
		int i = 0;
		
		while (lstItem.size() > i && flag != true) {
			if (lstItem.get(i).getProducto().getIdProducto() == idProducto) {
				lstItem.remove(i);
				flag = true;
			}
			i++;

		}

		return flag;

	}

	/*
	 * 5) + agregarItem(Producto producto, int cantidad) : boolean Cuando se agrega
	 * un producto al carrito si producto existe en algún item solo se incrementará
	 * la cantidad de lo contrario se agregará el item
	 */

	public boolean agregarItem(Producto producto, int cantidad) {

		boolean flag = false;
		int i = 0;
		int id = 0;
		while (lstItem.size() > i ) {
			if (lstItem.get(i).getProducto().equals(producto)) {

				lstItem.get(i).setCantidad(lstItem.get(i).getCantidad() + 1);

			}
			i++;	
		}

			if (lstItem.isEmpty()) {
				id = 1;
			} else {
				id = lstItem.get(lstItem.size() - 1).getIdItem() + 1;
			}

			lstItem.add(new ItemCarrito(id, producto, cantidad));

			flag = true;
	
		
		return flag;
	}

	/*
	 * 6) + eliminarItem (Producto producto, int cantidad) : boolean En el caso de
	 * eliminar un producto del carrito si la cantidad es la misma se eliminará el
	 * item, si es menor se decrecerá la cantidad y de lo contrario, si no existe el
	 * ítem que contenga el producto lanzará una excepción
	 */

	public boolean eliminarItem(Producto producto, int cantidad) throws Exception {
		int i = 0;
		boolean flag = false;
		while (lstItem.size() > i && flag!=true) {
			if (lstItem.get(i).getProducto().equals(producto)) {

				lstItem.get(i).setCantidad(lstItem.get(i).getCantidad() - 1);
				flag = true;
			}
			else if (lstItem.get(i).getCantidad() == cantidad) {
				lstItem.remove(i);
				flag = true;
			}
			if(lstItem.get(i).getCantidad() > cantidad) {
				throw new Exception("es menor la cantidad");

			}
		
			
			i++;

		}
		return flag;
	}

	/*
	 * 7) + calcularSubTotal() : float
	 * 
	 * 8) + calcularTotal() : float
	 */

	public float calcularTotal() {
		float sub = 0;
		int i = 0;
		boolean flag = false;
		while (lstItem.size() > i && flag == false) {
			sub += lstItem.get(i).getProducto().getPrecio() * lstItem.get(i).getCantidad();
			i++;
		}

		return sub;

	}

	@Override
	public String toString() {
		return "Carrito [idCarrito=" + idCarrito + ", fecha=" + fecha + ", hora=" + hora + ", lstItem=" + lstItem
				+ ", cliente=" + cliente + "]";
	}

	public int getIdCarrito() {
		return idCarrito;
	}

}
