package com.semanaSanta.modelo;

public class Revista extends Ficha {
	private String numeroEdicion;
	public Revista(String isbn, String titulo, String numeroEdicion) {
		super(isbn, titulo);
		this.numeroEdicion = numeroEdicion;
	}
	@Override
	public void mostrarInfo() {
		System.out.println("Revista: " + this.getIsbn() + " titulada: " + this.getTitulo() + " de edición " + this.numeroEdicion);		
	}
	
}
