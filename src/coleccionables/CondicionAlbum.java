package coleccionables;

public class CondicionAlbum extends Condicion {
	private String albumBuscado;
	
	public CondicionAlbum(String albumBuscado) {
		this.albumBuscado=albumBuscado;
	}
	
	public String getAlbumBuscado() {
		return albumBuscado;
	}

	public void setAlbumBuscado(String albumBuscado) {
		this.albumBuscado = albumBuscado;
	}
	
	@Override
	public boolean cumple(Figurita figu) {
		// TODO Auto-generated method stub
				return figu.getAlbum().equalsIgnoreCase(this.getAlbumBuscado());
		
	}

}
