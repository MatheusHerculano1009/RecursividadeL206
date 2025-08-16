//6. Faça uma função recursiva que, dado um vetor, inverta seus valores (O valor que está na posição zero
//troca de lugar com o valor que está na úl�ma posição, o valor que está na posição um troca de lugar com
//o valor que está na penúl�ma posição e assim por diante). Testar com um vetor de 10 e um de 11 posições.

package view;


import javax.swing.JOptionPane;
import controller.RecursividadeL206Controller;

public class RecursividadeL206View {

	public static void main(String[] args) {
		
		RecursividadeL206Controller m = new RecursividadeL206Controller();
		int tamanho = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do vetor: "));
		int vetor[] = new int[tamanho];
		for (int i = 0; i < tamanho; i++) {
			vetor[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do vetor na posição " +i+ ": "));
		}
		System.out.print("VETOR NORMAL:    ");
		for (int i = 0; i < tamanho; i++) {
			System.out.print(" " +vetor[i]);
		}
		System.out.println();
		vetor = m.Inversao(vetor, tamanho - 1);
		System.out.print("VETOR INVERTIDO: ");
		for (int i = 0; i < tamanho; i++) {
			System.out.print(" " +vetor[i]);
			
		}
	}

}
