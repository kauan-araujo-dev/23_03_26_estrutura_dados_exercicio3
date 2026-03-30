package exercicio2;

import br.com.fateczl.pilha.PilhaStrings;

public class Controller {
	
	public void operacoes(PilhaStrings pilha) {
		
		try {
			pilha.pop();
			pilha.pop();
			System.out.println(pilha.pop());
			pilha.pop();
			pilha.pop();
			pilha.pop();
			System.out.println(pilha.pop());
			
			pilha.push("K");
			pilha.push("G");
			pilha.push("M");
			pilha.push("B");
			pilha.push("L");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro");
		}
	}
}
