package coleccionables;

import java.util.ArrayList;

public class Figurita extends Elemento implements Comparable<Figurita>{
	private String album;
	private int numero;
	private double precio;
	
	public Figurita(String nombre, String album, int numero, double precio) {
		super(nombre);
		this.album=album;
		this.numero=numero;
		this.precio=precio;
		// TODO Auto-generated constructor stub
	}

	public String getAlbum() {
		return album;
	}

	public void setAlbum(String album) {
		this.album = album;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public double getPrecio() {
		return precio;
	}
	
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	@Override
	public double calcularPrecio() {
		// TODO Auto-generated method stub
		return this.getPrecio();
	}

	@Override
	public boolean equals(Object o) {
		try {
			Figurita figu= (Figurita) o;
			return this.getNombre().equals(figu.getNombre());
		} catch (Exception e) {
			return false;
		}
		// TODO Auto-generated method stub
	}

	@Override
	public ArrayList<Figurita> buscarElementos(Condicion cond) {
		ArrayList <Figurita> buscados= new ArrayList <Figurita>();
		// TODO Auto-generated method stub
		if (cond.cumple(this)) {
			buscados.add(this);
		}
		return buscados;
	}

	@Override
	public int compareTo(Figurita otra) {
		// TODO Auto-generated method stub
		double comparacion= this.calcularPrecio()-otra.calcularPrecio();
		if (comparacion==0) {
			return this.getNombre().compareTo(otra.getNombre());
		}
		else {
			return (int)comparacion;
		}
		
	}

	
	
	
	

}
