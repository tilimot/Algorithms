package algs.chapitre_2.course;

public class MergeSort {
    private static Comparable[] aux;


    public void sort(Comparable[] a){
        int N = a.length;
        aux = new Comparable[N];
        sort(a,0,N-1);
    }

    private static void sort(Comparable[] a, int lo, int hi){
        if(lo>=hi) return;
        int mid = lo + (hi-lo)/2;
        sort(a,lo,mid);
        sort(a,mid+1,hi);
        merge(a, lo, mid, hi);
    }


    private static void merge(Comparable[] a, int lo, int mid, int hi){

        for(int k=lo; k<=hi; k++){
            aux[k] = a[k];
        }

        int i=0;
        int j=mid+1;
        for(int k=0; k<=hi; k++){
            if(i>mid){a[k]=aux[j++];}
            else if (j>hi){a[k]=aux[i++];}
            else if (less(aux[j],aux[i])){a[k]=aux[j++];}
            else a[k]=aux[i++];
        }

    }


    public static boolean less(Comparable v, Comparable w){
        return v.compareTo(w)<0;
    }

    public static void exch(Comparable[] a, int i, int j){
        Comparable t=a[i]; a[i]= a[j]; a[j]=t;
    }

}
