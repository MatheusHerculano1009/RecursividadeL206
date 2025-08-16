package controller;

public class RecursividadeL206Controller {
	
	int a = 0;
	int aux;
	
	public int[] Inversao(int[] vetor, int posicao) {
		if (a > posicao || a == posicao) {
			return vetor;
		}
		else {
			aux = vetor[posicao];
			vetor[posicao] = vetor[a];
			vetor[a] = aux;
			a++;
			return Inversao(vetor, posicao-1);	
		}
		
	}

}
