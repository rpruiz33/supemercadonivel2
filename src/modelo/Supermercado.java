package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import modelo.Producto;

public class Supermercado {
	private List<Producto> LstProducto;
	private List<Cliente> lstCLiente;
	private List<Carrito> lstCarrito;

	public List<Producto> getLstProducto() {
		return LstProducto;
	}

	public void setLstProducto(List<Producto> lstProducto) {
		LstProducto = lstProducto;
	}

	public List<Cliente> getLstCLiente() {
		return lstCLiente;
	}

	public void setLstCLiente(List<Cliente> lstCLiente) {
		this.lstCLiente = lstCLiente;
	}

	public List<Carrito> getLstCarrito() {
		return lstCarrito;
	}

	public void setLstCarrito(List<Carrito> lstCarrito) {
		this.lstCarrito = lstCarrito;
	}

	public Supermercado(List<Producto> lstProducto, List<Cliente> lstCLiente, List<Carrito> lstCarrito) {
		super();
		LstProducto = lstProducto;
		this.lstCLiente = lstCLiente;
		this.lstCarrito = lstCarrito;
	}

	@Override
	public String toString() {
		return "Supermercado [LstProducto=" + LstProducto + ", lstCLiente=" + lstCLiente + ", lstCarrito=" + lstCarrito
				+ "]";
	}

	public boolean agregarProducto(String producto, float precio) {
		Producto p = null;
		int id = 0;
		if (LstProducto.isEmpty()) {
			id = 1;
		} else {
			id = LstProducto.get(LstProducto.size() + 1).getIdProducto() - 1;

		}
		p = new Producto(id, producto, precio);
		return LstProducto.add(p);

	}

	public boolean agregarCliente(String cliente, long dni, String direccion) throws Exception {
		int id = 0;
		int i = 0;
		boolean flag = false;

		while (lstCLiente.size() > i && flag == true) {
			if (lstCLiente.get(i).getCliente().equals(cliente)) {
				throw new Exception(" el cliente ya existe");
			} else {
			}
			if (lstCLiente.isEmpty()) {
				id = 1;
			} else {
				id = lstCLiente.get(lstCLiente.size() + 1).getIdCliente() - 1;

			}

			lstCLiente.add(new Cliente(id, cliente, dni, direccion));
			flag = true;
		}

		return flag;
	}

	public Cliente traerCliente(int idCliente) {
		int i = 0;
		boolean flag = false;
		Cliente aux = null;
		while (lstCLiente.size() > i && flag != true) {
			if (lstCLiente.get(i).getIdCliente() == idCliente) {
				aux = lstCLiente.get(i);
			}
			i++;

		}
		return aux;

	}

	public boolean eliminarCliente(int idCliente) throws Exception {
		boolean flag = false;
		Cliente aux = null;
		aux = traerCliente(idCliente);
		if (aux == null) {
			throw new Exception("el cliente no existe");
		} else {
			flag = true;
		}
		return flag;

	}
	/*
	 * 11) +agregarCarrito(LocalDate fecha, LocalTime hora, cliente Cliente):
	 * boolean Si el carrito existe en la lista levantar una excepción. (Dejar para
	 * más adelante)
	 */

	public boolean agregaCarrito(LocalDate fecha, LocalTime hora, Cliente cliente) throws Exception {
		int i = 0;
		int id = 1;
		boolean flag = false;

		while (lstCarrito.size() > i && flag != true) {
			if (lstCarrito.get(i).getHora().equals(hora) && (lstCarrito.get(i).getFecha().equals(fecha))
					&& (lstCarrito.get(i).getCliente().equals(cliente))) {
				throw new Exception("el carrito ya existe en la lista");
			}
			if (lstCarrito.isEmpty()) {
				id = 1;
			}

			id = lstCarrito.get(lstCarrito.size() - 1).getIdCarrito() + 1;

			flag = lstCarrito.add(new Carrito(id, fecha, hora, null, cliente));

			i++;
		}

		return flag;
	}

	/*
	 * +traerCarrito(int idCarrito): Carrito Si el carrito no existe devolver null.
	 */

	public Carrito traerCarrito(int idCarrito) {
		int i = 0;
		boolean flag = false;
		Carrito auxCarrito = null;
		while (lstCarrito.size() > i && flag != false) {
			if (lstCarrito.get(i).getIdCarrito() == idCarrito) {
				flag = true;
				auxCarrito = lstCarrito.get(i);
			}
			i++;

		}

		return auxCarrito;
	}
	/*
	 * +eliminarCarrito(int idCarrito): boolean Si el carrito no existe en la lista
	 * levantar una excepción. (Dejar para más adelant
	 */

	public boolean eliminarCarrito(int idCarrito) throws Exception {
		boolean flag = false;
		Carrito auxCarrito = traerCarrito(idCarrito);
		if (auxCarrito == null) {
			throw new Exception("no existe el carrito");
		} else {
			lstCarrito.remove(auxCarrito.getIdCarrito());
			flag = true;
		}

		return flag;
	}
	/*
	 * +calcularTotal(Cliente cliente): float Si el cliente no existe levantar una
	 * excepción. (Dejar para más adelante) 15) +calcularTotal(int dniCliente):
	 * float
	 */

	public float calcularTotal(Cliente cliente) throws Exception {
		int i = 0;

		float total = 0;
		while (lstCarrito.size() > i) {

			if (lstCarrito.get(i).getCliente().equals(cliente)) {
				throw new Exception("ya existe el cliente");

			} else {

				total += lstCarrito.get(i).getLstItem().get(i).getCantidad()
						* lstCarrito.get(i).getLstItem().get(i).getProducto().getPrecio();
			}
			i++;
		}
		return total;
	}

	/* 16) +calcularTotal(LocalDate fechaInicio, LocalDate fechaFin): float */
	public float calcularTotal(LocalDate fechaInicio, LocalDate fechaFin) {
		int i = 0;
		float total = 0;
		while (lstCarrito.size() > i) {
			if (lstCarrito.get(i).getFecha().isBefore(fechaFin) && lstCarrito.get(i).getFecha().isAfter(fechaInicio)) {
				total += lstCarrito.get(i).getLstItem().get(i).getCantidad()
						* lstCarrito.get(i).getLstItem().get(i).getProducto().getPrecio();
			}

			i++;

		}
		return total;

	}
	
	
	/*17) +calcularTotal(LocalDate fecha): float*/
	
	
	public float calcularTotal(LocalDate fecha) {
		int i = 0;
		float total = 0;
		while (lstCarrito.size() > i) {
			if (lstCarrito.get(i).getFecha().isEqual(fecha)) {
				total += lstCarrito.get(i).getLstItem().get(i).getCantidad()
						* lstCarrito.get(i).getLstItem().get(i).getProducto().getPrecio();
			}

			i++;

		}
		return total;

	}
	


	/*18) +calcularTotal(int mes, int anio): float
	Si el mes es incorrecto (por ejemplo 23), levantar una excepción. (Dejar para más adelante)*/
	public float calcularTotal(int mes, int anio) throws Exception{
		int i = 0;
		float total = 0;
		while (lstCarrito.size() > i) {
			if(mes<1|| mes>12) {
			 throw new Exception("mes  fuera de ranfgo");
			}
			 int j = 0;
	            while (j < lstCarrito.get(i).getLstItem().size()) {
	                ItemCarrito item = lstCarrito.get(i).getLstItem().get(j);
	                total += item.getCantidad() * item.getProducto().getPrecio();
	                j++;
	            }
	

			i++;

		}
		return total;

	}


	/*19) +calcularTotal(LocalDate fechaInicio, LocalDate fechaFin,
			Cliente cliente): float
			Si el cliente no existe levantar una excepción. (Dejar para más adelante)*/
	
	
	public float calcularTotal(LocalDate fechaInicio, LocalDate fechaFin,Cliente cliente)throws Exception {
		int i = 0;
		float total = 0;
		while (lstCarrito.size() > i) {
			if(!lstCarrito.get(i).getCliente().equals(cliente)) {
				throw new Exception("el cliente no existe");
			}
			if (lstCarrito.get(i).getFecha().isBefore(fechaFin) && lstCarrito.get(i).getFecha().isAfter(fechaInicio)&&lstCarrito.get(i).getCliente().equals(cliente)) {
				
				total += lstCarrito.get(i).getLstItem().get(i).getCantidad() * lstCarrito.get(i).getLstItem().get(i).getProducto().getPrecio();
			}

			i++;

		}
		return total;

	}
	
	/*20) +calcularTotal(LocalDate fecha, Cliente cliente): float
	Si el cliente no existe levantar una excepción. (Dejar para más adelante)*/
	
	
	public float calcularTotal(LocalDate fecha, Cliente cliente)throws Exception {
		
		int i = 0;
		float total = 0;
		while (lstCarrito.size() > i) {
			if(!lstCarrito.get(i).getCliente().equals(cliente)) {
				throw new Exception("el cliente no existe");
			}
			if (lstCarrito.get(i).getFecha().isEqual(fecha)&&lstCarrito.get(i).getCliente().equals(cliente)) {
			}
				total += lstCarrito.get(i).getLstItem().get(i).getCantidad()* lstCarrito.get(i).getLstItem().get(i).getProducto().getPrecio();
			

			i++;

		}
		return total;
	}
	
	/*21) +calcularTotal(int mes, int anio, Cliente cliente): float
	Si el cliente no existe y/o el mes es incorrecto levantar una excepción. (Dejar para más adelante)*/
	
	
		public float calcularTotal(int mes, int anio,Cliente cliente) throws Exception{
			int i = 0;
			float total = 0;
			while (lstCarrito.size() > i) {
				if(mes<1|| mes>12 ) {
				 throw new Exception("mes  fuera de ranfgo");
				}
				if(!lstCarrito.get(i).getCliente().equals(cliente)) {
					throw new Exception("el cliente no existe");
				}
				 int j = 0;
		            while (j < lstCarrito.get(i).getLstItem().size()) {
		                ItemCarrito item = lstCarrito.get(i).getLstItem().get(j);
		                total += item.getCantidad() * item.getProducto().getPrecio();
		                j++;
		            }
		
		
				i++;
		
			}
			return total;
		
		}

/*22) +calcularTotal(int mes, int anio, int dniCliente): float
Si el cliente no existe y/o el mes es incorrecto levantar una excepción. (Dejar para más adelante)*/
		public float calcularTotal(int mes, int anio,int dniCliente) throws Exception{
			int i = 0;
			float total = 0;
			while (lstCarrito.size() > i) {
				if(mes<1|| mes>12 ) {
				 throw new Exception("mes  fuera de ranfgo");
				}
				if(lstCarrito.get(i).getCliente().getDni()!=dniCliente) {
					throw new Exception("el dni ya existe");
				}
				 int j = 0;
		            while (j < lstCarrito.get(i).getLstItem().size()) {
		                ItemCarrito item = lstCarrito.get(i).getLstItem().get(j);
		                total += item.getCantidad() * item.getProducto().getPrecio();
		                j++;
		            }
		
		
				i++;
		
			}
			return total;
		
		}

}
