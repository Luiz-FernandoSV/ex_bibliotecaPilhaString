package br.aluno.LuizFernando.pilhaInt;

import br.aluno.LuizFernando.No.No;

public class PilhaString {
	No topo;
	
	public PilhaString() {
		topo = null;
	}
	
	public boolean isEmpty() {
		return (topo == null) ? true : false; // Operação ternária
	}
	
	public void push(String valor) {
		No elemento = new No();
		elemento.dado = valor;
		if(isEmpty()) {
			topo = elemento;
		}else {
			elemento.proximo = topo;
			topo = elemento;
		}
		
	}
	
	public String pop() throws Exception {
		if(isEmpty()) {
			throw new Exception("Pilha vazia!");
		}
		
		String valor = topo.dado;
		topo = topo.proximo;
		return valor;
	}
	
	public String top() throws Exception{
		if(isEmpty()) {
			throw new Exception("Pilha vazia!");
		}
		
		return topo.dado;
	}
	
	public int size() {
		int contador = 0;
		if(!isEmpty()) {
			No auxiliar = topo;
			contador = 1;
			while(auxiliar.proximo != null) {
				auxiliar = auxiliar.proximo;
				contador++;
			}
		}
		return contador;
	}

}
