package arrays1;

import java.util.Arrays;


public class WaveArray {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        int[] b = {1,9,5,2,0,7,4,8,3,6};
        waveArray(a);
        for(int x : a) {
            System.out.print(x + " ");
        }
        System.out.println();
        waveArrayRandom(b);
        for(int x : b) {
            System.out.print(x + " ");
        }
    }

    static void waveArray(int[] a){
        Arrays.sort(a);
        for(int i = 1; i < a.length; i += 2){
            int temp = a[i - 1];
            a[i-1] = a[i];
            a[i] = temp;
        }
    }
    static void waveArrayRandom(int[] a){

        for(int i = 1; i < a.length; i += 2){
            if(a[i] > a[i-1]) {
                swap(a, i, i-1);
            }
            if(i < a.length - 1 && a[i] > a[i+1]){
                swap(a, i, i+1);
            }
        }
    }

    static void swap(int[] a, int i, int j){
        int temp = a[j];
        a[j] = a[i];
        a[i] = temp;
    }
}
