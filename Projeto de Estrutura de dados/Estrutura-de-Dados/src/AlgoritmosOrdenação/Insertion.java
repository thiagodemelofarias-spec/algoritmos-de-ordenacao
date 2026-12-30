package AlgoritmosOrdenação;

import java.util.Random;

public class Insertion {
	public static void insertionSort(int[] arr) {
        int n = arr.length;
    
        for (int i = 1; i < n; ++i) {
            int chave = arr[i]; 
            int j = i - 1; 

            while (j >= 0 && arr[j] > chave) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = chave;
        }
    }

    public static int[] createRandomArray(int size) {
        int[] arr = new int[size];
        Random rand = new Random();
        final int MAX_VALUE = 100; 
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(MAX_VALUE); 
        }
        return arr;
    }

    public static void main(String[] args) {
        final int SIZE = 10000; // Tamanho do Array
        
        System.out.println("--- Insertion Sort com Medição de Tempo ---");
        System.out.println("Tamanho do Array: " + SIZE);

        int[] arrayToSort = createRandomArray(SIZE);
          
        System.out.println("\nArray ANTES da ordenação: [Elementos omitidos por ser array grande...]");

        long startTime = System.nanoTime(); 
        
        insertionSort(arrayToSort);
        
        long endTime = System.nanoTime(); 
        
        long durationNs = endTime - startTime; 

        System.out.println("Array APÓS a ordenação:  [Elementos omitidos por ser array grande...]");
        
        System.out.println("\nTempo de Execução (Insertion Sort): " + durationNs + " ns");
        
        double durationInSeconds = (double) durationNs / 1_000_000_000.0;
        System.out.printf("Tempo em segundos: %.8f s\n", durationInSeconds);
    }

}
