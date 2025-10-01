package coleccionables;

public class CalculadorFijoCien extends CalculadorPrecio {
	private final static int valorFijo= 5000;
	private final static int multiplicador=100;
	@Override
	public int calcularPrecio(Elemento ee) {
		// TODO Auto-generated method stub
		try {
			FiguritaLimitada figu=(FiguritaLimitada)ee;
			
			return (valorFijo*multiplicador) - figu.getUnidadesDisponibles();
			
		}
		catch (Exception e) {
			return 0;
		}
		
	}

}
