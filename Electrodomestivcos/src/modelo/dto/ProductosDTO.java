package modelo.dto;

public class ProductosDTO {

	private String nombreProducto;
	private double valorUnitario;
	private int cantidadDisponible;

	public ProductosDTO() {
	}

	public ProductosDTO(String nombreProducto, double valorUnitario, int cantidadDisponible) {
		this.nombreProducto = nombreProducto;
		this.valorUnitario = valorUnitario;
		this.cantidadDisponible = cantidadDisponible;
	}

	public String getNombreProducto() {
		return nombreProducto;
	}

	public void setNombreProducto(String nombreProducto) {
		this.nombreProducto = nombreProducto;
	}

	public double getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(double valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public int getCantidadDisponible() {
		return cantidadDisponible;
	}

	public void setCantidadDisponible(int cantidadDisponible) {
		this.cantidadDisponible = cantidadDisponible;
	}
}