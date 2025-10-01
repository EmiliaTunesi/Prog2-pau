package coleccionables;

public class CalculadorPrecioFijo extends CalculadorPrecio {
	private static int valorFijo= 5000;
	@Override
	public int calcularPrecio(Elemento ee) {
		// TODO Auto-generated method stub
		return valorFijo;
	}

}
