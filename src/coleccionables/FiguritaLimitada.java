package coleccionables;

public class FiguritaLimitada extends Figurita{
	private int unidadesDisponibles;

	public FiguritaLimitada(String nombre, int precio, String album, int numero, int unidadesDisponibles) {
		super(nombre, album, numero,precio);
		// TODO Auto-generated constructor stub
		this.unidadesDisponibles=unidadesDisponibles;
	}

	public int getUnidadesDisponibles() {
		return unidadesDisponibles;
	}

	public void setUnidadesDisponibles(int unidadesDisponibles) {
		this.unidadesDisponibles = unidadesDisponibles;
	}
	public void setPrecio(double precio, CalculadorPrecio calc) {
		precio=calc.calcularPrecio(this);
	}
	

	
	
}
