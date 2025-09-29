package view;

import javax.swing.JOptionPane;

import controller.ImpressoraController;
import fila.Fila;

public class Principal {

	public static void main(String[] args) {
		Fila<String> f = new Fila<>();
		ImpressoraController c = new ImpressoraController();
		String[] op = {"Inserir um documento", "Imprimir documentos", "Encerrar"};
		int id = 1;
		while(true){
			int menu = JOptionPane.showOptionDialog(null, "Escolha uma opcao:", "Menu Principal", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, op, op[0]);
			switch(menu) {
				case 0:
					String nome = JOptionPane.showInputDialog("Insira o nome do arquivo:");
					String documento = id++ + ";" + nome;
					c.InsereDocumento(f, documento);
					break;
				case 1:
					c.Imprime(f);
					break;
				case 2:
					JOptionPane.showMessageDialog(null, "Encerrado.");
					System.exit(0);
			}
			
		}

	}

}
