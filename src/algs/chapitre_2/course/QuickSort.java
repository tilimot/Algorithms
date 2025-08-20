package algs.chapitre_2.course;

import java.util.Arrays;

public class QuickSort {

    public static void sort(Comparable a[]){
        sort(a,0,a.length-1);
    }

    private static void sort(Comparable a[], int lo, int hi){

        if(hi <= lo) {
            return;
        }
        int pivot= hi;

        int j = lo-1;

        for(int i= lo; i<hi;i++){
            if(less(a[i], a[pivot])){
                j++;
                exch(a,i,j);
            }
        }
        j++;
        exch(a, j, pivot);

        sort(a, lo, j-1);
        sort(a,j+1,hi);
    }

    private static boolean less(Comparable v, Comparable w){
        return v.compareTo(w)<0;
    }

    private static void exch(Comparable a[], int i, int j){
        Comparable t = a[i]; a[i]=a[j]; a[j]=t;
    }


    public static void main(String args[]){
        Integer[] a = {8,2,4,7,1,3,9,6,5};
        sort(a);
        System.out.println(Arrays.toString(a));
    }


}
