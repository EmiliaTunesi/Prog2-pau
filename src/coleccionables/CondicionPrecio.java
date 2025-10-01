package coleccionables;

public class CondicionPrecio extends Condicion {
	private double precio;
	
	public CondicionPrecio(int precio) {
		this.precio=precio;
	}
	
	
	
	public double getPrecio() {
		return precio;
	}



	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public boolean cumple(Figurita figu) {
		// TODO Auto-generated method stub
		return figu.getPrecio()<precio;
	}

}
