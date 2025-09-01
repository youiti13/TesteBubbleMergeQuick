package view;

import controller.Ordena;


public class Principal {

	public static void main(String[] args) {
		int [] vetor = {74,20,74,87,81,16,25,99,44,58};
		int [] vetor2 = {44,43,42,41,40,39,38};
		int [] vetor3 = {101,102,103,125,124,123,104,105,106,122};
		
		int tamanho = vetor.length;
		int tamanho2 = vetor2.length;
		int tamanho3 = vetor3.length;
		
		System.out.println("Bubble");
		System.out.println("=================================");
		
		Ordena testeBubble = new Ordena();
		
		testeBubble.bubble(vetor);
		System.out.println(testeBubble.medirTempo(tamanho));
		testeBubble.bubble(vetor2);
		System.out.println(testeBubble.medirTempo(tamanho2));
		testeBubble.bubble(vetor3);
		System.out.println(testeBubble.medirTempo(tamanho3));
		
		
		System.out.println("=================================");
		
		System.out.println("Merge"
				+ "");
		
		System.out.println("=================================");
		
		Ordena testeMerge = new Ordena();
		
		testeMerge.merge(vetor, 0, 9);
		testeMerge.merge(vetor2, 0, 6);
		testeMerge.merge(vetor3, 0, 9);
		
		System.out.println("=================================");
		
		System.out.println("Quick");
		System.out.println("=================================");
		Ordena testeQuick = new Ordena();
		testeQuick.quick(vetor, 0, 9);
		testeQuick.quick(vetor2, 0, 6);
		testeQuick.quick(vetor3, 0, 9);
		
		System.out.println("=================================");
		
		
		
	}

}
