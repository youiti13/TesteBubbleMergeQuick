package controller;

import vitor.bubblesort.BubbleSort;
import vitor.mergesort.MergeSort;
import vitor.quicksort.QuickSort;

public class Ordena {

	public Ordena() {
		// TODO Auto-generated constructor stub
	}
	
public void bubble(int [] vetor) {
		
		BubbleSort test = new BubbleSort();
		
		
		
		  test.bubbleSort(vetor);
		  System.out.print(" ");
	        for (int i = 0; i < vetor.length; i++) {
	            System.out.print(vetor[i]);
	            if (i < vetor.length - 1) {
	                System.out.print(", ");
	            }
	        }
	        System.out.println(" ");
	}
 
	 
	 public void merge(int[] vetor, int inicio, int fim) {
		 MergeSort test = new MergeSort();
		 
		 test.mergeSort(vetor, inicio, fim);
		 
		 System.out.print(" ");
	        for (int i = 0; i < vetor.length; i++) {
	            System.out.print(vetor[i]);
	            if (i < vetor.length - 1) {
	                System.out.print(", ");
	            }
	        }
	        System.out.println(" ");
	 }
	 
	public void quick(int[] vetor, int inicio, int fim) {
		 QuickSort tester = new QuickSort();
		 
		 tester.quickSort(vetor, inicio, fim);
		 
		 System.out.print(" ");
	        for (int i = 0; i < vetor.length; i++) {
	            System.out.print(vetor[i]);
	            if (i < vetor.length - 1) {
	                System.out.print(", ");
	            }
	        }
	        System.out.println(" ");
	 }
	
	 public double medirTempo(int tamanho) {
	        int[] vetor = new int[tamanho];

	     

	        // Medindo tempo de percurso
	        long inicio = System.nanoTime(); // tempo inicial em nanos
	        for (int i = 0; i < tamanho; i++) {
	            int valor = vetor[i]; // apenas acessando o valor
	        }
	        long fim = System.nanoTime(); // tempo final

	        // Convertendo para segundos
	        double tempoSegundos = (fim - inicio) / 1_000_000_000.0;
	        return tempoSegundos;
	    }
	}
	 


