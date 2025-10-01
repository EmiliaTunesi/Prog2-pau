package coleccionables;


public class CalculadorFijoMil extends CalculadorPrecio {
	private final static int valorFijo=5000;
	private final static int multiplicador=1000;
	@Override
	public int calcularPrecio(Elemento ee) {
		try {
			FiguritaLimitada figu= (FiguritaLimitada)ee;
			return (valorFijo*multiplicador)-figu.getUnidadesDisponibles();
		}
		catch (Exception e) {
			return 0;
		}
		// TODO Auto-generated method stub

	}

}
