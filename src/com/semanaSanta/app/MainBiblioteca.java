package com.semanaSanta.app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.StringTokenizer;

import com.semanaSanta.modelo.*;

public class MainBiblioteca {

	public static void main(String[] args) {
		// Carga de datos - Fase 2
		String datos = "111,Don Quijote,Cervantes;222,Java Mag,Ed.45;333,El Hobbit,Tolkien;";
		ArrayList<Ficha> catalogo = new ArrayList<>();
		String[] cajas = datos.split(";");
		for (String linea : cajas) {
			StringTokenizer st = new StringTokenizer(linea, ",");
			String isbn = st.nextToken();
			String titulo = st.nextToken();
			String extra = st.nextToken();
			if (extra.contains("Ed.")) {
				catalogo.add(new Revista(isbn, titulo, extra));
			} else {
				catalogo.add(new Libro(isbn, titulo, extra));
			}
		}

		// Buscador - Fase 3
		HashMap<String, Ficha> buscador = new HashMap<>();
		for (Ficha f : catalogo) {
			buscador.put(f.getIsbn(), f);
		}
		System.out.println("Introduce ISBN: ");
		// Menu - Fase 4
		Scanner sc = new Scanner(System.in);
		int opcion = -1;

		do {
			System.out.println("\n--- BIBLIOTECA MUNICIPAL ---");
			System.out.println("1. Ver Catálogo Completo");
			System.out.println("2. Prestar un artículo");
			System.out.println("0. Salir");
			System.out.print("Elige una opción: ");

			try {
				opcion = sc.nextInt();
				sc.nextLine();
				switch (opcion) {
				case 1:
					for (Ficha f : catalogo) {
						f.getTitulo();
					}
					break;
				case 2:
					String isbnUsuario = sc.nextLine();
					if (buscador.containsKey(isbnUsuario)) {
						Ficha devuelto = buscador.get(isbnUsuario);
						if (devuelto instanceof Prestable) {
							((Prestable) devuelto).prestar();
						} else {
							System.out.println("Error. Las revistas son para lectura en sala");
						}
					}
					break;
				case 0:
					System.out.println("Cerrando...");
					break;
				default:
					System.out.println("Opción incorrecta: Escribe 0, 1 o 2");
				}

			} catch (InputMismatchException e) {
				System.out.println(e.toString());
				sc.nextLine();
			} catch (Exception ex) {
				System.out.println("Excepción no controlada: " + ex.toString());
			}

		} while (opcion != 0);
		sc.close();
	}

}
