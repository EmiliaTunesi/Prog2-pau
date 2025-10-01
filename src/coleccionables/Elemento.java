package coleccionables;
import java.util.ArrayList;

public abstract class Elemento {
	private String nombre;
	
	public Elemento( String nombre) {
		this.nombre=nombre;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre=nombre;
	}
	
	
	public abstract boolean equals (Object o);
	public abstract ArrayList <Figurita> buscarElementos (Condicion cond);
	
	public abstract double calcularPrecio();
}
