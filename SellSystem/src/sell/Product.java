package sell;

public class Product {
	
	private final int idProducto;
	private String nombre;
	private double precio;
	private static int contadorProductos;
	
	public Product(String nombre, double precio) {
		this.idProducto = ++Product.contadorProductos;
		
		this.nombre = nombre;
		this.precio = precio;
	}
	
	public int getIdProcto() {
		return idProducto;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public String toString() {
		return "Producto{" + "idProducto=" + idProducto + ", nombre=" + nombre + '\'' + ", precio=" + precio + '}';
	}
	
	

}
