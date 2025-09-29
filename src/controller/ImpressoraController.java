package controller;

import java.util.Random;

import fila.Fila;

public class ImpressoraController {
	public ImpressoraController() {}
	
	public void InsereDocumento(Fila<String> f, String documento) {
		f.Insert(documento);
	}
	
	public void Imprime(Fila<String> f) {
		if(f.isEmpty()) {
			System.out.println("Fila vazia!");
		}
		while(!f.isEmpty()) {
			try {
				String documento = f.remove();
				Random Random = new Random();
				int tempo =	Random.nextInt(1001) + 1000;
				String [] doc = documento.split(";");
				System.out.println("#PC: "+ doc[0] +" Arquivo: "+ doc[1]);
				Thread.sleep(tempo);
			}catch(Exception e) {
				System.err.println(e.getMessage());
			}
		}
	}
}
