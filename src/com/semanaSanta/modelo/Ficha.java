package com.semanaSanta.modelo;

public abstract class Ficha {
	private String isbn;
	private String titulo;
	public Ficha(String isbn, String titulo) {
		super();
		this.isbn = isbn;
		this.titulo = titulo;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public abstract void mostrarInfo();
	
}
