package AlgoritmosOrdenação;

import java.util.Arrays;
import java.util.Random;

public class Counting {
	public static void countingSort(int[] arr) {
        if (arr == null || arr.length == 0) return;

        int max = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value > max) {
                max = value;
            }
        }
        
        int[] count = new int[max + 1];

        for (int value : arr) {
            count[value]++;
        }

        int arrIndex = 0;
        for (int i = 0; i <= max; i++) {
            while (count[i] > 0) {
                arr[arrIndex++] = i;
                count[i]--;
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
        
        System.out.println("--- Counting Sort com Medição de Tempo ---");
        System.out.println("Tamanho do Array: " + SIZE);

        int[] arrayToSort = createRandomArray(SIZE);
        
        System.out.println("\nArray ANTES da ordenação: " + Arrays.toString(arrayToSort));

        long startTime = System.nanoTime(); 
        
        countingSort(arrayToSort);
        
        long endTime = System.nanoTime(); 
        long durationNs = endTime - startTime; 

        System.out.println("Array APÓS a ordenação:  " + Arrays.toString(arrayToSort));
        
        System.out.println("\nTempo de Execução (Counting Sort): " + durationNs + " ns");
        
        double durationInSeconds = (double) durationNs / 1_000_000_000.0;
        System.out.printf("Tempo em segundos: %.8f s\n", durationInSeconds);
    }

}
