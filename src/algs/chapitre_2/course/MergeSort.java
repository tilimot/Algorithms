package algs.chapitre_2.courses;

import edu.princeton.cs.algs4.In;

public class MergeSort {
    private static Comparable[] aux;

    public static void sort(Comparable[] a){
        aux= new Comparable[a.length];

    }

    private static void sort(Comparable[] a, int lo, int hi){
        if(hi>=lo) return;
        int mid = lo+ (hi-lo)/2;

        sort(a,lo,mid);
        sort(a,mid+1, hi);
        merge(a,lo,mid,hi);
    }

    private static void merge(Comparable[] a, int lo, int mid , int hi){
        for(int i= lo; i<hi; i++){
            aux[i]= a[i];
        }

        int i = lo;
        int j= mid+1;
        for(int k=lo; k<hi; k++){
            if(i >= mid){a[k]=aux[j++];}
            else if (j >= hi){a[k]=aux[i++];}
            else if (less(a[j],a[i])){a[k]=a[j++];}
            else{a[k]=a[i++];}
        }
    }

    private static boolean less(Comparable v, Comparable w){
        return v.compareTo(w)<0;
    }

    private static void exch(Comparable[] a, int i, int j){
        Comparable t = a[i]; a[i]=a[j]; a[j]=t;
    }

    public static class MergeSortGarbage{

        private static Comparable[] aux;

        public static void sort (Comparable[] a){
            aux= new Comparable[a.length];
            sort(a, 0, a.length-1);
        }

        private static void sort(Comparable a[], int lo, int hi){
            int mid = lo + (hi-lo)/2;

            if(lo>=hi){return ;}

            sort( a,lo, mid);
            sort(a, mid+1, hi);
            merge(a, lo, mid, hi);

        }

        private static void merge (Comparable a[], int lo, int mid, int hi){

            for(int i=0; i<=hi; i++){
                aux[i] = a[i];
            }

            int i=lo;
            int j= mid+1;
            for(int k=lo; k<=hi; k++){
                if (i>mid){a[k]=aux[j++];}
                else if (j>hi){a[k]=aux[i++];}
                else if (less(aux[j],aux[i])){
                    a[k] = a[j++];
                }
                else{
                    a[k] = a[i++];
                }
            }

        }

        private static boolean less (Comparable v, Comparable w){
            return v.compareTo(w)<0;
        }

        private static void exch(Comparable[] a, int i, int j){
            Comparable t= a[i]; a[i]= a[j]; a[j]= t;
        }

        public static boolean isSorted(Comparable[] a){
            for(int i= 1; i < a.length; i++){
                if (less(a[i], a[i-1])) return false;
            }
            return true;
        }


        public static void main(String[] args){
            System.out.print("Type your word: ");
            String[] a = In.readStrings();
            sort(a);
            System.out.println();
            System.out.println(isSorted(a));
        }

    }
}
