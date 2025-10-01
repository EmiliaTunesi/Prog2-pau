package coleccionables;

public class CondicionNumero extends Condicion {
	private int numero;
	
	public CondicionNumero(int numero) {
		this.numero=numero;
	}
	
		
	public int getNumero() {
		return numero;
	}


	public void setNumero(int numero) {
		this.numero = numero;
	}


	@Override
	public boolean cumple(Figurita figu) {
		// TODO Auto-generated method stub
			return figu.getNumero()== this.getNumero();
	
		
	}

}
