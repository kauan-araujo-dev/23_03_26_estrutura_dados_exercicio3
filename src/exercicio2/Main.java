package exercicio2;

import br.com.fateczl.pilha.PilhaStrings;

public class Main {
	
	public static void main(String[] args) {
		int vet[] = {0, 5, 7, -4, 3, 5, -2, -1, 10, 4, 3, -6, 2, -9, 1, -5};
		
		PilhaStrings pilha = new PilhaStrings();
		
		Controller control = new Controller();
		
		pilha.push("W");
		pilha.push("L");
		pilha.push("H");
		pilha.push("B");
		pilha.push("R");
		pilha.push("G");
		pilha.push("J");
		
		
		control.operacoes(pilha);
	}
	
}
