package AlgoritmosOrdenação;

import java.util.Random;
import java.util.Arrays;

public class Main {

    public static void mergeSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        sort(arr, new int[arr.length], 0, arr.length - 1);
    }

    private static void sort(int[] arr, int[] temp, int low, int high) {
        if (low < high) {
            
            int mid = low + (high - low) / 2;
               
            sort(arr, temp, low, mid);
            
            sort(arr, temp, mid + 1, high);
            
            merge(arr, temp, low, mid, high);
        }
    }

    private static void merge(int[] arr, int[] temp, int low, int mid, int high) {
        
        for (int i = low; i <= high; i++) {
            temp[i] = arr[i];
        }

        int i = low;      
        int j = mid + 1;  
        int k = low;      

        
        while (i <= mid && j <= high) {
            if (temp[i] <= temp[j]) {
                arr[k] = temp[i];
                i++;
            } else {
                arr[k] = temp[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            arr[k] = temp[i];
            k++;
            i++;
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
        
        System.out.println("--- Merge Sort (Divisão e Conquista) com Medição de Tempo ---");
        System.out.println("Tamanho do Array: " + SIZE);

        int[] arrayToSort = createRandomArray(SIZE);
        
        System.out.println("\nArray ANTES da ordenação: " + Arrays.toString(arrayToSort));

        long startTime = System.nanoTime(); 
        
        mergeSort(arrayToSort);
        
        long endTime = System.nanoTime(); 
        long durationNs = endTime - startTime; 

        System.out.println("Array APÓS a ordenação:  " + Arrays.toString(arrayToSort));
        
        System.out.println("\nTempo de Execução (Merge Sort): " + durationNs + " ns");
        
        double durationInSeconds = (double) durationNs / 1_000_000_000.0;
        System.out.printf("Tempo em segundos: %.8f s\n", durationInSeconds);
    }
}