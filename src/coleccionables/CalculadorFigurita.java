package coleccionables;

public class CalculadorFigurita extends CalculadorPrecio {
	private int valor;
	
	public CalculadorFigurita(int valor) {
		this.valor=valor;
	}
	
	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}

	@Override
	public int calcularPrecio(Elemento ee) {
		// TODO Auto-generated method stub
		return this.getValor();
	}

}
