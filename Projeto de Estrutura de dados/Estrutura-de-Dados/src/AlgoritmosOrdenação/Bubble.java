package AlgoritmosOrdenação;

import java.util.Arrays;
import java.util.Random;

public class Bubble {
	public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                   
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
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
        final int SIZE = 10000; 
        
        System.out.println("--- Bubble Sort com Medição de Tempo ---");
        System.out.println("Tamanho do Array: " + SIZE);

        int[] arrayToSort = createRandomArray(SIZE);
        
        System.out.println("\nArray ANTES da ordenação: " + Arrays.toString(arrayToSort));

        
        long startTime = System.nanoTime(); 
        
        bubbleSort(arrayToSort);
        
        long endTime = System.nanoTime(); 
        
        long durationNs = endTime - startTime; 

       
        System.out.println("Array APÓS a ordenação:  " + Arrays.toString(arrayToSort));
        
        System.out.println("\nTempo de Execução (Bubble Sort): " + durationNs + " ns");
        
        double durationInSeconds = (double) durationNs / 1_000_000_000.0;
        System.out.printf("Tempo em segundos: %.8f s\n", durationInSeconds);
    }
}
	


