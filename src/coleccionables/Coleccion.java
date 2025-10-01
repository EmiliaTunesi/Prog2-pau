package coleccionables;
import java.util.ArrayList;
import java.util.Collections;

public class Coleccion extends Elemento {
	private ArrayList <Elemento> contenido;
	private int descuento;
	
	public Coleccion(String nombre, int descuento) {
		super(nombre);
		// TODO Auto-generated constructor stub
		this.contenido=new ArrayList <Elemento>();
		this.descuento=descuento;
	}

	
	public int getDescuento() {
		return descuento;
	}


	public void setDescuento(int descuento) {
		this.descuento = descuento;
	}

	public void AddContenido(Elemento ee) {
		if (!this.contenido.contains(ee)) {
			this.contenido.add(ee);
		}
	}
	public void removeContenido (Elemento ee) {
		if (this.contenido.contains(ee)) {
		this.contenido.remove(ee);
		}
	}
	public boolean tieneElemento(Elemento ee) {
		return this.contenido.contains(ee);
	}

	@Override
	public boolean equals(Object o) {
		try {
			Coleccion cc= (Coleccion) o;
				return cc.getNombre().equals(cc.getNombre());
			}
			catch (Exception e) {
				return false;
			}
	}
	@Override
	
	public ArrayList <Figurita> buscarElementos (Condicion cond){
		ArrayList <Figurita> buscados= new ArrayList <Figurita>();
		for (Elemento ee: contenido) {
				buscados.addAll(ee.buscarElementos(cond));
		}
		Collections.sort(buscados);
		return buscados;
	}
	
	public double calcularPrecio() {
		int total=0;
		for (Elemento ee: contenido) {
			total+= ee.calcularPrecio();
		}
		return (this.getDescuento()-total)/100;
	}
	

}
