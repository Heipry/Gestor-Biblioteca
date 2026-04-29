package com.semanaSanta.modelo;

public class Libro extends Ficha implements Prestable{
	private String autor;

	public Libro(String isbn, String titulo, String autor) {
		super(isbn, titulo);
		this.autor = autor;
	}
	@Override
	public void mostrarInfo() {
		System.out.println("Libro: " + this.getIsbn() + " titulado: " + this.getTitulo() + " de " + this.autor);
	}
	@Override
	public void prestar() {
		System.out.println(" Libro " + this.getTitulo() + " prestado.");
	}

}
