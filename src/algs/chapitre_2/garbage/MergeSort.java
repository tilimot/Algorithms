package algs.chapitre_2.garbage;

public class MergeSortGarbage {

    private static Comparable[] aux;

    private static void merge(Comparable[] a, int lo, int mid, int hi){

        for(int k=0; k<=hi; k++){
            aux[k] = a[k];
        }

        int i=0;
        int j=mid+1;
        for(int k=0; k<=hi; k++){
            if(i>mid){a[k]=a[j++];}
            else if (j>hi){a[k]=a[i++];}
            else if (less(a[j],a[i])){a[k]=a[j++];}
            else a[k]=a[i++];
            }

        }
    }

    public static boolean less(Comparable v, Comparable w){
        return v.compareTo(w)<0;
    }

    public static void exch(Comparable[] a, int i, int j){
        Comparable t=a[i]; a[i]= a[j]; a[j]=t;
    }
}
